import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public class ArrayListIt {
    public static void main(String[] args) {
        ArrayList l = new ArrayList();
        l.add("****");
        l.add("***");
        l.add("*");
        Iterator itr = l.listIterator();
        while (itr.hasNext()) {
            System.out.println(itr.next());
        }
    }
}