import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
public class Program5
{
    public static void main(String[] args)
    {
        ArrayList li = new ArrayList();
        li.add("100");
        li.add("101");
        li.add("102");
        li.add("103");
        li.add("arvind");
        System.out.println(li);
        ArrayList li2 = new ArrayList();
        li2.add("12");
        li2.add("13");
        li2.add("14");
        li2.add("100");
        li2.add("101");
        li2.add("arvind");
        li.removeAll(li2);
        System.out.println(li);
        li.clear();
        System.out.println(li);
        ListIterator li3 = li2.listIterator();
        while(li3.hasNext())
        {
            System.out.println(li3.next());
        }

    }
}
