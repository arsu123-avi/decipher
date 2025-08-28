import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Iterator;
public class Program1
{
    public static void main(String[] args)
        {
        LinkedList ll=new LinkedList();
        ll.add("amazon");
        ll.add("filpkat");
        ll.add("mesho");
        ll.add("ecomerce");

        LinkedList ll2=new LinkedList();
        ll2.add("ELECTRONIC ITOMS");
        ll2.add("FURNITURE");
        ll2.add("CLOTHS");
        ll2.add("PHONEPAY");
        ll.addAll(ll2);
        System.out.println(ll);
        Iterator i1=ll.iterator();
        while(i1.hasNext())
        {
            System.out.println(i1.next());
        }


        }
}
