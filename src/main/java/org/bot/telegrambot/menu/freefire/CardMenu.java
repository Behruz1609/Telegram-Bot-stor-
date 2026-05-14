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

public class CardMenu {
    private final TelegramLongPollingBot bot;
    private final long chatId;

    public CardMenu(TelegramLongPollingBot bot, long chatId) {
        this.bot = bot;
        this.chatId = chatId;
    }

    public void send(String productId) throws TelegramApiException {
        Product p = Catalog.get(productId);

        String message = "👋 , хочу купить " + p.getName() + "\nЦена: " + p.getPrice() + " сом";
        String encoded = URLEncoder.encode(message, StandardCharsets.UTF_8);

        InlineKeyboardButton buyBtn = new InlineKeyboardButton("🛒 Купить товар");
        buyBtn.setUrl("https://t.me/artic_x?text=" + encoded);

        InlineKeyboardButton backBtn = new InlineKeyboardButton("⬅️ Вернуться назад");
        backBtn.setCallbackData("cat_free fire");

        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        markup.setKeyboard(List.of(
                List.of(buyBtn),
                List.of(backBtn)
        ));

        String fileId = BotUtils.getFileId("card_" + productId);

        SendPhoto photo = new SendPhoto();
        photo.setChatId(String.valueOf(chatId));

        if (fileId != null) {
            photo.setPhoto(new InputFile(fileId));
        } else {
            InputStream stream = CardMenu.class
                    .getClassLoader()
                    .getResourceAsStream("images/shop.jpg");
            photo.setPhoto(new InputFile(stream, "shop.jpg"));
        }

        photo.setCaption("📌 Товар: " + p.getName() + "\n"
                + "🔥 Стоимость: " + p.getPrice() + " сом\n\n"
                + "После оплаты вы скидываете чек и свой игровой ID.");
        photo.setParseMode("Markdown");
        photo.setReplyMarkup(markup);

        Message sent = bot.execute(photo);
        BotUtils.saveMessageId(chatId, sent);

        if (fileId == null) {
            BotUtils.saveFileId("card_" + productId, sent.getPhoto().get(0).getFileId());
        }
    }
}
