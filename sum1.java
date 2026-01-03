import java.util.Scanner;
	public class sum1{
	public static void main(String[] args){
	int n;
	int sum=0;
	Scanner sc=new Scanner(System.in);

	System.out.println("Enter N :");
	n=sc.nextInt();
	
	for(int i=100;i<=n;i++)
	{
	   sum+=i;
	
	}
	System.out.println("Sum of Numbers from 100 to N is : " + sum );

   }
}