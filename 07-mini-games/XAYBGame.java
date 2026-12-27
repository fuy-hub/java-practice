public class XAYBGame extends Game {
    private int[] targetNumArray = new int[4];
    private int[] inputNumArray = new int[targetNumArray.length];

    @Override
    public void play() {
        generateTarget();
        System.out.println("幾A幾B遊戲開始\n======================");
        System.out.printf("請連續輸入%d位不重複數字：\n", targetNumArray.length);
        userGuess();
        endAndBackMenu();
    }

    private void generateTarget() {
        for (int i = 0; i < targetNumArray.length; i++) {
            targetNumArray[i] = (int)(Math.random() * 10);
            for (int j = 0; j < i; j++) {
                if (targetNumArray[i] == targetNumArray[j]) {
                    i--;
                    break;
                }
            }
        }
    }

    private void userGuess() {
        int A, B, inputNum;

        while(true) {
            A = B = 0;
            inputNum = sc.nextInt();
            int tmp = inputNum;
            for (int i = targetNumArray.length - 1; i >= 0; i--) {
                inputNumArray[i] = tmp % 10;
                tmp /= 10;
            }
            for (int i = 0; i < targetNumArray.length; i++) {
                if (inputNumArray[i] == targetNumArray[i]) A++;
                else {
                    for (int j = 0; j < targetNumArray.length; j++) {
                        if (inputNumArray[i] == targetNumArray[j]) { B++; break; }
                    }
                }
            }
            System.out.printf("A:%d, B:%d\n\n", A, B);
            if (A == targetNumArray.length) {
                System.out.println("恭喜猜對!!!");
                break;
            }
        }
    }
}
