package org.bot.telegrambot.handler;

import org.bot.telegrambot.menu.MainMenu;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class MessageHandler {
    private final TelegramLongPollingBot bot;

    public MessageHandler(TelegramLongPollingBot bot) {
        this.bot = bot;
    }
    public void handle(Message message) throws TelegramApiException{
        long chatId = message.getChatId();
        String text = message.getText();
        String firstName = message.getFrom().getFirstName();
        switch (text){
            case "/start"->  new MainMenu(bot, chatId).send(firstName);
            default -> {
                bot.execute(org.telegram.telegrambots.meta.api.methods.send.SendMessage.builder()
                        .chatId(String.valueOf(chatId))
                        .text("Я не понимаю эту команду. Пожалуйста, используйте /start для начала.")
                        .build());
            }
        }
    }
}
