import java.util.Scanner;
	public class Getsum{
	public static void main(String[] args){
	int x,y;
	int sum=0;
	Scanner sc=new Scanner(System.in);

	System.out.println("Enter from where you have to start :");
	x=sc.nextInt();
	System.out.println("Enter upto where you have to end :");
	y=sc.nextInt();
	
	for(int i=x;i<=y;i++)
	{
	   sum+=i;
	}
	System.out.println("Sum of numbers is :" + sum );
   }
}