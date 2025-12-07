package in.rst11.girlypop.bot.keyboard;

import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;

import java.util.ArrayList;
import java.util.List;

public class QuotesQueryKeyboard {

    public static InlineKeyboardMarkup root() {
        return InlineKeyboardMarkup.builder()
                .keyboard(List.of(
                        List.of(
                                InlineKeyboardButton.builder()
                                        .text("Search text")
                                        .callbackData("Q_SEARCH")
                                        .build()
                        ),
                        List.of(
                                InlineKeyboardButton.builder()
                                        .text("By year")
                                        .callbackData("Q_YEAR")
                                        .build(),
                                InlineKeyboardButton.builder()
                                        .text("By author")
                                        .callbackData("Q_AUTHOR")
                                        .build()
                        )
                ))
                .build();
    }

    public static InlineKeyboardMarkup fromList(List<String> values, String prefix) {
        List<List<InlineKeyboardButton>> rows = new ArrayList<>();

        for (String v : values) {
            rows.add(List.of(
                    InlineKeyboardButton.builder()
                            .text(v)
                            .callbackData(prefix + ":" + v)
                            .build()
            ));
        }

        return InlineKeyboardMarkup.builder().keyboard(rows).build();
    }
}

