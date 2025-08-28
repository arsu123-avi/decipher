import java.util.ArrayList;
import java.util.Scanner;
import java.util.ListIterator;

class Student
{
    int roll;
    String name;
    String address;
   Student(int roll,String name,String address)
    {
       this.roll=roll;
        this.name=name;
        this.address=address;
    }
}

public class Program7
{
    public static void main(String[] args)
{
    //Scanner sc=new Scanner(System.in);
    //System.out.println("Enter Roll Number");
    //int roll=sc.nextInt();
    //System.out.println("Enter Name:");
    //String name=sc.next();
    //System.out.println("Enter Address:");
    //String address=sc.next();
    Student s1=new Student(101,"arvind","chuth ka barwara");
    Student s2=new Student(102, "sachin", "tonk");
    Student s3=new Student(103,"tonu", "tonk");
    ArrayList<Student> al1=new ArrayList<>();
    al1.add(s1);
    al1.add(s2);
    al1.add(s3);
    ListIterator lt=al1.listIterator();

    while(lt.hasNext())
        {
        Student temp=(Student)lt.next();
        System.out.println(temp.roll+" "+temp.name+" "+temp.address);
}
}}
