import java.util.Scanner;

interface id
{
    String empname(String s,String b);

}

public class Program3
{
    public static void main(String[] args)
    {
        id name=( String s,String b ) -> s+b;
        String c=name.empname("arvind", "tonu");
        System.out.println("modern type concatenate name:" +c);
    }
}
