class ArrayMergeProgram
{
public static void main(String[] args)
{
int a1[]={1,2,3,4},
a2[]={5,6,7,8,9};
int asize1=a1.length,
asize2=a2.length,i;
int asize3=asize1+asize2;
int a3[]=new int[asize3];
for(i=0; i<a1.length; i++)
{
a3[i]=a1[i];
for(i=0; i<a2.length; i++)
{
a3[asize1+i]=a2[i];
}
}
System.out.println(a3);
}
}