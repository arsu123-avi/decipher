class Employee
{
private int emp_id;
public void setempid(int eid)
{
emp_id=eid;
}
public int getempid()
{
return emp_id;
}
}
class EncapsulationCompany
{
public static void main(String[] args)
{
Employee e=new Employee();
e.setempid(110);
System.out.println(e.getempid());
}}

