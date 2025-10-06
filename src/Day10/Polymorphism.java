package Day10;

public class Polymorphism {
    int a,b,c;

    void add()
    {
        a=100;
        b=200;
        c=300;
        System.out.println(a+b+c);
    }
    void add(int a,int b,int c)
    {
       this.a=a;
        this.b=b;
        this.c=c;
        System.out.println(this.a+this.b+this.c);
    }



    void add(int a)
    {
        this.a=a;
        b=2000;
        c=1000;
        System.out.println(this.a+b+c);
    }

    public static void main(String[] args) {
        Polymorphism p=new Polymorphism();
        p.add();
        //p.add(1000,2000);
        p.add(4000);
        p.add(10,20,30);
    }


}
