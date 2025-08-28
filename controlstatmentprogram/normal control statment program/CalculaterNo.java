class CalculaterNo
{
public static void main(String  []args)
{
int a=20;
int b=10,c;
String st="*";
switch(st)
{
case "+":
{
c=a+b;
System.out.println(c);
break;
}
case "-":
{
c=a-b;
System.out.println(c);
break;
}
case "*":
{
c=a*b;
System.out.println(c);
System.out.println(a+b);
break;
}
default:
{
System.out.println("out of index");
}
}
}
}

