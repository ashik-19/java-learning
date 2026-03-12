public class store2 {
    void sum(int num1,int num2){
           System.out.println(num1+num2);
    }
    void subt(int n1,int n2){
        System.out.println(n1-n2);
    }
    public static void main(String[] args) {
        store2 obj1 = new store2();
        obj1.sum(10,5);
        store2 obj2 = new store2();
        obj2.subt(12, 7);

    }
}
