package com.example.linebot.reply;

import java.util.ArrayList;
import com.linecorp.bot.messaging.model.Message;
import com.linecorp.bot.messaging.model.TextMessage;

public class Menu {
    private ArrayList<Food> foods;
    private int sum;//合計金額
    private boolean flag;

    public Menu() {
        // 初期化処理
        this.foods = new ArrayList<>();
        this.sum = 0;
        this.flag = true;
    }

    public Message reply(){
        //メニュー作成
        Food food1 = new Food("ラーメン",800);
        foods.add(food1);
        Food food2 = new Food("チャーハン",500);
        foods.add(food2);
        Food food3 = new Food("ギョーザ",300);
        foods.add(food3);

        StringBuilder t = new StringBuilder("メニュー一覧\n");
        for (Food food : foods){
            t.append(food.print()).append("\n");
        }
        t.append("”ヘルプ”でコマンドヘルプを呼び出せます。");
        return new TextMessage(t.toString().trim());
    }

    public Message help(){
        return new TextMessage("コマンドヘルプ\n" +
                "商品名:注文が可能です\n" +
                "金額:現在の金額を表示します\n" +
                "会計:注文後の金額で会計します\n" +
                "会計後は注文ができませんのでご注意ください。");
    }
    public Message Order(String itemName) {
        //商品注文
        try {
            // メニューから該当する商品を検索
            for (Food food : foods) {
                if (food.getName().equals(itemName)) {
                    sum += food.getPrice();//金額の加算
                    return new TextMessage(itemName + "を注文しました。現在の合計金額は " + sum + " 円です。");
                }
            }

            throw new IllegalArgumentException(itemName + "はメニューに存在しない商品名です。");
        } catch (IllegalArgumentException | IllegalStateException e) {
            return new TextMessage("エラー: " + e.getMessage());
        } catch (Exception e) {
            return new TextMessage("予期しないエラーが発生しました。もう一度お試しください。");
        }
    }

    public Message howMany() {
        //勘定
        return new TextMessage("現在の合計金額は " + sum + " 円です。");
    }

    public Message account() {
        //会計
        if (sum == 0) {
            //注文していない場合(金額が0円)、注文がありませんと返す。
            return new TextMessage("注文がありません。商品名を入力してください。");
        }
        String message = "合計金額は " + sum + " 円です。\nご注文ありがとうございました。またのご利用をお待ちしております。";
        //状態をリセット
        sum = 0;
        flag = false; //メニューを非アクティブ化
        return new TextMessage(message);
    }

    public boolean CheckFlag(){
        return flag;
    }

    //リセットメソッド(あるキーワードで呼び出して注文間違いなどに対応)
    public Message resetMenu() {
        this.foods = new ArrayList<>();
        this.sum = 0;
        this.flag = true;
        return new TextMessage("初期化が完了しました。\n”メニュー”と再入力してください。");
    }
}
