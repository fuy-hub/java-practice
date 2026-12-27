import java.util.Scanner;

public class MainMenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("請選擇要遊玩的小遊戲(1/2/3)：");
        System.out.println("=========================");
        System.out.println("1. 猜數字遊戲");
        System.out.println("2. 幾A幾B遊戲");
        System.out.println("3. 剪刀石頭布");
        int option = sc.nextInt();

        Game game = null;
        switch(option) {
            case 1: game = new GuessNumber(); break;
            case 2: game = new XAYBGame(); break;
            case 3: game = new RPSGame(); break;
            default:
                System.out.println("沒有這個選項");
                return;
        }
        game.clearScreen();
        game.play(); // 多型：執行各遊戲自己的 play()
    }
}
