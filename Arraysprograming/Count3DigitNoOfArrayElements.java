class Count3DigitNoOfArrayElements
{
public static void main(String[] args)
{
int a[]={200,340,400,95,60,7,39,210,412,70,10};
int sum,i,count=0;
for(i=0; i<a.length;i++)
{
if(a[i]>99 && a[i]<1000)
{
System.out.println("count even no of array element:" +a[i]);
count++;
}
}
}}