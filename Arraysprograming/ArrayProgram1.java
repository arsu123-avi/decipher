class ArrayProgram1
{
public static void main(String[] args)
{
int a[]={7,4,5,6,8,9,3,10};
int max=a[0],i;
for(i=1; i<a.length; i++)
{
if(max<a[i])
max=a[i];
}
System.out.println("maximum value:" +max);
}
}

