
                    // Practice set 
/*
    1. create a class cylinder and use getter and setters to set its radius and height 
    2. use ➊ to calculate surface and volume of the cylinder 
    3. Overload a constructor used to initialize a rectangle of length and breath 5 for using 
       custom parameters 
 
*/
class cylender
{
    private float length;
    private float radius;
    private float pi = 3.14f;

    public float getRadius()
    {
        return radius;
    }

    public float getLength()
    {
        return length;
    }

    public void setRadius(int radius)
    {
         this.radius = radius;
    }

    public void setLength(int length)
    {
         this.length = length;
    }
    public float surfaceArea()
    {
        return ((2*pi*radius*radius) + (2*pi*radius*length));
    }
    public float volume()
    {
        return (pi*radius*radius*length);
    }

}

class rectangle
{
   private int length;
   private int width;

   public rectangle()
   {
    length = 5;
    width = 4;
   }

   public rectangle(int a, int b)
   {
      length = a;
      width = b;
   }

   public int getLength()
    {
        return length;
    }

    public int getWidth()
    {
        return width;
    }

   
}

class main44
{
    public static void main(String[] args)
    {
        cylender obj = new cylender();

        //problrm 1
        obj.setLength(14);
        obj.setRadius(2);
        System.out.println("Radius : " + obj.getRadius());
        System.out.println("Length : " + obj.getLength());

        //problem 2
        System.out.println("Area   : " + obj.surfaceArea());
        System.out.println("Volume : " + obj.volume());

        //problem 3
        rectangle obj1 = new rectangle(34,20);
        System.out.println("\nRectangle length : " + obj1.getLength());
        System.out.println("Rectangle widgth : " + obj1.getWidth());

    }
}