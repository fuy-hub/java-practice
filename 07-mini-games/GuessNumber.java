public class GuessNumber extends Game {
    private int minNum = 1, maxNum = 100, targetNum, inputNum;

    @Override
    public void play() {
        targetNum = (int)(Math.random() * 100) + 1;
        userGuess();
        endAndBackMenu();
    }

    private void userGuess() {
        System.out.println("猜數字遊戲開始\n======================");
        while(true) {
            System.out.printf("請輸入%d~%d之間的數字：", minNum, maxNum);
            inputNum = sc.nextInt();
            if (inputNum < minNum || inputNum > maxNum) {
                System.out.println("輸入錯誤\n");
                continue;
            }
            if (inputNum == targetNum) {
                System.out.println("恭喜猜對!!!\n");
                break;
            } else if (inputNum < targetNum) {
                System.out.println("數字太小了!\n");
                minNum = inputNum + 1;
            } else {
                System.out.println("數字太大了\n");
                maxNum = inputNum - 1;
            }
        }
    }
}
