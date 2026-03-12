/*retrun keyword in java*/
// public class retrun {
//    // void getsoap(int money){   void doesnt return any data type so use int 
//     int getsoap(int money){
//        int soap_price = 18;
//        int rem = money-soap_price;
//        return rem;
//     }
    
//     public static void main(String[] args) {
//         retrun obj1 = new retrun();
//         int remainder = obj1.getsoap(20);
//         System.out.println(remainder);
//     }
// }

// public class retrun {
    
//     int sum(int a,int b){
//         int c = a+b;
//         return c;
//     }
    
//     public static void main(String[] args) {
//            retrun obj1 = new retrun();
//            int sum = obj1.sum(10, 15);   
//            System.out.println(sum); 
//         }
// }


public class retrun {
    
    String getname(){
        
        return "Ashik";

    }
    
    public static void main(String[] args) 
    {
        retrun obj1= new retrun();
        String myname =obj1.getname();
        System.out.println(myname);
    }
}