//super keyword

// class Animal {

//     int age = 14;
//     Animal(String name) {
//         System.out.println(name);
//     }
//     void makesound(){
//         System.out.println("animals make sound" );
//     }
// }

// class Dog extends Animal {
//     Dog() {
//         super("monkey D luffy");
//         super.makesound();
//         System.out.println("Dog");
//         System.out.println(super.age);
//     }
// }

// public class main1 {
//     public static void main(String[] args) {
//         Dog d1 = new Dog();
//     }
// }


class  Person{
    String name;
     Person(String name){
      this.name=name;
      //   System.out.println(name);

     }
     void makenoise(){
        System.out.println("man makes noise");
     }
    }
     class Employee extends Person{
        int emplopyeeid = 1001;
        Employee(String name){
            super(name);
            super.makenoise();
            System.out.println(name);
        }
}
public class main1 {
   public static void main(String[] args) {
      Employee e1 = new Employee("luffy");
      
   }
   
}
