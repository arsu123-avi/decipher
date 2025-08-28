class EqualMethod
{
public static void main(String[] args)
{
String s1="Arvind";
String s2=new String("Arvind");
String s3=new String("Arvind");

System.out.println(s1==s2);
System.out.println(s1==s3);
System.out.println(s1.equals(s3));
}
}