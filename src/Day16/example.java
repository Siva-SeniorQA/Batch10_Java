package Day16;

public class example {
    public static void main(String[] args)

    {
        // Try block to check for exceptions
        try {
            Class temp = Class.forName(
                    "siva.java"); // calling the gfg class
        }
        catch (Exception e)
        {
            System.out.println(e);
        }

        // Catch block to handle the exceptions


            // block executes when mention exception occur
            System.out.println(
                    "Class does not exist check the name of the class");

    }
}
