package Day13;

public interface C {

    String dept="Testing";

    default void display1()
    {
        System.out.println(dept);
    }
}
