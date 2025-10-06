package Day17;

public class ArrayExample {

    public static void main(String[] args) {

//       int a[][]=new int[3][4];
//
//       a[0][0]=100;
//       a[0][1]=200;
//       a[0][2]=300;
//       a[0][3]=400;
//
//        System.out.println(a[1][0]);

       int b[][]={ {100,200,300},{300,400,0},{500,600,0} };

//        System.out.println(b.length);
//        System.out.println(b[0].length);
//
//        System.out.println(b[2][2]);

        for(int row=0;row<b.length;row++)
        {
            for(int c=0;c<b[0].length;c++)
            {
                System.out.print(b[row][c]+" " );
            }

            System.out.println(" ");
        }

    }
}
