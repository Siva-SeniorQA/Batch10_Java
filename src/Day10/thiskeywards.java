package Day10;

public class thiskeywards {

    int a=100;
    int b=200;
    int c=300;
    int d=400;

    void display()
    {
        int a=10;
        int b=20;
        int c=30;
        this.a=a;
        b=this.b;
        c=c;

        int e=10;

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);

    }

    void print()
    {
        a=300;
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        //System.out.println(e);
    }

    public static void main(String[] args) {

    }
}
