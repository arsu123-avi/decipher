public class ThreadMe extends Thread
{
public void run()
{
System.out.println(Thread.currentThread().getName());
}
public static void main(String[] args)
{
System.out.println("hy:" +Thread.currentThread().getName());
ThreadMe tm=new ThreadMe();
tm.start();
tm.setName("arvind");
ThreadMe tm2=new ThreadMe();
tm2.start();
tm2.setName("nagar");
}
}