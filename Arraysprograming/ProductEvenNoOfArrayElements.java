class ProductEvenNoOfArrayElements
{
public static void main(String[] args)
{
int a[]={2,3,4,5,6,7,3,2,4,7,1};
int sum,i,c=1;
for(i=0; i<a.length;i++)
{
if(a[i]%2==0)
{
c=c*a[i];
}
}
System.out.println("print odd no of array element:" +c);
}}