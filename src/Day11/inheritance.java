package Day11;

class employee1
{
    String empid="AC101";
    String ename="Siva";
    int esalary=150000;

    void display()
    {
        System.out.println(empid+ename+esalary);
    }

}


public class inheritance {

    public static void main(String[] args) {
        employee1 e=new employee1();
        e.display();

        employee2 e2=new employee2();
        e2.display();
        e2.print();;
    }

}
