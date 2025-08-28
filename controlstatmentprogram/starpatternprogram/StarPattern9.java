class StarPattern9
{
public static void main(String[] args)
{
int i;
int j;
for(i=1; i<=4; i++)
{
for(j=1; j<=i; j++)
{
System.out.print(" ");
}
for(j=4; j>=i; j--)
{
System.out.print("*");
}
for(j=3; j>=i; j--)
{
System.out.print("*");
}
System.out.println();
}
}
}
