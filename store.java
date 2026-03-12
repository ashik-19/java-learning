public class store {
     void getsoap(int money){
        System.out.println("the cost is "+money);
        System.out.println("this is soap");
       }    
       void getchocolate(int money){
        System.out.println("this is chocolate");
        System.out.println("the cost is : "+money);
       }
     public static void main(String[] args) {
        store obj1 = new store();
        obj1.getsoap(20);
        store obj2 = new store();
        obj2.getchocolate(10);
     }
     
}
