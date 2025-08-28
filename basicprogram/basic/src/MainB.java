class Bank
{
int getRateOfInterest()
{
return 0;
}
}
class Sbi extends Bank
{
int getRateOfInterest()
{
return 4;
}
}
class Pnb extends Bank
{
int getRateOfInterest()
{
return 6;
}
}
class Bob extends Bank
{
int getRateOfInterest()
{
return 5;
}
}
public class MainB
{
public static void main(String[] args)
{
Sbi o1=new Sbi();
Pnb o2=new Pnb();
Bob o3=new Bob();
System.out.println("sbiRateOfInterest:" +o1.getRateOfInterest());
System.out.println("pnbRateOfInterest:" +o2.getRateOfInterest());
System.out.println("bobRateOfInterest:" +o3.getRateOfInterest());
}
}


