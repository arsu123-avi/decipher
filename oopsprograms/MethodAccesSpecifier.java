class Avika
{
protected void show()
{
System.out.println(1);
}
}
class Zi extends Avika
{
public void show()
{
System.out.println(2);
}
}
class MethodAccesSpecifier
{
public static void main(String[] args)
{
Avika obj= new Avika();
obj.show();
Zi obj2=new Zi();
obj2.show();
}
}