import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

public class Program2
    {
        public static void main(String[] args)
        {
            ArrayList list = new ArrayList();
            list.add(1);
            list.add(2);
            list.add(3);
            list.add(4);
            HashSet hs = new HashSet();
            hs.add("laptop");
            hs.add("dell");
            hs.add("apple");
            hs.add("samsung");
            hs.add("microsoft");
            hs.add(100000);
            hs.add(200000);
            hs.addAll(list);
            System.out.println(hs);
            System.out.println(hs.contains("laptop"));
            System.out.println(hs.equals(list));
            System.out.println(hs.containsAll(list));
            hs.remove("laptop");
            System.out.println(hs);
            hs.clear();
            System.out.println(hs);
            Iterator i = hs.iterator();
            while (i.hasNext())
            {
                System.out.println(i.next());
            }


        }
    }


