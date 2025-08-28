class MultipleTry
{
public static void main(String[] args)
{
try
{
try
{
int a=100,b=0,c;
c=a/b;
System.out.println(c);
}
catch(ArithmeticException e)
{
System.out.println("arithmetic type of error");
}
int x[]={1,3,4,5,6,7,8};
x[7]=10;
}
catch(IndexOutOfBoundsException e)
{
System.out.println(" index out of bound error");
}
}
}
 