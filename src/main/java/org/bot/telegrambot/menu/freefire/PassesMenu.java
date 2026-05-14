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

public class PassesMenu {
    private final TelegramLongPollingBot bot;
    private final long chatId;

    public PassesMenu(TelegramLongPollingBot bot, long chatId) {
        this.bot = bot;
        this.chatId = chatId;
    }

    public void send() throws TelegramApiException {
// Эво-пропуск
        InlineKeyboardButton evo3  = new InlineKeyboardButton("🔫 3 дня — 85 сом");
        evo3.setCallbackData("card_ff_evo_3");

        InlineKeyboardButton evo7  = new InlineKeyboardButton("🔫 7 дней — 130 сом");
        evo7.setCallbackData("card_ff_evo_7");

        InlineKeyboardButton evo30 = new InlineKeyboardButton("🔫 30 дней — 365 сом");
        evo30.setCallbackData("card_ff_evo_30");

// Пропуск прокачки
        InlineKeyboardButton pass6   = new InlineKeyboardButton("💳 6 lvl — 70 сом");
        pass6.setCallbackData("card_ff_pass_6");

        InlineKeyboardButton pass10  = new InlineKeyboardButton("💳 10 lvl — 100 сом");
        pass10.setCallbackData("card_ff_pass_10");

        InlineKeyboardButton pass15  = new InlineKeyboardButton("💳 15 lvl — 110 сом");
        pass15.setCallbackData("card_ff_pass_15");

        InlineKeyboardButton pass20  = new InlineKeyboardButton("💳 20 lvl — 120 сом");
        pass20.setCallbackData("card_ff_pass_20");

        InlineKeyboardButton pass25  = new InlineKeyboardButton("💳 25 lvl — 120 сом");
        pass25.setCallbackData("card_ff_pass_25");

        InlineKeyboardButton pass30  = new InlineKeyboardButton("💳 30 lvl — 130 сом");
        pass30.setCallbackData("card_ff_pass_30");

        InlineKeyboardButton passAll = new InlineKeyboardButton("💸 Весь уровень — 525 сом");
        passAll.setCallbackData("card_ff_pass_all");

        InlineKeyboardButton backBtn = new InlineKeyboardButton("⬅️ Вернуться назад");
        backBtn.setCallbackData("cat_free fire");

        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        markup.setKeyboard(List.of(
                List.of(evo3, evo7),
                List.of(evo30),
                List.of(pass6, pass10),
                List.of(pass15, pass20),
                List.of(pass25, pass30),
                List.of(passAll),
                List.of(backBtn)
        ));
        String fileId = BotUtils.getFileId("passes");

        SendPhoto photo = new SendPhoto();
        photo.setChatId(String.valueOf(chatId));

        if (fileId != null) {
            photo.setPhoto(new InputFile(fileId));
        } else {
            InputStream stream = PassesMenu.class
                    .getClassLoader()
                    .getResourceAsStream("images/shop.jpg");
            photo.setPhoto(new InputFile(stream, "shop.jpg"));
        }

        photo.setCaption("🎫 *Free Fire — Пропуски*\n\n🔫 Эво-пропуск:\n3 дня | 7 дней | 30 дней\n\n💳 Пропуск прокачки:\n6-30 lvl | Весь уровень");
        photo.setParseMode("Markdown");
        photo.setReplyMarkup(markup);

        Message sent = bot.execute(photo);
        BotUtils.saveMessageId(chatId, sent);

        if (fileId == null) {
            BotUtils.saveFileId("passes", sent.getPhoto().get(0).getFileId());
        }
    }
}
