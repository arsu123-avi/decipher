import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

class FileCloseDemo
{
public static void main(String[] args) throws IOException
{
FileInputStream fis=null;
try
{
fis=new FileInputStream("d:/ avi.txt");
}
catch(Exception e)
{
System.out.println(" file not found");
}
finally
{
if(fis !=null)
{
fis.close();
}
System.out.println(" file closed");
}
}}