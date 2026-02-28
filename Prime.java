import java.util.*;
class Prime
{
public static void main(String args[])
{
Scanner IN=new Scanner(System.in);

int i,n,f=0;
System.out.println("Enter the any number");
n=IN.nextInt();

i=2;
while(i<n)
{
if(n%i==0)
{
f=1;
break;
}
i++;
}

if(f==0)
{
System.out.println(n+"is prime");
}

else
{
System.out.println(n+"is not prime");
}

}
}