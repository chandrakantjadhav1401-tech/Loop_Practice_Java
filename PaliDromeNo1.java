import java.util.*;
class PaliDrome1
{
public static void main(String args[])
{
Scanner IN=new Scanner(System.in);

int r,n,rn=0,c;
System.out.println("Enter the any Number");
n=IN.nextInt();
c=n;
do
{
r=n%10;
rn=rn*10+r;
n=n/10;
}while(n!=0);
if(c==rn)
{
System.out.println("number is the Pallidrome");
}
else
{
System.out.println("Numner is not Pallidrome");
}

}
}