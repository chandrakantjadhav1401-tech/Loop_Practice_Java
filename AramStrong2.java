import java.util.*;
class AramStrong2
{
public static void main(String args[])
{
Scanner IN=new Scanner(System.in);
int n,r,t=0,c;
System.out.println("Enter the any Number");
n=IN.nextInt();
c=n;
for(;n!=0;)
{
r=n%10;
t=(r*r*r)+t;
n=n/10;
}
if(c==t)
{
System.out.println("Number is the Aramstrong");
}
else
{
System.out.println("Number is the not AramStrong");
}
}
}
