package com.pkonopacki1.messager;

public class DiscordMessager implements Messager {

    @Override
    public void sendMessage(String message) {
        System.out.println("Discord: " + message);
    }

}
