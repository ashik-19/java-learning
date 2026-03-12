//class program to multiply count with price and display a total amount
public class garden {
   
     int apple_price = 20;
     int apple_count=5;
      void total_money(){
        System.out.println(apple_price*apple_count);
    }
    public static void main(String[] args) {
        garden sum = new garden();
        sum.total_money();
    }
}
