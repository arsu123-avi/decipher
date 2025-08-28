import java.util.Scanner;
public class WeekDay
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("enter the value of 0 to 3");
int a=sc.nextInt();
int x=4,y=5;
switch(a)
{
case 0:
System.out.println("sunday");
break;
case 1:
System.out.println("Monday");
break;
case 2:
System.out.println("Tuesday");
break;
case 3:
if(x>y)
{
System.out.println("Wednesday");
}
else
{
System.out.println("thursday");
}
break;
default:
System.out.println(a);
}
}
}