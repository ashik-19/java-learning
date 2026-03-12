public class mobile21 {
    void iphone(){
        System.out.println("this is Iphone");
    }
    void realme(){
        System.out.println("This is realme");
    }
    void oneplus(){
        System.out.println("This is oneplus");
    }

    public static void main(String[] args) {
        mobile21 iphone = new mobile21();
        iphone.iphone();/* here the first iphone is object name dont confuse and second is function name which is called */
        mobile21 realme = new mobile21();
        realme.realme();
    }
}
