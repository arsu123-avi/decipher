class SequenceOfArgument
{
void show(int a , String b)
{
System.out.println(1);
}
void show(String a , int b)
{
System.out.println(2);
}
}
class Avika
{
public static void main(String[] args)
{
SequenceOfArgument obj= new SequenceOfArgument();
obj.show("Arvind" , 10);
}
}