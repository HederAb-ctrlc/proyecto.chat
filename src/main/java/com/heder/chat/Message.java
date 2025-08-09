package com.heder.chat;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class Message{
    private final List<String> messages = new ArrayList<>();

    public synchronized List<String> getMessages() {
        return new ArrayList<>(messages);
    }

    public synchronized void addMessage(String message) {
        messages.add(message);
    }

    public synchronized void removeMessage(String message) {
        messages.remove(message);
    }
}