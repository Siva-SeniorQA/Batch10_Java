package Day13;

public class inter implements interfaceExample{


    public void sum() {

        System.out.println(a+a+a);
    }

    public static void main(String[] args) {

        inter i=new inter();
        i.sum();
        i.add();
        interfaceExample.multiply();
    }
}
