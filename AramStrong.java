import java.util.*;
class AramStrong
{
public static void main(String args[])
{
Scanner IN=new Scanner(System.in);

int n,r,t=0,c;

System.out.println("Enter the any Number");

n=IN.nextInt();

c=n;

while(n!=0)
{
r=n%10;
t=(r*r*r)+t;
n=n/10;
}

if(c==t)
{
System.out.println("Number are the Aremstrong");
}

else
{
System.out.println("Number is not Aramstrong");
}

}
}