//classes and objects
public class laptop {
    String name = "";
    String processor = "";
    int ram = 0;
    int price = 0;

    public static void main(String[] args) {
        laptop lap1 = new laptop();

        lap1.name = "HP";
        lap1.processor = "Ryzen 5";
        lap1.ram = 8;
        lap1.price=54000;

        laptop asus =  new laptop();
        asus.name = "ROG";
        asus.processor = "Intel i5";
        asus.ram = 16;
        asus.price=63000;


        System.out.println("price of asus is : "+asus.price);
    }

}
