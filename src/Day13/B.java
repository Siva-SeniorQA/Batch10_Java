package Day13;

public interface B extends A{

    String empid="S10002";
    default void print()
    {
        System.out.println(empid);
        display();
    }
    default void print(int a)
    {
        System.out.println(empid);
        display();
    }
    default void display()
    {
        System.out.println(name);
    }
}
