import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
public class ArrayIteratorLi
{
    public static void main(String[] args)
    {
        List l=new ArrayList();
        l.add("    +");
        l.add("   +++");
        l.add("  +++++");
        l.add(" +++++++");
        ListIterator li=l.listIterator();
        while(li.hasNext())
        {
            System.out.println(li.next());
        }

    }
}
