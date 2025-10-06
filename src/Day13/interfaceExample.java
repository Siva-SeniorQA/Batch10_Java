package Day13;

public interface interfaceExample {


    int a=100;
    int b=200;

    void sum();

    default void add()
    {
        System.out.println(a+b);
    }
    static void multiply()
    {
        System.out.println(a*b);
    }
}
