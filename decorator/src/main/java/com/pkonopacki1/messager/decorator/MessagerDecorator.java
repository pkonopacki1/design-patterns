package com.pkonopacki1.messager.decorator;

import com.pkonopacki1.messager.Messager;

public class MessagerDecorator implements Messager {

    Messager messager;

    public MessagerDecorator(Messager messager) {
        this.messager = messager;
    }

    public void sendMessage(String messsage) {
        messager.sendMessage(messsage);
    }

}
