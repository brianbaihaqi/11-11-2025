public class Person {
    String name;
    int age;
    String addres;
    String phoneNumber;

    public Person(String name, int age, String addres, String phoneNumber){
        this.name = name;
        this.age = age;
        this.addres = addres;
        this.phoneNumber = phoneNumber;
    }

    public void display(){
        System.out.println("====Person Info====");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Addres: " + addres);
        System.out.println("phoneNumber: "+ phoneNumber);
       
    }
    
}
