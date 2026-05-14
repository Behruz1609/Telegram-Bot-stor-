package org.bot.telegrambot;

import java.io.InputStream;
import java.util.Properties;

public class BotConfig {
    private static  final Properties props = new Properties();
    static {
        try(InputStream input = BotConfig.class
                .getClassLoader().getResourceAsStream("application.properties")){
            props.load(input);
        }catch (Exception e){
            throw new RuntimeException("Не найден application.properties",e);
        }
    }
    public static String getToken(){
        return props.getProperty("bot.token");
    }
    public static String getUsername(){
        return props.getProperty("bot.username");
    }
}
