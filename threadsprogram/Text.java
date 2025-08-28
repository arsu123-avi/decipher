public class Text implements Runnable
{
public void run()
{
System.out.println(" threads are safe");
}
public static void main(String[] args)
{
Text t=new Text();
Thread th=new Thread(t);
th.start();
}
} 