interface A {
    default void show(){
        System.out.println("This is A");
    }
}

interface B {
    default void show(){
        System.out.println("This is B");
    }
}

class C implements A , B{
    @Override
    public void show(){
        A.super.show();
        B.super.show();
    }
}

public class InterfacesPractice{
    public static void main(String[] args){
        C obj1 = new C();
        obj1.show();
    }
}