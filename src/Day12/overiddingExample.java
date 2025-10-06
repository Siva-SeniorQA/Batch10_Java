package Day12;

 class RBI
{
     int a=10;
    double rateofinterest=11.0;

   void roi()
    {

        System.out.println(rateofinterest);
    }

}

class HDFC extends RBI
{
    void roi()
    {
        rateofinterest=10.20;
        System.out.println(rateofinterest);
    }
}


public class overiddingExample  {

    public static void main(String[] args) {

        RBI r=new RBI();
        r.roi();
        HDFC h=new HDFC();
        h.roi();
    }

}
