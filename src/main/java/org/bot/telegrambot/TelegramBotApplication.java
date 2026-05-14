package org.bot.telegrambot;

import org.bot.telegrambot.handler.MessageHandler;
import org.bot.telegrambot.handler.CallbackHandler;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;


public class TelegramBotApplication extends TelegramLongPollingBot {

    // ─── НАСТРОЙКИ ───────────────────────────────────────────────────────────
    private static final String BOT_TOKEN    = BotConfig.getToken();      // от @BotFather
    private static final String BOT_USERNAME = BotConfig.getUsername(); // без @
    // ─────────────────────────────────────────────────────────────────────────

    private final MessageHandler  messageHandler  = new MessageHandler(this);
    private final CallbackHandler callbackHandler = new CallbackHandler(this);

    @Override
    public String getBotToken()    { return BOT_TOKEN; }

    @Override
    public String getBotUsername() { return BOT_USERNAME; }

    @Override
    public void onUpdateReceived(Update update) {
        try {
            if (update.hasMessage() && update.getMessage().hasText()) {
                messageHandler.handle(update.getMessage());
            } else if (update.hasCallbackQuery()) {
                callbackHandler.handle(update.getCallbackQuery());
            }
        } catch (TelegramApiException e) {
            System.err.println("Ошибка обработки апдейта: " + e.getMessage());
        }
    }

    public static void main(String[] args) throws TelegramApiException {
        TelegramBotsApi api = new TelegramBotsApi(DefaultBotSession.class);
        api.registerBot(new TelegramBotApplication());
        System.out.println("✅ Бот запущен!");
    }
}
