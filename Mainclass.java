

//     class Ashik{
//         void talk(){
//             System.out.println(" he talks");
//         }
//     }
//     class beno extends Ashik{
//         void drive(){
//             System.out.println("he drives a chiron");
//         }
//     }
//     public class Mainclass{

//      public static void main(String[] args) {
//         beno a1= new beno();
//         a1.talk();
//         a1.drive();
        
//      }
// }

class A{
    int one=1;
}
class B extends A{
    int two=2;
}
class C extends B {
    int three=3;
}
public class Mainclass{
    public static void main(String[] args) {
        C obj1 = new C();
        System.out.println(obj1.two);
        System.out.println(obj1.three);
    }
}