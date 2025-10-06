package Day14;
class int1
{
    void dsiplay()
    {
        System.out.println("java");
    }
}


class byte1 extends int1 {

    public static void main(String[] args) {

//        byte1 b=new byte1();
//        int1 i=new int1();
//
//        int1 i1=new byte1();//upcasting
//        i=b;

        int1 i=new byte1();


        byte1 b= (byte1) i;




    }
}
