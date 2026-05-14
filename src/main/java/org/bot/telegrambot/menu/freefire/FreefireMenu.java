package org.bot.telegrambot.menu.freefire;

import org.bot.telegrambot.BotUtils;
import org.bot.telegrambot.menu.ShopMenu;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendPhoto;
import org.telegram.telegrambots.meta.api.objects.InputFile;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.InlineKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.InlineKeyboardButton;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.io.InputStream;
import java.util.List;

public class FreefireMenu {
    private final TelegramLongPollingBot bot;
    private final long chatId;

    public FreefireMenu(TelegramLongPollingBot bot, long chatId) {
        this.bot = bot;
        this.chatId = chatId;
    }

    public void send(String firstName) throws TelegramApiException {
        InlineKeyboardButton diamondsBtn = new InlineKeyboardButton("Алмазы 💎");
        diamondsBtn.setCallbackData("ff_diamonds");

        InlineKeyboardButton vouchersBtn = new InlineKeyboardButton("Ваучеры 🎟");
        vouchersBtn.setCallbackData("ff_vouchers");

        InlineKeyboardButton passesBtn = new InlineKeyboardButton("Пропуски 🎫");
        passesBtn.setCallbackData("ff_passes");

        InlineKeyboardButton bulkBtn = new InlineKeyboardButton("ОПТОМ 💎");
        bulkBtn.setCallbackData("ff_bulk");

        InlineKeyboardButton backBtn = new InlineKeyboardButton("Вернуться назад ⬅️");
        backBtn.setCallbackData("shop");

        InlineKeyboardMarkup markup = new InlineKeyboardMarkup();
        markup.setKeyboard(List.of(
                List.of(diamondsBtn, vouchersBtn),
                List.of(passesBtn),
                List.of(bulkBtn, backBtn)

        ));
        String fileId = BotUtils.getFileId("free fire");

        SendPhoto photo = new SendPhoto();
        photo.setChatId(String.valueOf(chatId));

        if (fileId != null) {
            photo.setPhoto(new InputFile(fileId));
        } else {
            InputStream stream = FreefireMenu.class
                    .getClassLoader()
                    .getResourceAsStream("images/shop.jpg");
            photo.setPhoto(new InputFile(stream, "shop.jpg"));
        }

        photo.setCaption("🛒 *Free Fire*\n\nВыберите категорию:");
        photo.setParseMode("Markdown");
        photo.setReplyMarkup(markup);

        Message sent = bot.execute(photo);
        BotUtils.saveMessageId(chatId, sent);

        if (fileId == null) {
            BotUtils.saveFileId("free fire", sent.getPhoto().get(0).getFileId());
        }

    }
}