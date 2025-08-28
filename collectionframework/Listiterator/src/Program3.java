import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class Program3
{
    public static void main(String[] args)
    {
        List li = new ArrayList();
        li.add("*******");
        li.add(" ***** ");
        li.add("  ***  ");
        li.add("   *   ");
        ListIterator li1 = li.listIterator();
        while (li1.hasNext())
        {
            System.out.println(li1.next());
        }
    }
}

