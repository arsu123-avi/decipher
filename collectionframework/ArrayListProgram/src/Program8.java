import java.util.ArrayList;
public class Program8
    {
        public static void main(String[] args)
        {
            ArrayList al=new ArrayList();
            al.add(101);
            al.add("Arvind");
            al.add('a');
            System.out.println(al);
            al.remove(2);
            System.out.println(al);
            ArrayList al2=new ArrayList();
            al2.add(102);
            al2.add("sonu");
            al2.add('a');
            System.out.println(al2);
            al2.removeAll(al);
            System.out.println(al2);

        }
    }
