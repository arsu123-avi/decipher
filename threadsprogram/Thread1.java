public class Thread1 extends Thread
{
public void run()
{
System.out.println(" threads are safe");
}
public class Thread2 extends Thread
{
public void run()
{
System.out.println(" thread are not safe");
}
public static void main(String[] args)
{
Thread1 th1=new Thread1();
th1.start();
Thread2 th2=new Thread2();
th2.start();
}
}}