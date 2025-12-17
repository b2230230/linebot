package com.example.linebot.reply;

import java.util.ArrayList;
import java.util.Collections;

public class Deck {
    private ArrayList<Card> cardList;

    public Deck() {
        String[] marks = new String[]{"ダイヤ","スペード","ハート","クローバー"};
        ArrayList<Card> cardList = new ArrayList<>();
        for (int i = 0; i < marks.length; i++) {
            String mark = marks[i];
            for (int j = 1; j < 14; j++) {
                Card card = new Card(mark,j);
                cardList.add(card);
            }
        }
        Collections.shuffle(cardList);
        this.cardList = cardList;
    }

    public Card drawCard(int n) {
        if (n < 0 || n > 51) {
            throw new IndexOutOfBoundsException();
        }
        Card card = cardList.remove(n);
        return card;
    }

    public int Decksize() {
        return cardList.size();
    }
}
