class Sum2DigitNoOfArrayElements
{
public static void main(String[] args)
{
int a[]={2,-30,4,35,-61,7,-8,11,4,91,-8};
int sum,i,c=0;
for(i=0; i<a.length;i++)
{
if(a[i]>0 && a[i]<100)
{
c=c+a[i];
}
}
System.out.println("print sum of 2 digit no of array element:" +c);
}}