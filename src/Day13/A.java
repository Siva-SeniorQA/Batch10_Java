package Day13;

public interface A {

    String name="siva";

    default void display()
    {
        System.out.println(name);
    }
}
