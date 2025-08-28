import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Iterator;

public class Program3
{
    public static void main(String[] args)
    {
        LinkedList ll = new LinkedList();
        ll.add("amazon");
        ll.add("filpkart");
        ll.add("meesho");
        ll.add("ecomerce");
        System.out.println(ll);
        ll.addFirst("mintra");
        System.out.println(ll);
        ll.addLast("phonepay");
        System.out.println(ll);
        ll.removeFirst();
        System.out.println(ll);

        System.out.println(ll.removeFirstOccurrence("amazone"));
        System.out.println(ll.removeLastOccurrence("grapes"));
        System.out.println(ll.contains("apple"));
        System.out.println(ll.indexOf("amazon"));
        System.out.println(ll.size());
        System.out.println(ll.isEmpty());

        LinkedList ll2 = new LinkedList();
        Object clone = ll.clone();
        //ll2.clone();
        System.out.println("clone first object:" +clone);
        ll.removeLast();
        System.out.println(ll);

        //ll.clear();
        //System.out.println(ll);
        Iterator i1 = ll.descendingIterator();
        while (i1.hasNext())
        {
            System.out.println(i1.next());
        }
    }
}
