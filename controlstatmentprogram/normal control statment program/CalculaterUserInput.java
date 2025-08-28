import java.util.Scanner;
class CalculaterUserInput
{
public static void main(String  []args)
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the value of a and b");
int a=sc.nextInt();
int b=sc.nextInt();
int c;
System.out.println("enter the operater value");
char st=sc.next().charAt(0);
switch(st)
{
case '+':
{
c=a+b;
System.out.println(c);
break;
}
case '-':
{
c=a-b;
System.out.println(c);
break;
}
case '*':
{
c=a*b;
System.out.println(c);
break;
}
default:
{
System.out.println("out of index");
}
}
}
}

