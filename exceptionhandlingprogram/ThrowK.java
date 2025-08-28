class ThrowK
{
public static void main(String[] args)
{
ThrowK t= new ThrowK();
try
{
t.divide();
}
catch(Exception e)
{
System.out.println(e);
}
System.out.println("hello");
}
void divide()
{
int a[]={1,3,4,5,6,7,8,9};
System.out.println(a[8]=19);
}
}