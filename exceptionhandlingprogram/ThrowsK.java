import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileNotFoundException;

class ReadAndWrite
{
void readfile() throws FileNotFoundException
{
String text=" hy toni";
FileInputStream fis =new FileInputStream("d:/ avi.txt");
}
void savefile() throws FileNotFoundException
{
String text=" hy toni";
FileOutputStream fos=new FileOutputStream("d:/ toni.txt");
}
}
class ThrowsK
{
public static void main(String[] args)
{
ReadAndWrite rw=new ReadAndWrite();
try
{
rw.readfile();
}
catch(FileNotFoundException e)
{
e.printStackTrace();
}
try
{
rw.savefile();
}
catch(FileNotFoundException e)
{
System.out.println(e);
}
System.out.println("hy");
}
}

