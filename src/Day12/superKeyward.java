package Day12;

class emp1
{
    int empid=101;
    String name="siva";
}

class emp2 extends emp1
{
    void print()
    {
        int empid=200;
        String name="Sivakumar";
        empid=super.empid;
        name=super.name;

        System.out.println(empid);
        System.out.println(name);
    }
}


public class superKeyward {

    public static void main(String[] args) {

        emp2 e=new emp2();
        e.print();
    }



}
