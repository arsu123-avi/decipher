import java.util.*;
import java.util.List;
import java.util.ListIterator;
public class Program3
{
    public static void main(String[] args)
    {
      ArrayList<String> al=new ArrayList<>();
      al.add("apple");
      al.add("orange");
      al.add("banana");
      al.add("kiwi");
      ArrayList<String> al1=new ArrayList<>();
      al1.add(0 ,("rupay"));
      al1.add(1 , ("rupay"));
      al1.add(2, ("rupay"));
      al1.add(3,("rupay"));
        al1.addAll(al);
      for( String fruits:al)
          System.out.println("fruits: "+fruits);
        Iterator i=al1.iterator();
        while(i.hasNext())
        {
            System.out.println(i.next());
        }
    }

}
