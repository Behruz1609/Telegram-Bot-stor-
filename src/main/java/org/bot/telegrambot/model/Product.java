package org.bot.telegrambot.model;

import javax.swing.*;

public class Product {
    private String id;
    private String game;
    private int amount;
    private String currency;
    private  int price ;

    public Product(String id, String game, int amount ,String currency ,  int price) {
        this.id = id;
        this.price = price;
        this.currency = currency;
        this.amount = amount;
        this.game = game;
    }

    public String getId() {
        return id;
    }

    public int getAmount() {
        return amount;
    }

    public int getPrice() {
        return price;
    }

    public String getCurrency() {
        return currency;
    }

    public String getGame() {
        return game;
    }
    public String getName() {
        return amount + " " + currency;
    }
}

