package Day14;

public class ExceptionExample {

    public static void main(String[] args) {
        System.out.println("welcome");
        System.out.println("welcome");
        try {
            int a[] = {10, 20};
           System.out.println(a[3]);

//            String s=null;
//            System.out.println(s.length());
        }

        catch (NumberFormatException e)
        {
            System.out.println(e);
        }

        finally {
            System.out.println("welcome");
            System.out.println("welcome");
            System.out.println("welcome");
            System.out.println("welcome");
            System.out.println("welcome");
            System.out.println("welcome");
            System.out.println("welcome");
            System.out.println("welcome");
            System.out.println("welcome");
        }

    }
}
