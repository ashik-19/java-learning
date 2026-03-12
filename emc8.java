//total and average of 5 subjects
import java.util.Scanner;

class demo{
    public static void main(String args[]){
        int total = 0;
        double average = 0;
        Scanner sc = new Scanner(System.in);
        int m1 = sc.nextInt();
        int m2 = sc.nextInt();
        int m3 = sc.nextInt();
        int m4 = sc.nextInt();
        int m5 = sc.nextInt();
        total = m1 + m2 + m3 + m4 + m5;
        average = total/5.0;
       // System.out.println("Your total marks is : " + total);
       // System.out.println("Your average is : " + average);
        if (average>=40){
            System.out.println("You are pass!");
            
        }
        else{
            System.out.println("You are fail!");
        }
    }
}