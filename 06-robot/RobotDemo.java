import java.util.Scanner;
interface Machine{ // 定義介面
    public static final int VERSION = 1;
    public static final int DELAYTIME = 1;
    public abstract String start();
    public default void check(){ 
        System.out.println("系統出錯");
    }
    public default void SOP(Object... o){
        for(Object e:o) System.out.print(e);
    }
}
interface Battery{
    public abstract void charge();
    public abstract String getCurrentPower();
}
interface Robot extends Machine { 
    public static Scanner sc= new Scanner(System.in);
    String move(double speed);
}
abstract class BaseRobot implements Robot{
    public String start(){ // 實作
        delay();
        return "啟動機器人";
    } 
    public abstract double userControl(); // 新增
    public abstract String move(double speed); // 保留
    public abstract String stop(); // 新增 
    public abstract void delay(); // 新增
}
class IndustrialRobot extends BaseRobot implements Battery{
    private int currentPower = 100; // private 只能在此類別運作，Base類Robot的Power，預計之後加不同功能類Robot，讓他們進行協作
    public void delay(){ // 實作
        try {
           Thread.sleep(DELAYTIME*1000);
        } catch (InterruptedException e) {
            check();
        }
    }
    public void charge(){
        while(currentPower < 100){
            SOP("電池充電中");
            currentPower++;
        }
        SOP("電池充滿");
    }
    public String getCurrentPower(){
        return "電量：" + currentPower;
    }
    @Override
    public double userControl(){ // 實作
        SOP("請輸入移動距離：");
        return sc.nextDouble();
    }
    @Override
    public String move(double speed){ // 覆寫override
        currentPower-=speed; // 預計之後加沒電後，呼叫充電流程代碼
        delay();
        return "移動機器人"+speed+"公尺";
    }
    public String stop(){ // 實作
        delay();
        return "停止機器人";
    }

}


public class RobotDemo{
    static void SOP(Object o){
        System.out.print(o);
    }
    static void SOPL(Object o){
        System.out.println(o);
    }
    public static void main(String[]args){
        IndustrialRobot IRobot = new IndustrialRobot();
        SOPL("Robot Version:"+IRobot.VERSION);
        SOPL("==============");
        SOPL(IRobot.start());
        SOPL(IRobot.move(IRobot.userControl()));
        SOPL(IRobot.stop());
        SOPL(IRobot.getCurrentPower());
        }
    }
