interface calculator
{
    int add(int a,int b);
}

public class Program1 implements calculator
{
    public int add(int a,int b)
    {
        return a+b;
    }
    public static void main(String[] args)
    {
calculator pc=new Program1();
int reuslt=pc.add(10,20);
System.out.println(reuslt);
    }
}
