package org.bot.telegrambot.handler;

import org.bot.telegrambot.BotUtils;
import org.bot.telegrambot.menu.MainMenu;
import org.bot.telegrambot.menu.ShopMenu;
import org.bot.telegrambot.menu.freefire.*;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.CallbackQuery;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class CallbackHandler {
    private final TelegramLongPollingBot bot;

    public CallbackHandler(TelegramLongPollingBot bot) {
        this.bot = bot;
    }
    public void handle(CallbackQuery query) throws TelegramApiException {
        long chatId = query.getMessage().getChatId();
        String data = query.getData();
        String firstName = query.getFrom().getFirstName();
        switch (data) {
            case "main_menu"->{
                BotUtils.deleteLast(bot, chatId);
                new MainMenu(bot, chatId).send(firstName);

            }
            case "shop"-> {
                BotUtils.deleteLast(bot, chatId);
                new ShopMenu(bot, chatId).send(firstName);
            }
            case "cat_free fire"->{
                BotUtils.deleteLast(bot, chatId);
                new FreefireMenu(bot, chatId).send(firstName);

            }
            case "ff_diamonds"-> {
                BotUtils.deleteLast(bot, chatId);
                new DiamondsMenu(bot, chatId).send(firstName);

            }
            case "ff_vouchers" -> {
                BotUtils.deleteLast(bot, chatId);
                new VouchersMenu(bot, chatId).send();
            }
            case "ff_passes" -> {
                BotUtils.deleteLast(bot, chatId);
                new PassesMenu(bot, chatId).send();
            }
            case "cat_pubg" -> {
                BotUtils.deleteLast(bot, chatId);
                SendMessage msg = new SendMessage();
                msg.setChatId(String.valueOf(chatId));
                msg.setText("🚧 PUBG Mobile — скоро появится!");
                bot.execute(msg);
            }

            case "cat_roblox" -> {
                BotUtils.deleteLast(bot, chatId);
                SendMessage msg = new SendMessage();
                msg.setChatId(String.valueOf(chatId));
                msg.setText("🚧 Roblox — скоро появится!");
                bot.execute(msg);
            }


            default -> {
                if (data.startsWith("card_")) {
                    BotUtils.deleteLast(bot, chatId);
                    new CardMenu(bot, chatId).send(data.substring(5));
                }
            }
        }}}