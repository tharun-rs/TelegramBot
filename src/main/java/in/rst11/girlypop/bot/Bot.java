package in.rst11.girlypop.bot;

import in.rst11.girlypop.bot.interact.Send;
import in.rst11.girlypop.bot.router.CommandRouter;
import in.rst11.girlypop.bot.workflow.QuotesQueryWorkflow;
import in.rst11.girlypop.bot.workflow.AddQuoteFlow;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.Message;

public class Bot extends TelegramLongPollingBot {

    private final Send send = new Send(this);

    @Override
    public String getBotUsername() {
        return System.getenv("BOT_USER_NAME");
    }

    @Override
    public String getBotToken() {
        return System.getenv("BOT_TOKEN");
    }

    @Override
    public void onUpdateReceived(Update update) {

        // Callbacks first
        if (update.hasCallbackQuery()) {
            var cb = update.getCallbackQuery();
            CommandRouter.routeCallback(
                    cb.getMessage().getChatId(),
                    cb.getData(),
                    send
            );
            return;
        }

        // Messages
        if (!update.hasMessage() || !update.getMessage().hasText()) {
            return;
        }

        CommandRouter.routeMessage(
                update.getMessage().getChatId(),
                update.getMessage().getText(),
                send
        );
    }


}
