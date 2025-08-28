interface I1
{
public void show();
}
interface I2
{
public void display();
}
class TextInterface implements I1 , I2
{
public void show()
{
System.out.println(1);
}
public void display()
{
System.out.println(2);
}
public static void main(String[] args)
{
TextInterface ob = new TextInterface();
ob.show();
ob.display();
}
}
