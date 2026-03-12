import java.util.Scanner;
class emc14 {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int [] marks = new int[5];
    
    for(int i=0;i<=4;i++)
    {
        marks[i] = sc.nextInt();
    }
    for(int i=0;i<=4;i++){
      System.out.println("The marks are " + marks[i]);
    }
    // marks[0] = sc.nextInt();
    // marks[1] = sc.nextInt();
    // marks[2] = sc.nextInt();
    // marks[3] = sc.nextInt();
    // marks[4] = sc.nextInt();



}
    
}