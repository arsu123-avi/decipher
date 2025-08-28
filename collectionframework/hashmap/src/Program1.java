import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class Program1
{
  public static  void main(String args[])
  {
    HashMap<Integer,String> hm=new HashMap<Integer,String>();
    hm.put(1,"a");
    hm.put(2,"b");
    hm.put(3,"c");
    hm.put(4,"d");
    hm.put(5,"e");
    System.out.println(hm);
    System.out.println(hm.get(2));
    System.out.println(hm.get(3));
    for(Map.Entry me:hm.entrySet())
      {
          System.out.println(me.getKey() +" = "+ me.getValue());
      }
    Set set=hm.entrySet();
    System.out.println(set);
  }
}
