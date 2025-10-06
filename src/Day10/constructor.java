package Day10;

public class constructor {

    String empid;
    String ename;
    int sal;
    char grade;


    constructor()
    {

        empid="1234";
        ename="Siva";
        sal=100000;
        grade='A';

        System.out.println( empid + ename + sal+grade);
    }

    constructor(String id,String name,int salary,char grade1)
    {
        empid=id;
        ename=name;
        sal=salary;
        grade=grade1;
        System.out.println( empid + ename + sal+grade);
    }
    constructor(String id,String name,int salary,char grade1,int a)
    {
        empid=id;
        ename=name;
        sal=salary;
        grade=grade1;
        System.out.println( empid + ename + sal+grade);
    }

    public static void main(String[] args) {
        constructor c=new constructor("100","Mani",50000,'c');
        constructor c1=new constructor();

    }
}
