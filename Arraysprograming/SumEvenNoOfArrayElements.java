class SumEvenNoOfArrayElements
{
public static void main(String[] args)
{
int a[]={2,3,4,5,6,7,8,2,4,6,8};
int sum,i,c=0;
for(i=0; i<a.length;i++)
{
if(a[i]%2==0)
{
c=c+a[i];
}
}
System.out.println("print odd no of array element:" +c);
}}