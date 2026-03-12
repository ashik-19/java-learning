//traffic signal using if else if else

import java.util.Scanner;
class ashik{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        String color = sc.nextLine();
        if(color.equals("red"))
        {
            System.out.print("Stop");
        }
        else if(color.equals("yellow")){
            System.out.println("Get ready");
        }
        else{
        System.out.print("You can Go");

        }
    }
}