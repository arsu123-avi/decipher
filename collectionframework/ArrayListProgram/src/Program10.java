import java.util.ArrayList;
import java.util.Iterator;

public class Program10
{
    public static void main(String[] args)
    {
        ArrayList al=new ArrayList();
        al.add(101);
        al.add("Arvind");
        al.add('a');
        ArrayList al2=new ArrayList();
        al2.add("acb");
        al2.add(101);
        al.retainAll(al2);
        System.out.println(al2);
        Iterator i=al.iterator();
        while(i.hasNext())
        {
            System.out.println(i.next());
        }
    }
}
