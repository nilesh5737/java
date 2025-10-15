


import java.util.Scanner;

public class main11
{
    public static void main(String[] args)
    {
        Scanner sc1 = new Scanner(System.in);
        int []a = new int[5];
        for(int i=0;i<5;i++)
        {
            System.out.print("Enter the number " + (i+1) + " : ");
            int num=sc1.nextInt();
            a[i] = num;
        }

        int min=a[0];
        for(int j=1;j<5;j++)
        {
            if(min>a[j])
              min=a[j];
        }

        System.out.println("Smallest number is : " + min);
    } 
}
