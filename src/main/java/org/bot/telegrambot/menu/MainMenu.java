package org.bot.telegrambot.menu;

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

public class MainMenu {
    private final TelegramLongPollingBot bot;
    private final long chatId;

    public MainMenu(TelegramLongPollingBot bot, long chatId) {
        this.bot = bot;
        this.chatId = chatId;
    }

    public void send(String firstName) throws TelegramApiException {
        InlineKeyboardButton shopBtn = new InlineKeyboardButton("Магазин🛒");
        shopBtn.setCallbackData("shop");
        InlineKeyboardButton reviewsBtn = new InlineKeyboardButton("Отзывы💫");
        reviewsBtn.setUrl("t.me/realremontyash");
        InlineKeyboardButton rulesBtn = new InlineKeyboardButton("Основной канал");
        rulesBtn.setUrl("t.me/FostersNews");
        InlineKeyboardButton ChatBtn = new InlineKeyboardButton("Чат💬");
        ChatBtn.setUrl("t.me/maxxpc_ru");
        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        markup.setKeyboard(List.of(List.of(shopBtn,reviewsBtn),
                List.of(rulesBtn,ChatBtn)
        ));
        String fileId = BotUtils.getFileId("banner");

        SendPhoto photo = new SendPhoto();
        photo.setChatId(String.valueOf(chatId));

        if (fileId != null) {
            // используем кэшированный file_id — быстро!
            photo.setPhoto(new InputFile(fileId));
        } else {
            // первый раз — загружаем файл
            InputStream stream = MainMenu.class
                    .getClassLoader()
                    .getResourceAsStream("images/banner.jpg");
            photo.setPhoto(new InputFile(stream, "banner.jpg"));
        }

        photo.setCaption("👋 Привет, " + firstName + "!\n\n🏪 Добро пожаловать в магазин!");
        photo.setParseMode("Markdown");
        photo.setReplyMarkup(markup);

        Message sent = bot.execute(photo);
        BotUtils.saveMessageId(chatId, sent);

// сохраняем file_id если первый раз
        if (fileId == null) {
            BotUtils.saveFileId("banner", sent.getPhoto().get(0).getFileId());
        }}}


