public class NestedTryCatch {

    public static void main(String[] args) {

        try {

            int arr[] = {10, 20, 30, 40};

            // Outer try exception
            arr[1] = 20 / 0;

            try {

                // Inner try exception
                System.out.print("Value is " + arr[4]);
                System.out.print("Value gets updated");

            }

            catch (ArrayIndexOutOfBoundsException e) {

                System.out.println("Inner catch block: " + e);

            }

        }

        catch (ArithmeticException e) {

            System.out.println("Outer catch block: " + e);

        }

    }
}
