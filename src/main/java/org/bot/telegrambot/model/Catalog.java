package org.bot.telegrambot.model;

import java.net.IDN;
import java.util.LinkedHashMap;
import java.util.Map;

public class Catalog {
    private static final Map<String, Product> PRODUCTS = new LinkedHashMap<>();

    static {
        // Free Fire — Алмазы
        add("ff_d_105","Free Fire", 105, "Алмазов💎", 95);
        add("ff_d_210","Free Fire", 210, "Алмазов💎", 190);
        add("ff_d_326","Free Fire", 326, "Алмазов💎", 280);
        add("ff_d_546","Free Fire", 546, "Алмазов💎", 460);
        add("ff_d_652","Free Fire", 652, "Алмазов💎", 540);
        add("ff_d_1113","Free Fire", 1113, "Алмазов💎", 870);
        add("ff_d_2398","Free Fire", 2398, "Алмазов💎", 1750);
        add("ff_d_6160","Free Fire", 6160, "Алмазов💎", 3950);

        // Free Fire — Ваучеры
        add("ff_v_lite",   "Free Fire", 90,   "💎 Еженедельный LITE",  65);
        add("ff_v_week",   "Free Fire", 450,  "💎 Ваучер на неделю",   175);
        add("ff_v_month",  "Free Fire", 2600, "💎 Ваучер на месяц",    800);

// Free Fire — Эво-пропуск
        add("ff_evo_3",    "Free Fire", 3,  "дня Эво-пропуск 🔫",   85);
        add("ff_evo_7",    "Free Fire", 7,  "дней Эво-пропуск 🔫",  130);
        add("ff_evo_30",   "Free Fire", 30, "дней Эво-пропуск 🔫",  365);

// Free Fire — Пропуск прокачки
        add("ff_pass_6",   "Free Fire", 6,  "lvl Пропуск прокачки 💳", 70);
        add("ff_pass_10",  "Free Fire", 10, "lvl Пропуск прокачки 💳", 100);
        add("ff_pass_15",  "Free Fire", 15, "lvl Пропуск прокачки 💳", 110);
        add("ff_pass_20",  "Free Fire", 20, "lvl Пропуск прокачки 💳", 120);
        add("ff_pass_25",  "Free Fire", 25, "lvl Пропуск прокачки 💳", 120);
        add("ff_pass_30",  "Free Fire", 30, "lvl Пропуск прокачки 💳", 130);
        add("ff_pass_all", "Free Fire", 0,  "Весь уровень 💸",         525);

    }

    private static void add(String id, String game, int amount, String currency, int price) {
        PRODUCTS.put(id, new Product(id, game, amount, currency, price));
    }
    public static Product get (String id){
        return PRODUCTS.get(id);
    }
    public static boolean has (String id){
        return PRODUCTS.containsKey(id);
    }
}

