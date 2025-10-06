package Day03;

public class variableExample {

    int number1=100;
    int y=200;

    void add()
    {
        int a=10;
        int b=20;

        System.out.println(a);

        System.out.println(a);

        a=200;
        System.out.println(a);
    }

    void sub()
    {
int z=10+y;
        System.out.println(z);
    }

    public static void main(String[] args) {
        variableExample v=new variableExample();
        v.add();
        v.sub();
    }
}
