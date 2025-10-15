
                  // Practice set
/*
1. Create a class circle and use inheritance to create another class cylinder from it
2. Create a class rectangle and use inheritance to create another class cuboid, try to keep it 
   as close to the real-world scenario as possible 
*/
 // problem 1

 class circle
 {
    public int radius;

    circle(int x)
    {
       this.radius = x;
    }
    public double area()
    {
        return Math.PI*this.radius*this.radius;
    }
 }

 class cylinder extends circle
 {
     public int hiegth;

    cylinder(int x, int y)
    {
       super(x);
       this.hiegth = y;
    }

    public double volume()
    {
        return Math.PI*this.radius*this.radius*this.hiegth;
    }
 }

 // problem 2
 class reactangle
 {
     private int length;
     private int width;

     public void setLength(int length)
     {
       this.length = length;
     }

     public int getLength()
     {
        return length;
     }

     public void setWidth(int width)
     {
       this.width = width;
     }

     public int getWidth()
     {
        return width;
     }

     public void area()
     {
        System.out.println("Area of rectangle : " + (length*width));
     }

 }

class quebe extends reactangle
{
    public int hiegth;
    
    public void setHiegth(int a)
    {
        if(a<=0)
        {
            System.out.println("Error");
        }
        this.hiegth = a;
    }

    public int getHiegth()
    {
        return hiegth;
    }

    public void volume()
    {
        System.out.println("Volume of Quebe : " + (getLength()*hiegth*getWidth()));
    }

}
 
 class main52
 {
    public static void main(String[] args)
    {
        // Problem 1
        cylinder obj = new cylinder(3,12);
        System.out.println("The area of circle : " + obj.area());
        System.out.println("The volume of cylender : " + obj.volume());

        // Problem 1
        quebe obj1 = new quebe();
        obj1.setLength(12);
        obj1.setWidth(10);
        obj1.setHiegth(5);
        obj1.area();
        obj1.volume();

    }
 }

