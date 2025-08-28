class NoOfArgument
{
void show()
{
System.out.println(1);
}
}
class Zi extends NoOfArgument
{
void show()
{
System.out.println(2);
}
}
class Avika
{
public static void main(String[] args)
{
NoOfArgument obj= new NoOfArgument();
obj.show();
Zi obj2=new Zi();
obj2.show();
}
}