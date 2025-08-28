import java.util.Scanner;
class UserInput
{
public static void main(String[] args)
{
Scanner sc=new Scanner(System.in);
System.out.println("enter your name");
String name=sc.nextLine();
System.out.println("enter your age");
int age=sc.nextInt();
System.out.println("enter your gender");
char gender=sc.next().charAt(0);
System.out.println("name=" +name);
System.out.println("age=" +age);
System.out.println("gender=" +gender);
}
}