import java.util.Scanner;
	public class number{
	public static void main(String[] args){
	int n;
	int sum=0;
	Scanner sc=new Scanner(System.in);

	System.out.println("Enter N :");
	n=sc.nextInt();
	
	for(int i=1;i<=n;i++)
	{
	   sum+=i;
	}
	System.out.println("Sum of the N number is : " + sum );

   }
}