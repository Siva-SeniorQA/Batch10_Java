package Day15;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class collections {

    public static void main(String[] args) {

        LinkedList<Integer> list=new LinkedList<>();
        list.add(1001);
        list.add(1002);
        list.add(1003);
        list.add(1004);
        list.add(1005);
        list.add(1006);
        list.add(null);
        list.add(null);
        list.add(1007);

        for(Object va:list)
        {
            System.out.println(va);
        }




    }
}
