import java.util.Scanner;
	public class EvenSum{
	public static void main(String[] args){
	int n;
	int sum=0;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter N:");
	n=sc.nextInt();

	for(int i=1;i<=n;i++)
	{
	  if(i%2==0)
	  sum+=i;
	}
	System.out.println("Sum of even numbers in given range is: " + sum);
	}
}

