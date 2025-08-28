import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

public class ListIter
{
public static void main(String[] args)
{
List l=new Arraylist();
l.add(101);
l.add("Arvind");
l.add("dechiper");

System.out.println(l);
ListIterator li=l.listIterator();
while(li.hasNext())
{
System.out.println(li.next(l));
}
}
}