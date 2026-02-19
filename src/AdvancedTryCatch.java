public class AdvancedTryCatch {

    public static void main(String[] args) {

        try {

            int a[] = {10, 20, 30, 40};

            System.out.print("value of 5th element is " + a[4]);

        }

        catch (ArithmeticException e) {

            System.out.println(e);

        }

        catch (ArrayIndexOutOfBoundsException e) {

            System.out.println(e);

        }

        catch (Exception e) {

            System.out.println(e);

        }

    }
}
