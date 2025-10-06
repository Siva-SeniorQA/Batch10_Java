package Day05;

public class Arrays {

    public static void main(String[] args) {
        float f[]=new float[5];
        f[0]=20.90f;
        f[1]=10.20f;
        f[2]=20.40f;
        f[3]=30.30f;

        //System.out.println(f[5]);

       int length= f.length;
        System.out.println(length);

       for(int i=0;i<length;i++)
       {
           System.out.println(f[i]);//f[1]//20.90 10.20
       }


//
//        for(int i=0;i<f.length;i++)//i=0;0<5
//        {
//            System.out.println(f[i]);//0.0 10.20
//        }
    }
}
