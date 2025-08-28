public class ThreadM extends Thread
{
public void run()
{
Thread.currentThread().setName("thread1");
System.out.println(Thread.currentThread().getName());
System.out.println("hy");
}
public static void main(String[] args)
{
ThreadM tm=new ThreadM();
tm.start();
ThreadM tm1=new ThreadM();
tm1.start();
Thread.currentThread().setName("main method");
System.out.println(Thread.currentThread().getName());
}
}