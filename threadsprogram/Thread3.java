class Thread1 extends Thread
{
public void run()
{
System.out.println(" video is play");
}
}
class Thread2 extends Thread
{
public void run()
{
System.out.println(" music is play");
}
}
public class Thread3
{
public static void main(String[] args)
{
Thread1 th1=new Thread1();
th1.start();
Thread2 th2=new Thread2();
th2.start();
}}