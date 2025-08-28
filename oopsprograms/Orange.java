abstract class Fruits
{
abstract void eat();
}
class Apple extends Fruits
{
void eat()
{
System.out.println(" apple is sweet");
}
}
class Orange extends Fruits
{
void eat()
{
System.out.println(" orange is sour");
}
public static void main(String[] args)
{
Apple ob1=new Apple();
ob1.eat();
Orange ob2=new Orange();
ob2.eat();
}
}
