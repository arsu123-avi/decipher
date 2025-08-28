import java.util.TreeMap;

public class Program2
{
    public static void main(String[] args)
    {
        TreeMap tm = new TreeMap();
        tm.put(1,"apple");
        tm.put(2,"orange");
        tm.put(3,"banana");
        tm.put(4,"kiwi");
        tm.put(5,"grape");
        System.out.println(tm);
        System.out.println(tm.firstEntry());
        System.out.println(tm.lastEntry());
        System.out.println(tm.lastKey());
        System.out.println(tm.firstKey());
        System.out.println(tm.ceilingEntry(5));
        System.out.println(tm.ceilingKey(5));
        System.out.println(tm.floorEntry(1));
        System.out.println(tm.floorKey(5));
        System.out.println(tm.higherKey(5));
        System.out.println(tm.higherEntry(5));
        System.out.println(tm.keySet());
        System.out.println(tm.pollFirstEntry());
        System.out.println(tm.subMap(2,5));

    }

}
