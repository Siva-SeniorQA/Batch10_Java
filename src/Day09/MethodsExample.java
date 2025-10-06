package Day09;

public class MethodsExample {

    int a=100;
    int b=300;

    //Without returnType and without arguments

   void add()
   {
       int c=a+b;

       System.out.println("C is :"+ c);
   }

   ////Without returnType and with arguments

   void sum(int a,int b)
   {
    a=1000;
    b=2000;
     int  c=a+b;
       System.out.println(c);
       System.out.println(this.a + a);
   }

   //With returnType and without arguments

   int add1()
    {
        int d=a+b;
        return d;

    }

    public static void main(String[] args) {
        MethodsExample m=new MethodsExample();
        m.add();
        m.sum(10,20);
        System.out.println(m.add1());
    }
}
