import java.util.*;
class Prime2
{
public static void main(String agrs[])
{
Scanner IN=new Scanner(System.in);

int i,n,f=0;

System.out.println("Enter the value and find the prime or not");
n=IN.nextInt();
for(i=2;i<n;i++)
{
if(n%i==0)
{
f=1;
break;
}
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