import java.util.*;
class ReverseNumber
{
    public static void main(String args[])
    {
        Scanner IN=new Scanner(System.in);

        int rn=0,n,r;
        System.out.println("Enter the value and find the Reverse Number");
        n=IN.nextInt();
        while(n!=0)
        {
            r=n%10;
            rn=rn*10+r;
            n=n/10;

        }
        System.out.println("Reverse number is the "+rn);

    }
}
