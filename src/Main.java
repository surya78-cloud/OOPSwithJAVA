public class Main {

    public static void main(String[] args) {

        try {

            int a = 10;
            int b = 0;

            int c = a / b;   // error

            System.out.println(c);

        }
        catch (Exception e) {

            System.out.println("Error occurred");

        }

    }
}
