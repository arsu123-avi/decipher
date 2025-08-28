public class DataDnIncreament
{
public static void main(String[] args)
{
int a=720;
int b=361,z;
a=++b;
b=++a + b++;
z=++a;
if(z%b==0)
System.out.println("z=" +z);
else
System.out.println("b=" +b);
}
}