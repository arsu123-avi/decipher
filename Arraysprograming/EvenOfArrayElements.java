class EvenOfArrayElements
{
public static void main(String[] args)
{
int a[]={2,3,4,5,6,7};
int sum=0,i;
for(i=0; i<a.length;i++)
{
if(a[i]%2!=0)
{
System.out.println("print odd no of array element:" +a[i]);
}
if(a[i]%2==0)
{
System.out.println("print even no of array element:" +a[i]);
}
}
}}