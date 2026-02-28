
class Lnest1
{
public static void main(String args[])
{

int s, e=50, f, n, i,t=0;
        for (s = 10; s <= e; s++) 
	{
            f = 0;
		
            n = s;
	    i = 2;
        while(i<=n/2)
        {
            if(n%i==0)
            {
                t=i+t;
            }
            i++;
        }
        if(n==0)
        {
            System.out.println(n+"number is perfect");
        }
}

}
}