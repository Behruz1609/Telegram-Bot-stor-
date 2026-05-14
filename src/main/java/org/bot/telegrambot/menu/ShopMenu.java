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

public class ShopMenu {
    private final TelegramLongPollingBot bot;
    private final long chatId;

    public ShopMenu(TelegramLongPollingBot bot, long chatId) {
        this.bot = bot;
        this.chatId = chatId;
    }

    public void send(String firstName) throws TelegramApiException {
        InlineKeyboardButton ffBtn = new InlineKeyboardButton("Free Fire");
        ffBtn.setCallbackData("cat_free fire");

        InlineKeyboardButton robloxBtn = new InlineKeyboardButton("Roblox");
        robloxBtn.setCallbackData("cat_roblox");

        InlineKeyboardButton pubgBtn = new InlineKeyboardButton("PUBG MOBILE");
        pubgBtn.setCallbackData("cat_pubg");

        InlineKeyboardButton backBtn = new InlineKeyboardButton("⬅️ Вернуться назад");
        backBtn.setCallbackData("main_menu");

        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        markup.setKeyboard(List.of(
                List.of(ffBtn, robloxBtn),
                List.of(pubgBtn,backBtn)
        ));
        String fileId = BotUtils.getFileId("shop");

        SendPhoto photo = new SendPhoto();
        photo.setChatId(String.valueOf(chatId));

        if (fileId != null) {
            photo.setPhoto(new InputFile(fileId));
        } else {
            InputStream stream = ShopMenu.class
                    .getClassLoader()
                    .getResourceAsStream("images/shop.jpg");
            photo.setPhoto(new InputFile(stream, "shop.jpg"));
        }

        photo.setCaption("🛒 *Магазин*\n\nВыберите категорию:");
        photo.setParseMode("Markdown");
        photo.setReplyMarkup(markup);

        Message sent = bot.execute(photo);
        BotUtils.saveMessageId(chatId, sent);

        if (fileId == null) {
            BotUtils.saveFileId("shop", sent.getPhoto().get(0).getFileId());
        }}}
