package Day16;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class checkedException {

    public static void main(String[] args) throws FileNotFoundException {


        System.out.println("Initializing");


            //FileInputStream fs=new FileInputStream("C:\\Users\\Sushanth\\Downloads\\siva123.java");
        try {
            Class.forName("siva");
        } catch (ClassNotFoundException e) {
            System.out.println(e);
        }

        System.out.println("Open");
        //Thread.sleep(5000);
        System.out.println("In Progress");
        //Thread.sleep(5000);
        System.out.println("Testing");
        //Thread.sleep(5000);
        System.out.println("Completed");
    }
}
