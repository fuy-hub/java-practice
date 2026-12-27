import java.util.Scanner;

public abstract class Game {
    protected Scanner sc = new Scanner(System.in);

    // 抽象方法：子類別必須實作
    public abstract void play();

    // 共用方法：遊戲結束後是否回主選單
    protected void endAndBackMenu() {
        System.out.print("遊戲結束，是否繼續?(Y/N)：");
        char judge = sc.next().charAt(0);
        sc.nextLine(); // 清掉 ENTER

        if (judge == 'Y' || judge == 'y') {
            clearScreen();
            MainMenu.main(null);
        } else {
            System.out.print("遊戲結束，按 Enter 離開...");
            sc.nextLine();
        }
    }

    // 方法多載：清畫面
    protected void clearScreen() {
        clearScreen(50);
    }

    protected void clearScreen(int lines) {
        for (int i = 0; i < lines; i++) System.out.println();
    }
}
