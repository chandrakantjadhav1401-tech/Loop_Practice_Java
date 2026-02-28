import java.util.*;
class PerfactNumber
{
    public static void main(String args[])
    {
        Scanner IN=new Scanner(System.in);
        int i,n,t=1;

        System.out.println("Enter the any number");
        n=IN.nextInt();
        i=2;
        while(i<=n/2)
        {
            if(n%i==0)
            {
                t=i+t;
            }
            i++;
        }
        if(n==t)
        {
            System.out.println(n+"number is perfect");
        }
        else
        {
            System.out.println(n+"Number is the not perfect");
        }
    }
}

