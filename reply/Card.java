package com.example.linebot.reply;

public class Card {
    private String mark;
    private int number;

    public Card(String mark, int number) {
        this.mark = mark;
        this.number = number;
    }

    public String print() {
        return mark + "の" + number;
    }

    public int getNumber() {
        return number;
    }
}
