package Day07;

import Day14.Accessmodifer;

public class Stringexamples {

    static public void main(String[] a) {
        Accessmodifer a3=new Accessmodifer();
        a3.sum();

    String str1="welcome";

    String str2="welcome";

    String str3="Welcome";

   boolean result= str1.equals(str2);
        System.out.println(result);

        System.out.println(str1.equals(str3));

        System.out.println(str1==str3);

        String s1=new String("siva");
        String s2=new String("siva");
        String s3=new String("Siva");

        System.out.println(s1.equals(s3));

        System.out.println(s1==s2);




    }
}
