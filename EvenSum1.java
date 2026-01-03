import java.util.Scanner;
	public class EvenSum1{
	public static void main(String[] args){
	int x,y;
	int sum=0;
	Scanner sc=new Scanner(System.in);
	System.out.println("Start from:");
	x=sc.nextInt();
	System.out.println("Upto:");
	y=sc.nextInt();

	for(int i=x;i<=y;i++)
	{
	  if(i%2==0)
	  sum+=i;
	}
	System.out.println("Sum of Even numbers in given range is: " + sum);
	}
}