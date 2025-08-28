import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
public class Program4
{
    public static void main(String[] args)
    {
     ArrayList al = new ArrayList();
     al.add("SBI");
        al.add("BOB");
        al.add("ICICI");
        System.out.println(al);
        al.set(0, "PNB");
        al.set(1, "Axis bank");
        System.out.println(al.get(1));
    }
}
