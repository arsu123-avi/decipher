import java.util.TreeMap;

public class Program1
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

    }
}
