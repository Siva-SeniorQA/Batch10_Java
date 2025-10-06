package Day15;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class setCollection {

    public static void main(String[] args) {

        HashSet<String> set1 = new HashSet();

        set1.add("Siva");
        //set1.add(10000);
//        set1.add(null);
//        set1.add('G');
//        set1.add(true);
//        set1.add(false);
//        set1.add(10.20);
//        set1.add("Siva");
//        set1.add(null);

        System.out.println(set1);

        int length = set1.size();
        System.out.println(length);
        System.out.println(set1.isEmpty());

        HashSet set2 = new HashSet();
        set2.addAll(set1);
        System.out.println(set2);

       // set1.remove('G');
        System.out.println(set1);
        set1.add("mani");
        System.out.println(set1);

        System.out.println(set1.contains("mani1"));
//        set1.clear();
//        System.out.println(set1);

//        for(Object o:set1)
//        {
//            System.out.println(o);
//        }

    }
}
