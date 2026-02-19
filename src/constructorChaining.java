class A {
    A(){
        System.out.println("this is class A");
    }
}
class B extends A {
    B(){
        System.out.println("this is class B");
    }
}
public class constructorChaining {
    public static void main(String[] args) {
        A s= new B();

    }
}
