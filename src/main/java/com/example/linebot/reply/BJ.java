package com.example.linebot.reply;

import com.linecorp.bot.messaging.model.Message;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BJ {
    private Deck deck;
    private ArrayList<Card> temoti;
    private ArrayList<Card> aite;
    Random rand = new Random();

    public BJ() {
        this.deck = new Deck();
        this.temoti = new ArrayList<>();
        this.aite = new ArrayList<>();
    }
    public List<Message> BJ1() {
        Text txt = new Text();
        List<Message> messages = new ArrayList<>();

        for (int i = 0; i < 2; i++) {
            int n = rand.nextInt(0, deck.Decksize());
            temoti.add(deck.drawCard(n));//手持ちにカードを追加
            int n1 = rand.nextInt(0, deck.Decksize());
            aite.add(deck.drawCard(n1)); //相手のカードを追加
        }

        messages.add(txt.reply("ブラックジャックを始めましょう！"));


        StringBuilder t = new StringBuilder("あなたの手札は\n");
        for (int i = 0; i < temoti.size(); i++) {
            Card c = temoti.get(i);
            t = t.append(c.print()).append("\n");
        }
        messages.add(txt.reply(t.toString().trim()));
        messages.add(txt.reply("(ドロー＝1,勝負＝2)数字を入力してください："));
        return messages;
    }

    public List<Message> BJ2(){
        List<Message> messages = new ArrayList<>();
        Text txt = new Text();

        messages.add(txt.reply("ドロー！"));
        int n = rand.nextInt(0, deck.Decksize());
        temoti.add(deck.drawCard(n));

        StringBuilder t = new StringBuilder("あなたの手札は\n");
        for (int i = 0; i < temoti.size(); i++) {
            Card c = temoti.get(i);
            t = t.append(c.print()).append("\n");
        }
        messages.add(txt.reply(t.toString().trim()));
        messages.add(txt.reply("(ドロー＝1,勝負＝2)数字を入力してください："));
        return messages;
    }

    public List<Message> play(){
        List<Message> messages = new ArrayList<>();
        Text txt = new Text();

        int sumPlayer = 0, sumCom = 0;
        sumPlayer = getTemoti();
        sumCom = getAite();

        while(sumCom < 16){
            int n = rand.nextInt(0, deck.Decksize());
            aite.add(deck.drawCard(n));
            sumCom = getAite();
        }

        messages.add(txt.reply("あなたの手札の合計は"+sumPlayer));
        if (sumPlayer == 21){
            messages.add(txt.reply("Black Jack!!\n＼(#^▽^#)／"));
        }
        messages.add(txt.reply("コンピュータの手札の合計は"+sumCom));

        if (sumPlayer > 21 && sumCom > 21) {
            messages.add(txt.reply("引き分けです"));
        }else if (sumPlayer == sumCom) {
            messages.add(txt.reply("引き分けです"));
        } else if (sumPlayer <= 21 && sumCom > 21) {
            messages.add(txt.reply("プレイヤーの勝ちです"));
        } else if (sumPlayer > 21 && sumCom <= 21) {
            messages.add(txt.reply("コンピュータの勝ちです"));
        } else if (sumPlayer > sumCom) {
            messages.add(txt.reply("プレイヤーの勝ちです"));
        } else {
            messages.add(txt.reply("コンピュータの勝ちです"));
        }
        return messages;
    }

    public List<Message> endPlay(){
        List<Message> messages = new ArrayList<>();
        Text txt = new Text();
        int sumPlayer = getTemoti();
        int sumCom = getAite();

        messages.add(txt.reply("ドロー！"));
        StringBuilder t = new StringBuilder("あなたの手札は\n");
        for (int i = 0; i < temoti.size(); i++) {
            Card c = temoti.get(i);
            t = t.append(c.print()).append("\n");
        }
        messages.add(txt.reply(t.toString().trim()));
        messages.add(txt.reply("あなたの手札の合計は"+sumPlayer+"\nバースト！"));
        messages.add(txt.reply("コンピュータの手札の合計は"+sumCom));

        if (sumCom > 21) {
            messages.add(txt.reply("引き分けです"));
        } else{
            messages.add(txt.reply("コンピュータの勝ちです"));
        }
        return messages;
    }

    public int getTemoti(){
        int sum = 0;
        for (int i = 0; i < temoti.size(); i++) {
            Card c = temoti.get(i);
            sum += c.getNumber();
        }
        return sum;
    }

    public int getAite(){
        int sum = 0;
        for (int i = 0; i < aite.size(); i++) {
            Card c = aite.get(i);
            sum += c.getNumber();
        }
        return sum;
    }

}