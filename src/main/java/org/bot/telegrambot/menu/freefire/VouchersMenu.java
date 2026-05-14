package org.bot.telegrambot.menu.freefire;

import org.bot.telegrambot.BotUtils;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.io.InputStream;
import java.util.List;

public class VouchersMenu {
    private final TelegramLongPollingBot bot;
    private final long chatId;

    public VouchersMenu(TelegramLongPollingBot bot, long chatId) {
        this.bot = bot;
        this.chatId = chatId;
    }

    public void send() throws TelegramApiException {
        InlineKeyboardButton liteBtn = new InlineKeyboardButton("Еженедельный LITE ");
        liteBtn.setCallbackData("card_ff_v_lite");

        InlineKeyboardButton weekBtn = new InlineKeyboardButton("Ваучер на неделю ");
        weekBtn.setCallbackData("card_ff_v_week");

        InlineKeyboardButton monthBtn = new InlineKeyboardButton("Ваучер на месяц ");
        monthBtn.setCallbackData("card_ff_v_month");

        InlineKeyboardButton backBtn = new InlineKeyboardButton("⬅️ Вернуться назад");
        backBtn.setCallbackData("cat_free fire");

        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        markup.setKeyboard(List.of(
                List.of(liteBtn,weekBtn),
                List.of(monthBtn,backBtn)
        ));
        String fileId = BotUtils.getFileId("vouchers");

        SendPhoto photo = new SendPhoto();
        photo.setChatId(String.valueOf(chatId));

        if (fileId != null) {
            photo.setPhoto(new InputFile(fileId));
        } else {
            InputStream stream = VouchersMenu.class
                    .getClassLoader()
                    .getResourceAsStream("images/shop.jpg");
            photo.setPhoto(new InputFile(stream, "shop.jpg"));
        }

        photo.setCaption("💳 *Free Fire — Ваучеры*\n\nВыберите товар:");
        photo.setParseMode("Markdown");
        photo.setReplyMarkup(markup);

        Message sent = bot.execute(photo);
        BotUtils.saveMessageId(chatId, sent);

        if (fileId == null) {
            BotUtils.saveFileId("vouchers", sent.getPhoto().get(0).getFileId());
        }
    }
}
