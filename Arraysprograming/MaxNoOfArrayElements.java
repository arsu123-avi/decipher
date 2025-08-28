class MaxNoOfArrayElements
{
public static void main(String[] args)
{
int a[]={200,340,400,95,60,7,39,210,412,70,10};
int sum,i,max=a[0];
for(i=1; i<a.length;i++)
{
if(max<a[i])
{
max=a[i];
}
}
System.out.println("max no of array element:" +max);
}}