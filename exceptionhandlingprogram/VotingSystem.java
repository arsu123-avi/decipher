import java.util.Scanner;

class YoungerAgeException extends RuntimeException
{
YoungerAgeException(String msge)
{
super(msge);
}
}
class VotingSystem
{
public static void main(String[] args)
{
Scanner s=new Scanner(System.in);
System.out.println(" enter your age");

int age=s.nextInt();
try
{
if(age<18)
{
throw new YoungerAgeException(" you are not eligeble for voting");
}
else 
{
System.out.println(" you are eligible for voting");
}
}
catch(YoungerAgeException e)
{
e.printStackTrace();
}
System.out.println(" hello");
}
}
