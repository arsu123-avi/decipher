class StarPattern7
{
public static void main(String[] args)
{
int i,n=4;
int j;
for(i=1; i<=4; i++)
{
for(j=3; j>=i; j--)
{
System.out.print(" ");
}
for(j=1; i>=j; j++)
{
System.out.print("*");
}
System.out.println( );
}
for(i=5; i>=1; i--)
{
for(j=1; j<=i; j++)
{
System.out.print(" ");
}
for(j=4; j>=i; j--)
{
System.out.print("*");
}
System.out.println();
}
}
}