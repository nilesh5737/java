
                              // Inheritance

interface Bicycle
{
    int num = 34;                      // final variable
    void applyBrake();
    void speedUp();
}

interface HornBicycle
{
    void blowHorn();
}

class AvonCycle implements Bicycle, HornBicycle
{
    public void self()
    {
        System.out.println("Wellcome !!!");
    }

    public void applyBrake()
    {
        System.out.println("Applying Break");
    }

    public void speedUp()
    {
        System.out.println("Applying Speed");
    }

    public void blowHorn()
    {
         System.out.println("Pea Pea Pea po po");
    }
    
}

public class main55
{
    public static void main(String[] args)
    {
        AvonCycle obj = new AvonCycle();
        obj.self();
        obj.applyBrake();
        obj.speedUp();
        obj.blowHorn();
       // obj.num = 34;                   //cannot assign a value to final variable num
        System.out.println(obj.num);

        Bicycle obj2 = new AvonCycle();
        obj2.applyBrake();
        obj2.speedUp();
       // obj2.self();
        
       //obj2.blowHorn();               // Variable obj2 of type Bicycle
    }
}
