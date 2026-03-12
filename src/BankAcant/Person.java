package BankAcant;

public class Person {
    String name;
    int age;
    String email;
    String profession;
    boolean status;

    public Person(String name, int age, String email, String profession, boolean status){
        this.name = name;
        this.age = age;
        this.email = email;
        this.profession = profession;
        this.status = status;
    }

    public  void printInfo(){
        System.out.println(name);
        System.out.println(age);
        System.out.println(email);
        System.out.println(profession);
        System.out.println(status);


    }
}
