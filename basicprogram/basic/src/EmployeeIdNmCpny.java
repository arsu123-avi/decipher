class EmployeeIdNmCpny
{
 int emp_id;
String name;
static String company;
EmployeeIdNmCpny(int emp, String name)
{
this.emp_id=emp;
this.name=name;
}
void display()
{
System.out.println(emp_id+ " " +name+ " " +company);
}
public static void main(String[] args)
{
EmployeeIdNmCpny e1=new EmployeeIdNmCpny(120, "Arvind");
e1.display();
EmployeeIdNmCpny e2=new EmployeeIdNmCpny(121, "tonu");
e2.display();
}
} 