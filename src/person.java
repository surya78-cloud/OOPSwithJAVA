public class person {
    String name ;
    int age;
    person(String n, int a) {

        name = n;
        age = a;

    }
    public void display(){
        System.out.println("the name "+name+"the age is "+age);
    }


    public static void main(String[] args) {
        person s1 = new person("sujeet",50);
        s1.display();

    }
}

