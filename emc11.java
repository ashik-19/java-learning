import java.util.Scanner;
class demo{
    public static void main(String[] args) {
     
        int[] score = new int[5];
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the score of m1 : ");
        score[0] = sc.nextInt();
        System.out.print("Enter the score of m1 : ");
        score[1] = sc.nextInt();
        System.out.print("Enter the score of m1 : ");
        score[2] = sc.nextInt();
        System.out.print("Enter the score of m1 : ");
        score[3] = sc.nextInt();
        System.out.print("Enter the score of m1 : ");
        score[4] = sc.nextInt();

        System.out.println(score[0]+score[1]+score[2]+score[3]+score[4]);
    }
}