class StarPattern8
{
public static void main(String[] args)
{
int i,n=4;
int j;
for(i=1; i<=5; i++)
{
for(j=4; j>=i; j--)
{
System.out.print(" ");
}
for(j=1; j<=(2*i-1); j++)
{
System.out.print("*");
}
System.out.println( );
}
}
}
