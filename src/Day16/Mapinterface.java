package Day16;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Mapinterface {

    public static void main(String[] args) {

       LinkedHashMap<String,Integer> hm=new LinkedHashMap<>();
       hm.put("empid0",1000);
        hm.put("empid1",1001);
        hm.put("empid2",1002);
        hm.put("empid3",1003);
        hm.put("empid4",1004);
        hm.put("empid5",1005);
        hm.put("empid6",1001);
       System.out.println(hm);

        System.out.println(hm.keySet());
        System.out.println(hm.values());

        hm.remove("empid1");

        System.out.println(hm);
        System.out.println(hm.size());

        System.out.println(hm.entrySet());

        for(int s: hm.values())
        {
            System.out.println(s);
        }
        hm.clear();
        System.out.println(hm);
    }
}
