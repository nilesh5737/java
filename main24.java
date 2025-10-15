 
                      // Break and continue
/*

Break statement :
- The break statement is used to exit the loop irrespective of whether the condition is true or false.
- Whenever a ‘break’ is encountered inside the loop, the control is sent outside the loop

Continue statement : 
- The continue statement is used to immediately move to the next iteration of the loop.
- The control is taken to the next iteration thus skipping everything below ‘continue’ inside 
  he loop for that iteration

*/
public class main24
{
    public static void main(String[] args)
    {
        // Break
        for(int i=0;i<5;i++)
        {
            System.out.println(i);
            System.out.println("Wellcome");
            if(i==2)
            {
                System.out.println("Ending the loop");
                break;
            }
        }


        // continue
        for(int i=0;i<5;i++)
        { 
            if(i==2)
            {
                System.out.println("without executing bellow line of continue Direct go to next iteration");
                continue;
            }
            System.out.println(i);
            System.out.println("Wellcome");
        }
    }
}