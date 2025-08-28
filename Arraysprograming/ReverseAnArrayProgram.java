class ReverseAnArrayProgram
{
public static void main(String[] args)
{
int a[]={2,3,4,5,6,7};
int n=a.length,i;
for(i=0; i<n/2; i++)
{
 int temp=a[i];
a[i]=a[n-i-1];
a[n-i-1]=temp;
}
for(i=0; i<n; i++)
{
System.out.println(a[i] );
}
}
}