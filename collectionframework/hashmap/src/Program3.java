import java.util.HashMap;
import java.util.Scanner;

public class Program3
{
    public static void main(String[] args)
    {
        HashMap<String,String> hm=new HashMap<String,String>();
        hm.put("a","b");
        hm.put("c","d");
        hm.put("e","f");
        System.out.println(hm.get("a"));
        HashMap<Integer,String> hm2=new HashMap<>();
        hm2.put(1,"a");
        hm2.put(2,"b");
        hm2.put(3,"c");
        hm2.put(4,"d");
        System.out.println(hm2.get(1));
        System.out.println(hm2.containsKey(1));
        System.out.println(hm2.containsValue('c'));
        System.out.println(hm2.size());
        hm2.replace(2,"avi");
        System.out.println(hm2);
        hm2.remove(2);
        System.out.println(hm2);
    }
}
