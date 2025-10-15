
                   // Custom class
class Employee
{
    int id;                 // Atrribute
    String name;            // Atrribute
    double salary;          // Atrribute

    public void printdata()
    {
        System.out.println("My id is : " + id);
        System.out.println("My name is : " + name);
    }

    public double getsalary()
    {
        return salary;
    }

    
}
public class main38
{
    public static void main(String[] args)
    {
       Employee obj1 = new Employee();
       Employee obj2 = new Employee();
       
       // Setting Attributes for obj1
       obj1.id = 01;
       obj1.name = "Atharav";
       obj1.salary = 53434;
       
       // Setting Attributes for obj2
       obj2.id = 02;
       obj2.name = "Sandip";
       obj2.salary = 45434;

       obj1.printdata();
       double sal_Atharav = obj1.getsalary();
       System.out.println(sal_Atharav);

       obj2.printdata();
       double sal_Sandip = obj2.getsalary();
       System.out.println(sal_Sandip);


    }
}