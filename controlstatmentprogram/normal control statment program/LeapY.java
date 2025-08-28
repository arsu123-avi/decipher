class LeapY
{
public static void main(String[] args)
{
int a=2024;
if((a%4==0 && a%100!=0) || a%400==0)
{
System.out.print(" year is leap");
}
else
{
System.out.println(" year is not leap");
}
}
}
