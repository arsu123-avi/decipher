class TestStaticMethod
{
static void display()
{
System.out.println(1);
}
public static void main(String[] args)
{
TestStaticMethod.display();
Xz.show();
}
}
class Xz
{
static void show()
{
System.out.println(2);
}
}
