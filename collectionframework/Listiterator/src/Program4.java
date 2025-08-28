import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Program4
{
 public static void main(String[] args)
 {
     ArrayList al=new ArrayList();
     al.add(1);
     al.add(  2);
     al.add(    3);
     al.add(      "arvind");
     al.add(       "nagar");
     ArrayList al1=new ArrayList();
     al1.add(     3);
     al1.add(  "avi");
     al1.add("nagar");
     al1.add("null");
     al1.add("null");
     al.addAll(al1);
     System.out.println(al);
     ListIterator li=al.listIterator();
     while(li.hasNext())
     {
         System.out.println(li.next());
     }
 }
}
