class ThreadGet extends Thread
{
public void run()
{
System.out.println("thread child");
System.out.println(Thread.currentThread().getPriority());
}
public static void main(String[] args)
{
System.out.println("main thread:" +Thread.currentThread().getPriority());
ThreadGet tg=new ThreadGet();
tg.setPriority(MAX_PRIORITY);
tg.setPriority(11);
tg.start();

}
}