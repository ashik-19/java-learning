import java.util.Scanner;

public class school{
     public static void main(String[] args) {
        int num[] = {12,24,48,60};
        String names[] = {"ash","ben","divin","pavi"};
        // for(int i=0;i<4;i++){
        //     System.out.println(num[i]);
        // }
        // for each is used only when working with arrays and it runs 4 times if there are 4 elem in the arr
        for(int var:num)
        {
            System.out.println(var);
        }
        for(String var:names){
            System.out.println(var);
        }
     }
}