package com.example.linebot;

import com.example.linebot.reply.*;
import com.linecorp.bot.messaging.model.Message;
import com.linecorp.bot.messaging.model.TextMessage;
import com.linecorp.bot.spring.boot.handler.annotation.EventMapping;
import com.linecorp.bot.spring.boot.handler.annotation.LineMessageHandler;
import com.linecorp.bot.webhook.model.MessageContent;
import com.linecorp.bot.webhook.model.MessageEvent;
import com.linecorp.bot.webhook.model.TextMessageContent;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@LineMessageHandler
public class CallBack {

    // 文章で話しかけられたとき（テキストメッセージのイベント）に対応する
    @EventMapping
    public List<Message> handleMessage(MessageEvent event) {
        MessageContent mc = event.message();
        switch (mc) {
            case TextMessageContent tmc:
                String text = tmc.text();
                // 特定のコマンドに応じて処理を切り分ける
                if ("BJ".equalsIgnoreCase(text) || bj != null) {
                    return buildReplys(text);//if文で複数返信可能なbuildReplysに移行
                } else {
                    return Arrays.asList(buildReply(text)); //既存の単発返信が可能
                }
            default:
                // それ以外のメッセージだったとき
                throw new RuntimeException("対応していないメッセージ");
        }
    }

    // 単発返信用のbuildReply(返り値Message)
    private Menu menu;

    public Message buildReply(String text) {
        if (menu != null) {
            // menu起動時は以下のswitch文を使用
            switch (text) {
                case "メニュー":
                    return menu.reply();//再表示
                case "ヘルプ":
                    return menu.help();
                case "会計":
                    Message accountMessage = menu.account();
                    if (menu.CheckFlag() == true) {
                        // 何も注文していなければflagがfalseにならないようになっている
                        // その場合menuをリセットせず続行
                        return accountMessage;
                    }
                    menu = null; // 会計後にmenuをリセット
                    return accountMessage;
                case "金額":
                    return menu.howMany();
                default:
                    return menu.Order(text);//注文
            }
        } else switch (text) {
            // 送信された文字列の内容で、返答するメッセージのクラスを選んでインスタンス化し、返答メッセージを作る
            // 初期設定では、どんな文字を送ってもおうむ返しをする
            case "おみくじ":
                Omikuji omikuji = new Omikuji();
                return omikuji.reply();
            case "こんにちは":
                Greet greet = new Greet();
                return greet.reply();
            case "こんばんは":
                Greet greet2 = new Greet();
                return greet2.reply();
            case "おはよう":
                Greet greet3 = new Greet();
                return greet3.reply();
            case "メニュー":
                menu = new Menu();
                return menu.reply();
            default:
                Parrot parrot = new Parrot(text);
                return parrot.reply();
        }
    }

    //以下は複数回返信したかった際のものです。採点しなくて大丈夫です。
    //複数返信可能なbuildReplys
    private BJ bj;

    public List<Message> buildReplys(String text) {
        if (bj != null) {
            // bj起動時は以下のswitch文を使用
            switch (text) {
                case "BJ":
                    bj = new BJ();
                    return bj.BJ1();
                case "1":
                    List<Message> messages = bj.BJ2();
                    List<Message> endMessages = bj.endPlay();
                    if (bj.getTemoti() > 21){
                        bj = null;
                        return endMessages;
                    }else {
                        return messages;
                    }
                case "2":
                    List<Message> LastMessages = bj.play();
                    bj = null;
                    return LastMessages;
                default:
                    return Arrays.asList(new TextMessage("有効なコマンドを入力してください。"));
            }
        } else { switch (text) {
                // 特定の文章では複数回返答が可能なbuildReplysを使用できる。
                case "BJ":
                    bj = new BJ();
                    return bj.BJ1();
                default:
                    return Arrays.asList(new TextMessage("コマンドが不明です。"));
            }
        }
    }
}