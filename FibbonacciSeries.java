import java.util.*;
class FibbonacciSeries
{

public static void main(String args[])

{

Scanner IN=new Scanner(System.in);

int n,a,b,c,i;

System.out.println("Enter the any number of term");

n=IN.nextInt();

a=0;

b=1;

System.out.println(a+"\t"+b);

for(i=3;i<=n;i++)
{

c=a+b;

System.out.println("\t"+c);

a=b;

b=c;

}
}
}