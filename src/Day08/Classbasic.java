package Day08;

public class Classbasic {

    String empid="SI1001";
    String ename="Siva";
    int salary=100000;
    String dep="IT";

    void empdisplay()
    {
        System.out.println(empid);
        System.out.println(ename);
        System.out.println(salary);
        System.out.println(dep);
    }

    public static void main(String[] args) {
        Classbasic c=new Classbasic();
        c.empdisplay();

    }
}
