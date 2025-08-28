class A
{
void m1()
{
System.out.println(" I am in class a");
}
}
class B extends A
{
void show()
{
super.m1();
}
}
class ThisAndSuper
{
public static void main(String[] args)
{
B obj=new B();
obj.show();
}
}