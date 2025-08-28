interface I1
{
public void show();
}
class  TestInterface implements I1
{
public void show()
{
System.out.println(1);
}
public static void main(String[] args)
{
TestInterface ob = new TestInterface();
ob.show();
}
}
