import java.util.ArrayList;
public class Program9
{
        public static void main(String[] args)
        {
            ArrayList al=new ArrayList();
            al.add(101);
            al.add("Arvind");
            al.add('a');

            System.out.println(al.contains('a'));
            ArrayList al2=new ArrayList();
            al2.add(102);
            al2.add("sonu");
            al2.add('a');
            System.out.println(al2);
            al2.clear();
            System.out.println(al2);

        }
    }
