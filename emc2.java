import java.util.Scanner;

class ash{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        String name = sc.nextLine();
        int age = sc.nextInt();
        System.out.print("My name is :" + name);
        System.out.println("My age is:" + age);
    }
}