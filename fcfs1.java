import java.util.*;

public class fcfs1 {
    public static void main(String args[])
    { 
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number of process : ");
    int n =sc.nextInt();

    int at[]=new int[n];
    int bt[]=new int[n];
    int ct[]=new int[n];
    int tat[]=new int[n];
    int wt[]=new int[n];
    int pid[]=new int[n];

    for(int i =0;i<n;i++)
    {
        System.out.println("Enter the Process"+ (i+1) + "Arrival Time :");
        at[i]=sc.nextInt();
        System.out.println("Enter the Process"+ (i+1) + "Brust Time :");
        bt[i]=sc.nextInt();
        pid[i]=i+1;
    }

    int st = 0;
    int temp;

    for(int i = 0;i<n-1;i++)
    {
       for(int j=i+1;j<n;j++)
       {
         if(at[i] > at[j])
         {
              temp=at[i];
              at[i]=at[j];
              at[j]=temp;
              
              temp=bt[i];
              bt[i]=bt[j];
              bt[j]=temp;

              temp=pid[i];
              pid[i]=pid[j];
              pid[j]=temp;



         }
       }

        
       
    }
    double avgtat=0,avgwt=0;

    for(int i=0;i<n;i++)
       {
           if(at[i]<=st)
           {
              st+=bt[i];
              ct[i]=st;
              tat[i]=ct[i]-at[i];
              wt[i]=tat[i]-bt[i];
              avgtat+=tat[i];
              avgwt+=wt[i];
           }
           else
           {
            st=at[i];
            st+=bt[i];
            ct[i]=st;
            tat[i]=ct[i]-at[i];
            wt[i]=tat[i]-bt[i];
            avgtat+=tat[i];
            avgwt+=wt[i];

           }

           


       }
       
       System.out.println("\n_____________________");
           System.out.println("Average tat = " + avgtat);
           System.out.println("Average wt = " + avgwt);
           System.out.println("Procees\t\tAt\t\tbt\t\tct\t\ttat\t\twt");
           for(int i=0;i<n;i++)
           {
            System.out.println(pid[i]+"\t\t"+at[i]+"\t\t"+bt[i]+"\t\t"+ct[i]+"\t\t"+tat[i]+"\t\t"+wt[i]);
           }

           sc.close();

    }


}
