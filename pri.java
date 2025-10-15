import java.util.*;

public class pri
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of the proccess : ");
        int n=sc.nextInt();

        int at[]=new int[n];
        int bt[]=new int[n];
        int ct[]=new int[n];
        int tat[]=new int[n];
        int wt[]=new int[n];
        int pid[]=new int[n];
        int p[]=new int[n];
        int pf[]=new int[n];

        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the process " +(i+1)+ "Arrival time");
            at[i]=sc.nextInt();
            System.out.println("Enter the process " +(i+1)+ "brust time");
            bt[i]=sc.nextInt();
            System.out.println("Enter the process " +(i+1)+ "Privority");
            p[i]=sc.nextInt();
            pid[i]=i+1;
            pf[i]=0;

        }

        int a=0,b=0;
        int st=0;

        while(a<n)
        {
            int MAX = 99;
            for(int i=0;i<n;i++)
            {
                if((at[i]<=st) && (pf[i]==0 && p[i]<MAX))
                {
                    MAX = p[i];
                    b=i;
                }
            }

            st+=bt[b];
            ct[b]=st;
            pf[b]=1;
            a++;

        }

        for(int i=0;i<n;i++)
        {
            tat[i]=ct[i]-at[i];
            wt[i]=tat[i]-bt[i];
        }

        
        System.out.println("============================================================================\n");
        System.out.println("Arrival\t\tBurst\t\tPriority\t\tct\t\ttat\t\tWt");
        for(int i=0; i<n; i++)
        {
            System.out.println(at[i]+"\t\t"+bt[i]+"\t\t"+p[i]+"\t\t\t"+ct[i]+"\t\t"+tat[i]+"\t\t"+wt[i]);
        }
        sc.close();

    
    }
}