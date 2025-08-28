import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
public class Program2
{
    public static  void main(String args[])
    {
        HashMap<Integer,String> hm=new HashMap<Integer,String>();
        hm.put(1,"novotal");
        hm.put(2,"alibaba");
        hm.put(3,"hcl tech");
        hm.put(4,"amazon");
        hm.put(5,"flipkart");
        System.out.println(hm);
        System.out.println(hm.get(2));
        System.out.println(hm.get(3));
        Set set=hm.entrySet();
        Iterator itr=set.iterator();
        while(itr.hasNext())
        {
            Map.Entry entry=(Map.Entry)itr.next();
            System.out.println(entry.getKey()+" :: "+entry.getValue());
        }

    }
}
