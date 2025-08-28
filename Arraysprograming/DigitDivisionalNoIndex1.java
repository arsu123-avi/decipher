class DigitDivisional1NoIndex
{
public static void main(String[] args)
{
int a[]={2,-35,18,-5,-10,61};
int i;
for(i=0; i<a.length;i++)
{
if(a[i]%5==0 && a[i]%7!=0)
{
System.out.println(a[i]);
}
}
}
}
