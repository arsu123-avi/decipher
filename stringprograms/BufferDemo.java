public class BufferDemo
{
public static void main(String[] args)
{
StringBuffer sb1=new StringBuffer("arvind nagar");
StringBuffer sb2=new StringBuffer("arvind nagar");

System.out.println(sb1.append("from jaipur"));

System.out.println(sb1.equals(sb2));

System.out.println(sb1==sb2);

System.out.println(sb1.length());

System.out.println(sb1.charAt(3));

System.out.println(sb1.delete(3 , 5));

System.out.println(sb1.deleteCharAt(6));

System.out.println(sb1.indexOf("d"));

System.out.println(sb1.insert(13 , "r"));

System.out.println(sb1.replace(3,6 , "avi"));

System.out.println(sb1.reverse());
}

}