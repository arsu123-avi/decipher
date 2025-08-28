class DigitNo
{
public static void main(String[] args)
{
int a=123456;
while(a!=0)
{
int digit=a%10;
System.out.println(digit);
a/=10;
}
}
}
