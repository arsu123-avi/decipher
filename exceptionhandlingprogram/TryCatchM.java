class TryCatchM
{
public static void main(String[] args)
{
System.out.println(0);
try
{
System.out.println(1);
int a=18,b=0,c;
System.out.println(2);
c=a/b;
System.out.println(3);
System.out.println(c);
System.out.println(4);
}
catch(Exception e)
{
System.out.println(5);
e.printStackTrace();
//System.out.println(e);
System.out.println(6);
}
}
}