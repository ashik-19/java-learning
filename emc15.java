//table printing
import java.util.Scanner;
class demo{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int j= sc.nextInt();

        for(int i=1;i<=10;i++){
         System.out.println(j+"*"+i+"="+(j*i));
        }
    }
}