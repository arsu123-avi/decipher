class Avika
{
 synchronized Object show()
{
System.out.println(1);
return null;
}
}
class Xyz extends Avika
{
String show()
{
System.out.println(2);
return null;
}
}
class SynchronizedOverridingTestType
{
public static void main(String[] args)
{
Avika ob1=new Avika();
ob1.show();
Xyz ob2=new Xyz();
ob2.show();
}}