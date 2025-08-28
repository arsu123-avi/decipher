class Avika
{
void show(int a)
{
System.out.println(1);
}
void show(float a)
{
System.out.println(2);
}
}
class TypeOfArgument
{
public static void main(String[] args)
{
Avika obj= new Avika();
obj.show(9.3f);
}
}