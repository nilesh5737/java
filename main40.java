
                           // Getter and Setter
/*
Access Modifiers
  Access Modifiers specify where a property/method is accessible. 
  There are four types of access modifiers in java :
        - private
        - default
        - protected
        - public

Access Modifier	 within class	within package	outside package by subclass only	outside package
  public	        Y	              Y	                Y	                             Y
  protected	        Y	              Y	                Y	                             N
  Default	        Y	              Y	                N	                             N
  private	        Y	              N	                N	                             N

From the above table, notice that the private access modifier can only be accessed within the class. 

-> Getters and Setters :
       Getter ➼    Returns the value  [accessors]
       setter ➼    Sets / updates the value  [mutators]
*/
class Employee
{
    private int id;
    private String name;

    public void setData(int x, String y)
    {
        id = x;
        name = y;
    }

    public void getData()
    {
        System.out.println("Id : " + id);
        System.out.println("Name : " + name);
    }
}
public class main40
{
    public static void main(String[] args)
    {
       Employee obj1 = new Employee();

       //obj1.id = 34    //--> Throws an error due to private access modifier

       obj1.setData(34,"Nilesh");
       obj1.getData();
    }
}