package org.bot.telegrambot;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.updatingmessages.DeleteMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.HashMap;
import java.util.Map;

public class BotUtils {
    // chatId → messageId последнего сообщения бота
    private static final Map<Long, Integer> lastMessageIds = new HashMap<>();

    // Сохраняем id сообщения бота после отправки
    public static void saveMessageId(long chatId, Message message) {
        lastMessageIds.put(chatId, message.getMessageId());
    }

    // Удаляем последнее сообщение бота
    public static void deleteLast(TelegramLongPollingBot bot, long chatId) {
        Integer messageId = lastMessageIds.get(chatId);
        if (messageId == null) return;
        try {
            DeleteMessage delete = new DeleteMessage();
            delete.setChatId(String.valueOf(chatId));
            delete.setMessageId(messageId);
            bot.execute(delete);
        } catch (TelegramApiException e) {
            e.printStackTrace();
        }
    }
    private static final Map<String, String> fileIdCache = new HashMap<>();

    public static String getFileId(String fileName) {
        return fileIdCache.get(fileName);
    }

    public static void saveFileId(String fileName, String fileId) {
        fileIdCache.put(fileName, fileId);
    }
}

