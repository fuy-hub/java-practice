class AA{
    int n=0;
    static{
        SOP("A");
    }
    static void SOP(Object... o){
        for(Object e:o) System.out.print(e);
    }
    AA(){
        SOP(this.n);
        AA();
    }
    AA(int n){ // This n is 20
        this();
        this.n=n;
        SOP(this.n);
        AA(n);
    }
    AA(int... n){
        this(n[0]);
        this.n=n[1];
        SOP(this.n);
    }
    void AA(){
        AA(n);
        SOP(this.n);
    }
    void AA(int n){
        AA(n, this.n);
        SOP(this.n);
    }
    void AA(int... n){
        SOP(n[0]);
    }
}
class ConstructorOrder{
    public static void main(String[] args) {
    /* 
       init AA(20,30)
       static print("A") -> constructor AA(int... n) -> constructor AA(int n) -> constructor AA() print(0)
       -> method void AA() -> method void AA(int n) -> method void AA(int... n) print(0) -> method void AA(int n) print(0)
       -> method void AA() print(0) -> constructor AA() -> constructor AA(int n) this.n=20 print(20) 
       -> method void AA(int n) -> method void AA(int... n) print(20) -> method void AA(int n) print(20)
       -> constructor AA(int... n) this.n=30 print(30)
    */  
        new AA(20,30);
    /*  
        constructor AA() print(0) -> method void AA() -> method void AA(int n)
        -> method void AA(int... n) print(0) -> method void AA(int n) print(0)
        -> method void AA() print(0)
    */    
        new AA();
    //  之前初始化n值改變，不會影響到後面初始化的n值
    }
}