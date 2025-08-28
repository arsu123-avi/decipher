class TryCatchFinally
{
public static void main(String[] args)
{
try
{
int x=20,y=0,c;
c=x/y;
System.out.println(c);
}
catch(Exception e)
{
System.out.println(e);
System.out.println("hello");
}
finally
{
System.out.println(" I am in finally block");
}
}
}