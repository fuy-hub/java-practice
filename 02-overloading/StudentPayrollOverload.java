import java.util.Scanner;
class studentInfo {
    //存取修飾詞 public -> any,protected -> extends,(default access) -> 同一package,private ->同一class
    public String grade;
    protected String name,ID;
    private int hourTotal;
    private double hourMoney;
    private String workName; 
    String phone;
    public void setValue(){ // 給私有屬性賦值
        workName = StudentPayrollOverload.sc.next(); //next是讀取空白前，nextLine讀取整行
        hourMoney = StudentPayrollOverload.sc.nextDouble();
        hourTotal = StudentPayrollOverload.sc.nextInt();
    }
    // overload
    public String getValue(String isStr){
        return workName;
    }
    public int getValue(int isInt){
        return hourTotal;
    }
    public double getValue(double isDouble){
        return hourMoney;
    }
    public double getTotalMoney(){ // 在同一類別中可調用私有屬性
        return hourMoney*hourTotal;
    }
}
public class StudentPayrollOverload{
    public static Scanner sc = new Scanner(System.in); // 在StudentPayrollOverload類別中宣告
    public static void SOP(Object o) {
        System.out.print(o);
    }
    public static void main(String[]arg) {
        SOP("請輸入有幾位學生：");
        studentInfo[] studentNum = new studentInfo[sc.nextInt()]; // 建立類別陣列
        for(int i=0;i<studentNum.length;i++){
            studentNum[i] = new studentInfo(); // 初始化
            SOP("請輸入第"+(i+1)+"位學生的姓名 學號 年級 電話(用空白做間隔)："); 
            studentNum[i].name=sc.next();
            studentNum[i].ID=sc.next();
            studentNum[i].grade=sc.next();
            studentNum[i].phone=sc.next();
            SOP("請輸入第"+(i+1)+"位學生的工讀職業 時薪(double) 工作時數(int) (用空白做間隔)：");
            studentNum[i].setValue();
            studentNum[i].getTotalMoney();
        }
        // 輸出全部資訊
        SOP("\n學生資訊清單\n\n");
        for(int i = 0;i < studentNum.length;i++){
            SOP("-----------------------\n");
            SOP("姓名："+studentNum[i].name+"\n");
            SOP("學號："+studentNum[i].ID+"\n");
            SOP("年級："+studentNum[i].grade+"\n");
            SOP("電話："+studentNum[i].phone+"\n");
            // overload 方法名稱相同，根據輸入參數型態不同，調用對應方法
            SOP("職業："+studentNum[i].getValue("0")+"\n");
            SOP("時薪："+studentNum[i].getValue(0.0)+"\n");
            SOP("工時："+studentNum[i].getValue(0)+"\n");
            SOP("總計薪資："+studentNum[i].getTotalMoney()+"\n");
        }
    }    
}
