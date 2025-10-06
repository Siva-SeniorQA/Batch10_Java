package Day13;

public class multiple implements A,B,C {

    void display3()
    {
        System.out.println(name);
        System.out.println(empid);
        System.out.println(dept);
    }

    public static void main(String[] args) {

        multiple m=new multiple();
        m.print();
        m.display();
        m.display1();
        m.display3();



    }
}
