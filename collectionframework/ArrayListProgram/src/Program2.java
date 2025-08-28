import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
public class Program2
{
    public static void main(String[] args)
    {
        ArrayList li = new ArrayList();
        li.add("SBI");
        li.add("BOB");
        li.add("ICICI");
        ListIterator li1 = li.listIterator();
        while(li1.hasNext())
        {
            String s = (String) li1.next();
            System.out.println(s);
        }

    }
}
