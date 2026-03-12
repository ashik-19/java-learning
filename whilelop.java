import java.util.Random;
import java.util.Scanner;
import java.util.Random;
class ewhile{
    public static void main(String[] args) {
        // for(int i =1;i<=1;i++){
        //     System.out.println(i);
        // }
        // int j=1;
        // while(j<=10){
        //     System.out.println(j);
        //     j++;
        // }
        //use of while loop to let it run until it generates 5 
        Random rand = new Random();
        int newnum = 0;
        while (newnum!=5) {
           newnum=rand.nextInt(11);           
        
        System.out.println(newnum);
    }
    }

}