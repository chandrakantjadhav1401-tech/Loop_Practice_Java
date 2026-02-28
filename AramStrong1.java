import java.util.*;
class AramStrong1
{
public static void main(String args[])
{
Scanner IN=new Scanner(System.in);
int n,r,t=0,c;
System.out.println("Enter the any Number");
n=IN.nextInt();
c=n;
do
{
r=n%10;
t=(r*r*r)+t;
n=n/10;
}while(n!=0);
if(c==t)
{
System.out.println("Number is the AramStrong");
}
else
{
System.out.println("Number is not Aranstrong");
}
}
}