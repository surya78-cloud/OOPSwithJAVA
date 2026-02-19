interface Java1 {
    void display();
}

interface Java2 {
    void run();
}

class Java3 implements Java1, Java2 {

    public void display() {
        System.out.println("I Love Java");
    }

    public void run() {
        System.out.println("I am Surya");
    }

}

public class MultipleInheritance {

    public static void main(String[] args) {

        Java3 obj = new Java3();

        obj.display();
        obj.run();

    }

}
