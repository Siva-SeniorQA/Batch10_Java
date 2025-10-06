package Day09;
class emp
{
//   String a="siva";
//   String b="mani";
    void assign()
    {
       String a="siva1";
        String b="mani1";
        System.out.println(a);
        System.out.println(b);
    }


}
class emp1
{
    String a="Ragav";
    String b="Prabu";
    void assign()
    {
        a="siva2";
        b="mani2";
        System.out.println(a);
        System.out.println(b);
    }

}


public class Employee {
    public static void main(String[] args) {
        emp1 e1=new emp1();
        e1.assign();
        emp e=new emp();
        e.assign();






//        emp e1=new emp();
//        System.out.println(e1.b);
    }

}
