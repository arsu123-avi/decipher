class EmployeeIdNmCpny
{
 int emp_id;
           String name;
      String company;
               EmployeeIdNmCpny(int emp, String name, String compny)
        {
    this.emp_id=emp;
  this.name=name;
this.company=compny;
       }
void display()
            {
             System.out.println(emp_id+ " " +name+ " " +company);
             }
             public static void main(String[] args)
                     {
                     EmployeeIdNmCpny e1=new EmployeeIdNmCpny(120, "Arvind", "decipher");
          e1.display();
                     EmployeeIdNmCpny e2=new EmployeeIdNmCpny(121, "tonu", " decipher");
          e2.display();
                        }
                          } 