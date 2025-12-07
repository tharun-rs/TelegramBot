package in.rst11.girlypop.bot.workflow;

import in.rst11.girlypop.bot.interact.Send;
import in.rst11.girlypop.bot.keyboard.QuotesQueryKeyboard;
import in.rst11.girlypop.bot.repository.QuotesRepository;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class QuotesQueryWorkflow {
    enum State { NONE, SEARCH }

    private static final Map<Long, State> state = new ConcurrentHashMap<>();

    public static void start(Long chatId, Send send) {
        send.text(
                chatId,
                "Query quotes by:",
                QuotesQueryKeyboard.root()
        );
    }

    public static boolean handleMessage(Long chatId, String text, Send send) {
        if (state.get(chatId) != State.SEARCH) return false;

        String result = QuotesRepository.searchText(text);
        send.text(chatId, result.isEmpty() ? "No results" : result);
        state.remove(chatId);
        return true;
    }

    public static void handleCallback(Long chatId, String data, Send send) {

        if (data.equals("Q_SEARCH")) {
            state.put(chatId, State.SEARCH);
            send.text(chatId, "Enter search text:");
            return;
        }

        if (data.equals("Q_YEAR")) {
            List<String> years = QuotesRepository.getDistinctYears()
                    .stream().map(String::valueOf).collect(Collectors.toList());
            send.text(chatId, "Choose year:",
                    QuotesQueryKeyboard.fromList(years, "YEAR"));
            return;
        }

        if (data.equals("Q_AUTHOR")) {
            send.text(chatId, "Choose author:",
                    QuotesQueryKeyboard.fromList(
                            QuotesRepository.getDistinctAuthors(),
                            "AUTHOR"));
            return;
        }

        if (data.startsWith("YEAR:")) {
            int year = Integer.parseInt(data.split(":")[1]);
            send.text(chatId, QuotesRepository.byYear(year));
        }

        if (data.startsWith("AUTHOR:")) {
            String author = data.split(":", 2)[1];
            send.text(chatId, QuotesRepository.byAuthor(author));
        }
    }
}
