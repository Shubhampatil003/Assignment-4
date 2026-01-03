import java.util.Scanner;
	public class Fact{
	public static void main(String[] args){
	int n;
	int fact=1;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter N:");
	n=sc.nextInt();
	
	for(int i=n;i>=1;i--)
	{
	  fact*=i;
	}
	System.out.println("Factorial of given number is : " + fact);
	}
}