package com.pkonopacki1.messager.decorator;

import com.pkonopacki1.messager.Messager;

public class MessagerEncryptDecorator extends MessagerDecorator {

    public MessagerEncryptDecorator(Messager messager) {
        super(messager);
    }

    @Override
    public void sendMessage(String messsage) {
        String encryptedMessage = encryptMessage(messsage);
        super.sendMessage(encryptedMessage);
    }

    private String encryptMessage(String message) {
        // Simple encryption logic (Caesar cipher with shift of 3 for demonstration)
        StringBuilder encrypted = new StringBuilder();
        for (char c : message.toCharArray()) {
            encrypted.append((char) (c + 3));
        }
        return encrypted.toString();
    }

}
