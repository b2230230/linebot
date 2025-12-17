package com.example.linebot.reply;

public class Food {
    private String name;
    private int price;

    public Food(String name, int price) {
        this.name = name;
        this.price = price;
    }

    public String print(){
        return name + ":" + price + "円";
    }

    public int getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }
}