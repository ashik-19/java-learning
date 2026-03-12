public class Teacher {
    String myname=null;
    
    Teacher(){
        System.out.println("hello");
    }
    void setName(String myname)
    {
        this.myname = myname;
    }
    public static void main(String[] args) {
        Teacher t1 = new Teacher();
        t1.setName("dino");
        System.out.println(t1.myname);
    }
}
