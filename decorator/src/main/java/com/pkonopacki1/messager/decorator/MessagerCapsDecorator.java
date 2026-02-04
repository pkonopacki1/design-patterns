package com.pkonopacki1.messager.decorator;

import com.pkonopacki1.messager.Messager;

public class MessagerCapsDecorator extends MessagerDecorator {

    public MessagerCapsDecorator(Messager messager) {
        super(messager);
    }

    @Override
    public void sendMessage(String messsage) {
        String capsMessage = messsage.toUpperCase();
        super.sendMessage(capsMessage);
    }

}
