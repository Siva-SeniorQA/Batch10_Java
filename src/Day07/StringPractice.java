package Day07;

public class StringPractice {

    public static void main(String[] args) {

//        String str="    #  Welcome to Java      ";
//        System.out.println(str);
//
//        System.out.println(str.trim());

//            int length=str.length();
//        System.out.println(length);
//        System.out.println(str.substring(10,15));
//        System.out.println(str.replace('e','a'));
//        System.out.println(str.replace("welcome","Java"));
//
//        char c=str.charAt(4);
//        System.out.println(c);
//
//        System.out.println(str.toLowerCase());
//        System.out.println(str.toUpperCase());
//
//       boolean result= str.contains("to00");
//        System.out.println(result);
//
//        String s="sivakumarmr0506@gmail@com";
//
//        String st[]=s.split("gmail");
//
//
//        System.out.println(st[0]);
//        System.out.println(st[1]);


        String s="12345";

        String reverse="";
        int length=s.length();

        for(int i=length-1;i>=0;i--)//i=4  ;4>=0
        {
            reverse=reverse+s.charAt(i);//emcle+w

            //emo
        }
        System.out.println(reverse);

        if(s.equals(reverse))
        {
            System.out.println("Palindrome");
        }
        else
        {
            System.out.println("Not Palindrome");
        }



    }
}
