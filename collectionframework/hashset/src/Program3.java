import java.util.HashSet;


public class Program3
{
    public static void main(String[] args)
    {
        HashSet<Integer> al = new HashSet<Integer>();
        al.add(2);
        al.add(3);
        al.add(4);
        al.add(5);
        al.add(6);
        al.add(7);
        al.add(8);
        al.add(9);
        al.add(10);
        HashSet<Integer> hs2 = new HashSet<Integer>();
        for(Integer i : al)
        {
            if(i%2 == 0)
                {
                hs2.add(i);
                    System.out.println(hs2);
                }
        }
        System.out.println(hs2);
    }
}
