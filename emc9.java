// loan eligibility

import java.util.Scanner;
class demo{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your Salary:");
        int salary = sc.nextInt();
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        
        if(salary>=20000 || age<=25)
        {
            System.out.println("how much do you want");
            int loan = sc.nextInt();
          
           if (loan<50000){
             System.out.println("Available ");
           }
           else {
               System.out.println("Loan amount is too high");
           }
        }
        else{
            System.out.println("You are not eligible!");
        }
    }
}