package com.example.linebot.reply;

import com.linecorp.bot.messaging.model.TextMessage;

public class Text {

    public TextMessage reply(String T) {
    return new TextMessage(T);
    }

}
