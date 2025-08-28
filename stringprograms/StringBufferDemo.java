
public class StringBufferDemo
{
public static void main(String[] args)
{
StringBuffer sb=new StringBuffer("");

System.out.println(sb.capacity());

sb.append("arvind");

System.out.println(sb.capacity());

sb.append("nagar javaa");

System.out.println(sb.capacity());
}
}