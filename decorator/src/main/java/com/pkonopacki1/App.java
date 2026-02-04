package com.pkonopacki1;

import com.pkonopacki1.messager.DiscordMessager;
import com.pkonopacki1.messager.Messager;
import com.pkonopacki1.messager.decorator.MessagerCapsDecorator;
import com.pkonopacki1.messager.decorator.MessagerEncryptDecorator;

public class App {
    public static void main(String[] args) {
        String message = "Hello World!";

        Messager messager = new MessagerEncryptDecorator(new DiscordMessager());
        messager.sendMessage(message);

        messager = new MessagerCapsDecorator(new DiscordMessager());
        messager.sendMessage(message);

        messager = new MessagerEncryptDecorator(new MessagerCapsDecorator(new DiscordMessager()));
        messager.sendMessage(message);
    }
}
