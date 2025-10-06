package Day10;

public class Statickeyword {

    int a1=10;
    int b1=20;

    static int a=100;
    static int b=200;

    void add()
    {
        int c=a1+b;
        System.out.println(c);//210

    }

   static void sum()
    {
        int d=a+b;
        System.out.println(d);
    }



    public static void main(String[] args) {



        a=1000;
        Statickeyword s=new Statickeyword();
        s.add();
        Statickeyword.sum();




    }
}
