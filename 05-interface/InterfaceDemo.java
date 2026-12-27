interface Z{
    int num=1;
    void Z1();
    void Z2();
    default void SOP(Object o){
        System.out.print(o);
    }
    default void Z3(){         // 不是抽象方法是預設方法
        for(int i=0;i<10;i++)SOP(i);
    }
} 
interface Y extends Z{
    public default void Z3(){  // 在Y介面覆寫(override)Z介面中Z3()方法
        for(int i=1;i<11;i++)SOP(i);
    } 
                               // 介面Y新增Z4(),Z5()抽象方法   
    public abstract void Z4();
    public abstract void Z5();
}
abstract class X implements Y{ // 沒實作完every abstract method
    public void Z1(){          // 開始實作去掉 abstract
        SOP(num);
    }
    public void Z4(){
        int sum=0;
        for(int i=0;i<11;i++)sum+=num;
        SOP(sum);
    }
    // 沒有實作的抽象方法要寫出
    public abstract void Z2();
    public abstract void Z3();
}
// 介面變數只有常數 常數性質 1.宣告時必須賦值 2.不可再次賦值修改
class I extends X{
    public void Z2(){

    }
    public void Z3(){

    }
    public void Z5(){
        
    }
}
// 定義介面A
interface A{
    String 店名 = "好喝"; // public static final String 
    void AA(); // public abstract void AA(); abstract抽象和default互斥
    void BB();
    default void SOP(Object o){ 
        // public default void SOP 這裡default是關鍵字，不是存取修飾元
        // default 可以讓interface 的子孫類別繼承此method
        // 簡單來說 default 意即在 interface 中實作
        System.out.print(o);
    }
}
// 類別B實作介面A
class B implements A{
    public  void AA(){ // implements method AA()
        SOP("A");
    }
    public void BB(){ // implements method BB()
        SOP("B");
    }
}
// 類別C繼承類別B
class C extends B{
    public void BB(){ // 在子類別C覆寫(override)父類別B中的BB()方法
        SOP("B");
    }
    public void CC(){ // 在子類別C新增CC()方法
        SOP("C1");
    }
}
// 類別D繼承類別A
abstract class D extends C{
    public void CC(){
        SOP("C2");
    }
    abstract void DD();
}

// 介面E繼承介面A
interface E extends A{
    // 在子介面E新增AA(int...a),BB(int...a) 抽象方法
    void AA(int...a);
    void BB(int...a);
    default void AA(){ // 在java 8以後 default出現，打破常規使可在介面中實作
    }
}
abstract class F implements E{
    public void AA(int...a){
      SOP("1"); 
    }
} 
interface T {
    void nn();
}
abstract class H implements A {
    public abstract void DD();
    public void AA(){
        System.out.print("cA");
    }
    public void EE(){
    }
}
class K implements A {  //有括號{}就n實作
    public void AA(){

    }
    public void BB(){
    
    }
}
class G extends K implements A,E,T {
    String[] s = {"1","2","3","4","5","6","7","8","9"};
    // A中AA() BB()在K中實作
    // E中AA(int...a),BB(int...a) 
    public void AA(int...a){

    }
    public void BB(int...a){

    }
    public void nn(){
        for(String e:s)SOP(e);
    }
}
public class InterfaceDemo{
    static void SOP(Object o){
        System.out.println(o);
    }
    public static void main(String[]args){   
        B b = new B();
        C c = new C();
        G g = new G();
        I i = new I();    
        c.AA();
        c.BB();   
        c.CC();  
        SOP(c.店名);
        b.AA();
        g.nn();
        i.Z4();
    }
}