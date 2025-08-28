import java.util.ArrayList;
import java.util.ListIterator;
import java.util.*;

public class Program6
{
    public static void main(String[] args)
    {
        ArrayList<String> al = new ArrayList<>();
        al.add("ravi");
        al.add("arvind");
        al.add("tonu");
        al.add("sonu");
        System.out.println("traverse name using list iterator");
        ListIterator<String> li = al.listIterator(al.size());
        while(li.hasPrevious())
        {
            //String s = li.previous();
            System.out.println(li.previous());
            }
        System.out.println("traverse name using for each loop");

        ArrayList<String> al2 = new ArrayList<>();
        al2.add("ravi");
        al2.add("arvind");
        al2.add("tonu");
        al2.add("sonu");

        for(Object name:al2)
            {
            System.out.println(name);
            }
        System.out.println("traverse name using for  loop");
        for(int i=al2.size()-1; i>=0; i--)
            {
            System.out.println(al2.get(i));
            }
    }
}
