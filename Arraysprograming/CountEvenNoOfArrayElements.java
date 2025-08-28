
class CountEvenNoOfArrayElements
{
public static void main(String[] args)
{
int a[]={2,3,4,5,6,7,3,2,4,7,1};
int sum,i,count=0;
for(i=0; i<a.length;i++)
{
if(a[i]%2==0)
{
System.out.println("count even no of array element:" +a[i]);
count++;
}
}
}}