package org.bot.telegrambot.menu.freefire;

import org.bot.telegrambot.BotUtils;
import org.bot.telegrambot.model.Catalog;
import org.bot.telegrambot.model.Product;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class DiamondsMenu {

    private final TelegramLongPollingBot bot;
    private final long chatId;

    public DiamondsMenu(TelegramLongPollingBot bot, long chatId) {
        this.bot = bot;
        this.chatId = chatId;
    }

    public void send(String firstName) throws TelegramApiException {
        InlineKeyboardButton btn105 = new InlineKeyboardButton("105 💎");
        btn105.setCallbackData("card_ff_d_105");

        InlineKeyboardButton btn210 = new InlineKeyboardButton("210 💎");
        btn210.setCallbackData("card_ff_d_210");

        InlineKeyboardButton btn326 = new InlineKeyboardButton("326 💎");
        btn326.setCallbackData("card_ff_d_326");

        InlineKeyboardButton btn546 = new InlineKeyboardButton("546 💎");
        btn546.setCallbackData("card_ff_d_546");

        InlineKeyboardButton btn1113 = new InlineKeyboardButton("1113 💎");
        btn1113.setCallbackData("card_ff_d_1113");

        InlineKeyboardButton btn2398 = new InlineKeyboardButton("2398 💎");
        btn2398.setCallbackData("card_ff_d_2398");

        InlineKeyboardButton btn6160 = new InlineKeyboardButton("6160 💎");
        btn6160.setCallbackData("card_ff_d_6160");

        InlineKeyboardButton backBtn = new InlineKeyboardButton("⬅️ Вернуться назад");
        backBtn.setCallbackData("cat_free fire");

        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        markup.setKeyboard(List.of(
                List.of(btn105, btn210),
                List.of(btn326, btn546),
                List.of(btn1113, btn2398),
                List.of(btn6160, backBtn)
        ));
        String fileId = BotUtils.getFileId("diamonds");

        SendPhoto photo = new SendPhoto();
        photo.setChatId(String.valueOf(chatId));

        if (fileId != null) {
            photo.setPhoto(new InputFile(fileId));
        } else {
            InputStream stream = DiamondsMenu.class
                    .getClassLoader()
                    .getResourceAsStream("images/diamonds.jpg");
            photo.setPhoto(new InputFile(stream, "diamonds.jpg"));
        }

        photo.setCaption("💎 *Free Fire — Алмазы*\n\nВыберите товар:");
        photo.setParseMode("Markdown");
        photo.setReplyMarkup(markup);

        Message sent = bot.execute(photo);
        BotUtils.saveMessageId(chatId, sent);

        if (fileId == null) {
            BotUtils.saveFileId("diamonds", sent.getPhoto().get(0).getFileId());
        }}

        public void sendCard(String productId) throws TelegramApiException {
            Product p = Catalog.get(productId);

            String message = "👋 , хочу купить " + p.getName() + "\nЦена: " + p.getPrice() + " сом";
            String encoded = URLEncoder.encode(message, StandardCharsets.UTF_8);

            InlineKeyboardButton buyBtn = new InlineKeyboardButton("🛒 Купить товар");
            buyBtn.setUrl("https://t.me/artic_x?text=" + encoded);

            InlineKeyboardButton backBtn = new InlineKeyboardButton("⬅️ Вернуться назад");
            backBtn.setCallbackData("ff_diamonds");

            InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
            markup.setKeyboard(List.of(
                    List.of(buyBtn),
                    List.of(backBtn)
            ));

            String fileId = BotUtils.getFileId("diamonds_card");

            SendPhoto photo = new SendPhoto();
            photo.setChatId(String.valueOf(chatId));

            if (fileId != null) {
                photo.setPhoto(new InputFile(fileId));
            } else {
                InputStream stream = DiamondsMenu.class
                        .getClassLoader()
                        .getResourceAsStream("images/diamonds.jpg");
                photo.setPhoto(new InputFile(stream, "diamonds.jpg"));
            }

            photo.setCaption("📌 Товар: " + p.getName() + "\n"
                    + "🔥 Стоимость: " + p.getPrice() + " сом\n\n"
                    + "После оплаты вы скидываете чек и свой игровой ID.");
            photo.setParseMode("Markdown");
            photo.setReplyMarkup(markup);

            Message sent = bot.execute(photo);
            BotUtils.saveMessageId(chatId, sent);

            if (fileId == null) {
                BotUtils.saveFileId("diamonds_card", sent.getPhoto().get(0).getFileId());
            }
        }
    }

