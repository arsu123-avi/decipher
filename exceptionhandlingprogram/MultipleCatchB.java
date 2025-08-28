class MultipleCatchB
{
public static void main(String[] args)
{
try
{
int a[]=new int[6];
a[7]=19/0;
int b[]={1,3,5,4,6,7};
b[6]=10;
}
catch(ArithmeticException e)
{
System.out.println(" arithmetic exception occures");
}
catch(IndexOutOfBoundsException e)
{
System.out.println(" index out of bounds exception ");
}
catch(Exception e)
{
System.out.println(e);
}
System.out.println("other type exception");
}
}