package in.rst11.girlypop.bot.interact;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;

public class Send {

    private final TelegramLongPollingBot bot;

    public Send(TelegramLongPollingBot bot) {
        this.bot = bot;
    }

    public void text(Long chatId, String text) {
        try {
            bot.execute(
                    SendMessage.builder()
                            .chatId(chatId.toString())
                            .text(text)
                            .build()
            );
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }

    public void text(Long chatId, String text, InlineKeyboardMarkup keyboard) {
        try {
            bot.execute(
                    SendMessage.builder()
                            .chatId(chatId.toString())
                            .text(text)
                            .replyMarkup(keyboard)
                            .build()
            );
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
}

