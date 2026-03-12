// divisible by 3 and 5

import java.util.Scanner;
class ashik{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if(num % 3 == 0 && num % 5 == 0)
        // if(num % 3 == 0 || num % 5 == 0)

        {
            System.out.print("the num is divisible by 3 and 5");
        }
        else {
            System.out.println("Not divisible");
        }
    }
}