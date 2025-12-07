package in.rst11.girlypop.bot.workflow;

import in.rst11.girlypop.bot.interact.Send;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import in.rst11.girlypop.bot.models.Draft;
import in.rst11.girlypop.bot.repository.QuotesRepository;

public class AddQuoteFlow {

    enum State { NONE, AUTHOR, YEAR, QUOTE }

    private static final Map<Long, State> states = new ConcurrentHashMap<>();
    private static final Map<Long, Draft> drafts = new ConcurrentHashMap<>();

    public static void start(Long chatId, Send send) {
        states.put(chatId, State.AUTHOR);
        drafts.put(chatId, new Draft(null, null));
        send.text(chatId, "Author?");
    }

    public static boolean handle(Long chatId, String text, Send send) {

        State state = states.get(chatId);
        if (state == null) return false; // ← inactive workflow

        if (state == State.AUTHOR) {
            drafts.put(chatId, new Draft(text, null));
            states.put(chatId, State.YEAR);
            send.text(chatId, "Year?");
            return true;
        }

        if (state == State.YEAR) {
            try {
                int year = Integer.parseInt(text);
                drafts.computeIfPresent(chatId, (k, d) -> new Draft(d.getAuthor(), year));
                states.put(chatId, State.QUOTE);
                send.text(chatId, "Quote?");
            } catch (NumberFormatException e) {
                send.text(chatId, "Invalid year, try again");
            }
            return true;
        }

        if (state == State.QUOTE) {
            Draft d = drafts.get(chatId);
            QuotesRepository.add(d.getAuthor(), d.getYear(), text);
            states.remove(chatId);
            drafts.remove(chatId);
            send.text(chatId, "Saved ✅");
            return true;
        }

        return false;
    }

}
