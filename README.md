# Java 物件導向練習

大學程式設計課的練習，每個資料夾是一個主題。

| 資料夾 | 主題 | 內容 |
|---|---|---|
| `01-encapsulation` | 封裝 | 用 private 屬性和公開方法計算學生工讀薪資 |
| `02-overloading` | 方法多載 | 同一個方法名稱，依參數型態回傳不同資料 |
| `03-constructor-order` | 建構子 | 觀察 static 區塊、`this()` 和多載方法的執行順序 |
| `04-polymorphism` | 繼承與多型 | 比較父類別變數指向子類別物件時，屬性和方法的結果 |
| `05-interface` | 介面與抽象類別 | 介面繼承、default 方法和多重實作 |
| `06-robot` | 綜合練習 | 用介面和抽象類別設計機器人的啟動、移動和電量 |
| `07-mini-games` | 小遊戲 | 猜數字、幾A幾B、剪刀石頭布，三個遊戲繼承同一個抽象類別 |

## 執行方式

需要安裝 JDK。以 `06-robot` 為例：

```
cd 06-robot
javac -encoding UTF-8 RobotDemo.java
java RobotDemo
```

小遊戲從 `MainMenu` 開始：

```
cd 07-mini-games
javac -encoding UTF-8 *.java
java MainMenu
```

`07-mini-games` 開發過程使用生成式 AI 輔助。
