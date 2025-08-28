class CountNo
{
public static void main(String[] args)
{
int a=123456;
int count=1;
while(a!=0)
{
a/=10;
count++;
System.out.println(a);
}
}
}