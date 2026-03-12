class species {
    String name;
    int age;

    void makeSound(){
        System.out.println("animal makes sound");
    }
}
class Dog extends species{
    String breed;
    void fetch(){
        System.out.println("the dog is fetching");
    }
    void makeSound(){
        System.out.println("the dog barks");
    }
}
class cat{
    String name;
    void makeSound(){
        System.out.println("cat meows");
    }
    void climb(){
        System.out.println("cat is climbing");
    }
}
public class Main{
    public static void main(String[] args) {
    //     Dog s1 = new Dog();
    //     s1.name="puppy";
    //     s1.age=5;
    //     s1.makeSound();
    //   System.out.println(s1.name);
    cat c1=new cat();
    c1.name="kitty";
    System.out.println(c1.name);
    c1.climb();


    }
}
