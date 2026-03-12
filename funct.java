// public class funct {
//   void greeting(){
//         System.out.println("vanakkam");
//         dummy();
//     }
//    /*static*/ void dummy(){
//       System.out.println("this is dummy");
//     }
//     public static void main(String[] args) {
//         funct obj1 = new funct();
//         obj1.greeting();
//         // funct obj2 = new funct();
//         // obj2.dummy();
//         // dummy();  //only executed if the function is declared static
//     }
// }



class vegetable implements Runnable{
        public void run(){
            System.out.println("vegetables are chopped");
        }
}
Thread assistant = new Thread(new vegetable());
assistant.start();