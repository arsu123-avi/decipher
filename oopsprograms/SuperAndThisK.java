class A
{
 A()
{
System.out.println(" I am in class a");
}
}
class B extends A
{
B()
{
super();
System.out.println(" I am in class b");
}
}
class SuperAndThisK
{
public static void main(String[] args)
{
B obj=new B();
}
}