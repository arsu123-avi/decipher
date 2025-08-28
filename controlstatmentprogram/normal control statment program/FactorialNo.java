class FactorialNo
{
public static void main(String[] args)
{
int i=5,fact=1;
do
{
fact*=i;
i--;
}
while(i>0);
System.out.println(fact);
}
}