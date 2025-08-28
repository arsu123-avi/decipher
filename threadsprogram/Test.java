public class Test extends Thread
{
int a;
String s;
public void run()
{
System.out.println(" threads are safe");
}
public void start(int x, String y)
{
a=x;
s=y;
System.out.println(" threads are not safe");
}
public static void main(String[] args)
{
Test t=new Test();
t.start(10, "arvind");
t.start();
}
}