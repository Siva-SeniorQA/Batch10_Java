package Day04;

public class ConditionalStatement {
    public static void main(String[] args) {

//        //if(200<100)
//        {
//            System.out.println("Welcome");
//            System.out.println("Welcome");
//            System.out.println("Welcome");
//            System.out.println("Welcome");
//            System.out.println("Welcome");
//            System.out.println("Welcome");
//        }
//        else
//        {
//            System.out.println("Welcome1");
//            System.out.println("Welcome1");
//            System.out.println("Welcome1");
//            System.out.println("Welcome1");
//            System.out.println("Welcome1");
//            System.out.println("Welcome1");
//        }


//        int a=100;
//        int b=1200;
//        int c=300;
//
//        if(a>b && a>c)//100>200
//        {
//            System.out.println("A is Greater");
//        }
//        else if(b>a && b>c)
//        {
//            System.out.println("B is Greater");
//        }
//        else
//        {
//            System.out.println("C is Greater");
//        }

//        int weekday=4;
//
//        if(weekday==1)//3==1
//        {
//            System.out.println("Sunday");
//        }
//        else if(weekday==2)
//        {
//            System.out.println("Monday");
//        } else if (weekday==3) {
//            System.out.println("Tuesday");
//
//        }
//        else
//        {
//            System.out.println("Invalid date");
//        }


        int weekday=9;

        switch (weekday)
        {
            case 1: System.out.println("sunday");break;
            case 2: System.out.println("monday");break;
            case 3: System.out.println("tuesday");break;
            case 4: System.out.println("wednesday");break;
            case 5: System.out.println("thursday");break;
            case 6: System.out.println("friday");break;
            case 7: System.out.println("Saturday");break;
            default:
                System.out.println("Invalid date");


        }

    }
}
