class OverloadMainMethod
{
public static void main(String[] args)
{
System.out.println(1);
OverloadMainMethod obj=new OverloadMainMethod();
OverloadMainMethod.main(20);
}
public static void main(int a)
{
System.out.println(2);
}
}
