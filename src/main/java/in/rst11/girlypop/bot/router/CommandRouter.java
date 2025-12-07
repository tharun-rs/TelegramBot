package in.rst11.girlypop.bot.router;

import in.rst11.girlypop.bot.interact.Send;
import in.rst11.girlypop.bot.repository.QuotesRepository;
import in.rst11.girlypop.bot.workflow.AddQuoteFlow;
import in.rst11.girlypop.bot.workflow.QuotesQueryWorkflow;

public class CommandRouter {

    public static void routeMessage(Long chatId, String text, Send send) {

        // Normalize group commands
        text = text.replaceAll("@\\S+", "").trim();

        // 1. Let active workflows consume input first
        if (QuotesQueryWorkflow.handleMessage(chatId, text, send)) return;
        if (AddQuoteFlow.handle(chatId, text, send)) return;

        // 2. Stateless commands only
        switch (text) {

            case "/getallq": {
                String quotes = QuotesRepository.getAll(10);
                send.text(chatId, quotes.isEmpty() ? "No quotes found" : quotes);
                break;
            }

            case "/queryq": {
                QuotesQueryWorkflow.start(chatId, send);
                break;
            }

            case "/addq": {
                AddQuoteFlow.start(chatId, send);
                break;
            }

            default:
                break;
        }
    }

    public static void routeCallback(Long chatId, String data, Send send) {
        QuotesQueryWorkflow.handleCallback(chatId, data, send);
    }
}
