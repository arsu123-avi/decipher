class StarPattern3
{
public static void main(String[] args)
{
int i;
int j;
for(i=1; i<=3; i++)
{
for(j=1; j<=i; j++)
{
System.out.print("*");
}
System.out.println( );
}
for(i=4; i>=1; i--)
{
for(j=1; j<=i; j++)
{
System.out.print("*");
}
System.out.println( );
}
}
}

