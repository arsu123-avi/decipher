public class Text1 extends Thread
{
public void run()
{
System.out.println(" threads are safe");
}
public static void main(String[] args)
{
try
{
Text1 t=new Text1();
t.start();
Text1 t2=new Text1();
t2.start();
}
catch(Exception e)
{
System.out.println("arvind");
}
}
} 