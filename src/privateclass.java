public class privateclass {
    private String name="surya" ;
    private int age=21;
    private String country="india";


    public int getage(){
        return age;
    }
    public String getName(){
        return name;
    }
    public String getCountry(){
        return country;
    }
    public void setCountry(String county){
        this.country=country;
    }
    public void setName(String name){
        this.name =name;
    }
    public void setAge(int age){
        this.age = age;
    }



    public static void main(String[] args) {
        privateclass s1 = new privateclass();
        s1.setName("sujeet");
        s1.setAge(30);
        s1.setCountry("india");


        System.out.println("the name is "+s1.getName()+" the age is "+s1.getage()+"the country is "+s1.getCountry());
        System.out.println("this code is being performed by surya pratap chauhan and roll no is 2400320101144");
    }



}
