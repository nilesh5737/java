
                         // Inheritance in interface

interface sample
{
    void math1();
    void math2();
}

interface sample1 extends sample
{
    void math3();
    void math4();
}

class myClass implements sample1
{
    public void math1()
    {
        System.out.println("Maths1");
    }

    public void math2()
    {
        System.out.println("Maths2");
    }

    public void math3()
    {
        System.out.println("Maths3");
    }

    public void math4()
    {
        System.out.println("Maths4");
    }

}

public class main58
{
    public static void main(String[] args)
    {
        myClass obj = new myClass();
        obj.math1();
        obj.math2();
        obj.math3();
        obj.math4();
    }
}