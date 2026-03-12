//feb20
// import java.util.Scanner;
// public class find {
    
//     void evenorodd(int num){
//         if (num%2==0){
//             System.out.println("It is even");
//         }else{
//             System.out.println("It is odd");
//         }

//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int number = sc.nextInt();
//         find obj1 = new find();
//         obj1.evenorodd(number);
        
//     }
// }


//create a function find which returns pass or fail
import java.util.Scanner;
public class find {
    
    String passorfail(int mark){
        if (mark>=40){
            return "You are pass";
        }else{
            return "Sorry dude youve failed";
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mark = sc.nextInt();
        find obj1 = new find();
        String result= obj1.passorfail(mark);
        System.out.println(result);
        
    }
}
