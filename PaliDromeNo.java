import java.util.*;
class PaliDrome
{
public static void main(String args[])
{
Scanner IN=new Scanner(System.in);
int n,rn=0,r,c;

System.out.println("Enter the any Number");
n=IN.nextInt();
c=n;
while(n!=0)
{
r=n%10;
rn=rn*10+r;
n=n/10;

}
if(c==rn)
{
System.out.println(rn+"Number are the Pallidrome");
}
else
{
System.out.println(rn+"Number are the not Pallidrome");
}
}
}