class NumberOfArgument
{
void show(int a , int b)
{
System.out.println(1);
}
void show(int a)
{
System.out.println(2);
}
class Avika
{
public static void main(String[] args)
{
NumberOfArgument obj= new NumberOfArgument();
obj.show(12,19);
}
}
}