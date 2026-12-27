public class RPSGame extends Game {
    private int inputOption, computerOption;

    @Override
    public void play() {
        runGame();
        endAndBackMenu();
    }

    private void runGame() {
        gameLoop:
        while(true) {
            computerOption = (int)(Math.random() * 3) + 1;
            System.out.print("請輸入1(剪刀)/2(石頭)/3(布)：");
            inputOption = sc.nextInt();

            switch(inputOption) {
                case 1:
                    if (computerOption == 1) System.out.println("平手");
                    else if (computerOption == 2) System.out.println("你輸了");
                    else { System.out.println("你贏了"); break gameLoop; }
                    break;
                case 2:
                    if (computerOption == 1) { System.out.println("你贏了"); break gameLoop; }
                    else if (computerOption == 2) System.out.println("平手");
                    else System.out.println("你輸了");
                    break;
                case 3:
                    if (computerOption == 1) System.out.println("你輸了");
                    else if (computerOption == 2) { System.out.println("你贏了"); break gameLoop; }
                    else System.out.println("平手");
                    break;
            }
        }
    }
}
