
     class java2 {

         void display() {
             System.out.println("I Love java");
         }

     }

     class java1 extends java2 {

         void run() {
             System.out.println(" I am surya ");
         }

     }
    class singlelevelInheritance{
     public static void main(String[] args) {
         java1 s= new java1();
         s.run();
         s.display();

     }}



