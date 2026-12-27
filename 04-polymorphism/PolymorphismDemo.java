class A{
    int a=1;
    static void SOP(Object o){
        System.out.print(o);
    } 
    void A(){
        SOP(11);
    }
    void A(int...a){
        SOP(12);
    }
    void A(int a,int b){
        SOP(13);    
    }
    void A(char a){
        SOP('a');
    }
}
class B extends A{
    int a=2;
    void A(){
        SOP(21);
    }
    void A(int... a){
        SOP(22);
    }
    void A(int a,int b){
        SOP(23);    
    }
    void A(char a){
        SOP('b');
    }
}
class C extends B{
    int a=3;
    void A(){
        SOP(31);
    }
    void A(int... a){
        SOP(32);
    }
    void A(int a,int b){
        SOP(33);    
    }
    void A(char a){
        SOP('c');
    }
}
class D extends C{
    int a=4;
    void A(){
        SOP(41);
    }
    void A(int... a){
        SOP(42);
    }
    void A(int a,int b){
        SOP(43);    
    }
    void A(char a){
        SOP('d');
    }
}
class E extends D{
    int a=5;
    void A(){
        SOP(51);
    }
    void A(int... a){
        SOP(52);
    }
    void A(int a,int b){
        SOP(53);    
    }
    void A(char a){
        SOP('e');
    }
}
class F extends B{
    int a=6;
    void A(){
        SOP(61);
    }
    void A(int... a){
        SOP(62);
    }
    void A(int a,int b){
        SOP(63);    
    }
    void A(char a){
        SOP('f');
    }
}
public class PolymorphismDemo {
    static void SOPL(){
        System.out.println();
    }
    static void SOP(Object o){
        System.out.print(o);
    }
    public static void main(String[]args){
        A aa = new A(); // A的變數，C exstends A 的 方法
        SOP(aa.a);
        aa.A();
        aa.A(10);
        aa.A(10,10);
        aa.A('a');
        SOPL();

        B bb = new B(); 
        SOP(bb.a);
        bb.A();
        bb.A(10);
        bb.A(10,10);
        bb.A('a');

        SOPL();

        C cc = new C();
        SOP(cc.a);
        cc.A();
        cc.A(10);
        cc.A(10,10);
        cc.A('a');

        SOPL();

        D dd = new D(); 
        SOP(dd.a);
        dd.A();
        dd.A(10);
        dd.A(10,10);
        dd.A('a');

        SOPL();
        
        E ee = new E(); 
        SOP(ee.a);
        ee.A();
        ee.A(10);
        ee.A(10,10);
        ee.A('a');

        SOPL();

        A ab = new B(); 
        SOP(ab.a);
        ab.A();
        ab.A(10);
        ab.A(10,10);
        ab.A('a');

        SOPL();

        A ac = new C(); // A的變數，C exstends A 的 方法
        SOP(ac.a);
        ac.A();
        ac.A(10);
        ac.A(10,10);
        ac.A('a');
        SOPL();

        A ad = new D(); 
        SOP(ad.a);
        ad.A();
        ad.A(10);
        ad.A(10,10);
        ad.A('a');
        SOPL();

        A ae = new E();
        SOP(ae.a);
        ae.A();
        ae.A(10);
        ae.A(10,10);
        ae.A('a');
        SOPL();

        B bc = new C(); 
        SOP(bc.a);
        bc.A();
        bc.A(10);
        bc.A(10,10);
        bc.A('a');
        SOPL();

        B bd = new D(); 
        SOP(bd.a);
        bd.A();
        bd.A(10);
        bd.A(10,10);
        bd.A('a');
        SOPL();

        B be = new E(); 
        SOP(be.a);
        be.A();
        be.A(10);
        be.A(10,10);
        be.A('a');
        SOPL();

        C cd = new D(); 
        SOP(cd.a);
        cd.A();
        cd.A(10);
        cd.A(10,10);
        cd.A('a');
        SOPL();

        C ce = new E(); 
        SOP(ce.a);
        ce.A();
        ce.A(10);
        ce.A(10,10);
        ce.A('a');
        SOPL();

        D de = new E();
        SOP(de.a);
        de.A();
        de.A(10);
        de.A(10,10);
        de.A('a');
        SOPL();
        
        B bf = new F();
        SOP(bf.a);
        bf.A();
        bf.A(10);
        bf.A(10,10);
        bf.A('a');
        SOPL();
    }
}