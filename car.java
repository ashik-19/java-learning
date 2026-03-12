// class lambo{
//     String name = "urus";
// }
// public class car{
//     String name="Porsche";
//     public static void main(String[] args) {
        
//         lambo l1 = new lambo();
//         System.out.println(l1.name);
//         car c1 = new car();
//         System.out.println(c1.name);
//     }
    
// }

class Bike{
    int money = 300000;
}
class jeep extends Bike{
    
}
public class car{
    public static void main(String[] args) {
        jeep j1 = new jeep();
        System.out.println(j1.money);
    }
}