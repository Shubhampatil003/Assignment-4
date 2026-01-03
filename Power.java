import java.util.Scanner;
	public class Power{
	public static void main(String[] args){
	int x,n;
	ints res=1;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter X:");
	x=sc.nextInt();
	System.out.println("Enter N:");
	n=sc.nextInt();

	for(int i=1;i<=n;i++)
	{
	  res*=x;
	}
	System.out.println("Output for x^n is : " + res);
	}
}