//method overloading   we can use as many functions or methods  possible for a program but the parameters have to be different otherwise it returns error 
// import java.util.Scanner;
// public class method {

//     void sum(int a,int b){
//        System.out.println(a+b);
//     }
 
//     public static void main(String[] args) {
//         method obj1 = new method();
//         obj1.sum(10,5);
//     }
// }


// import java.io.*;

class addition{
       public int add(int a,int b){
        int sum=a+b;
        return sum;
       }
     public int add(int a,int b,int c){
        int sum=a+b+c;
        return sum;
     }
}

class method{
    public static void main(String[] args) {
        addition s1=new addition();
        int sum1=s1.add(5, 6);
        System.out.println(sum1);

        int sum2=s1.add(5, 6, 7);
        System.out.println(sum2);
    }
}


