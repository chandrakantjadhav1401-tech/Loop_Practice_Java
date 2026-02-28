import java.util.*;
class Prime1
{
public static void main(String args[])
{
Scanner IN=new Scanner(System.in);
int i,n,f=0;

System.out.println("Enter the any type value and find the prime or not");
n=IN.nextInt();
i=2;
do
{
if(f==0)
{
System.out.println(n+"is prime");
}

else
{
System.out.println(n+"is not prime");
}

if(n%i==0)
{
f=1;
break;
}
i++;
}while(i<n);
}
}