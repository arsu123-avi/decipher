import java.util.ArrayList;
import java.util.*;

public class Program5
{
    public static void main(String[] args)
    {
        ArrayList<String> al=new ArrayList<>();
        al.add("piyush");
        al.add("priyanshu");
        al.add("rohit");
        al.add("abhishek");
        al.add("arvind");
        Collections.sort(al);
        System.out.println(al);
        for (int i=0;i<al.size();i++)
        {
            System.out.println(al.get(i));
        }
        System.out.println("Sorting number");
            ArrayList<Integer> al1=new ArrayList<>();
        al1.add(16);
            al1.add(12);
            al1.add(10);
            al1.add(8);
            al1.add(4);
            Collections.sort(al1);
            for(Integer i : al1)
                {
                System.out.println(i);
                }

    }
}
