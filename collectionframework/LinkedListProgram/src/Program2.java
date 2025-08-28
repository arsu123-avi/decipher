import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Iterator;
public class Program2
{
    public static void main(String[] args)
    {
        LinkedList<String> ll = new LinkedList<>();
        ll.add("amazon");
        ll.add("filpkart");
        ll.add("meesho");
        ll.add("ecomerce");
        System.out.println(ll);
        ll.clear();
        System.out.println(ll);
        ListIterator i1 = ll.listIterator();
        while (i1.hasNext()) {
            System.out.println(i1.next().toString());

        }
    }
}
