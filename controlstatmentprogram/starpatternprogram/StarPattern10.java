class StarPattern10
{
public static void main(String[] args)
{
int i;
int j;
for(i=1; i<=5; i++)
{
for(j=5; j>1; j--)
{
System.out.print(" ");
}
for(j=1; j<(i*2); i++)
{
if(j>1 && j<(i*2)-1)
{
System.out.print(" ");
}
else
{
System.out.print("*");
}
}
System.out.println();
}
}
}

