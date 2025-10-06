package Day17;

import com.sun.source.tree.Tree;

import java.util.*;

public class ArrayExampleProgram {

    public static void main(String[] args) {

        int a[]={10,60,20,30,100,140,120,250,20};

       for(int i=0;i<a.length;i++)
       {
           System.out.print(a[i]+" ");
       }

        Arrays.sort(a);
        for(int i=0;i<a.length;i++)
        {
            System.out.print(a[i]+" ");
        }






    }
}
