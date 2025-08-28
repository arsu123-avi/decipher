class ThisKey
{
int i;
public void modif(int i)
{
this.i=i;
}
public void show()
{
System.out.println(i);
}
}
class SetValue
{
public static void main(String[] args)
{
ThisKey obj=new ThisKey();
obj.modif(100);
obj.show();
}
}
