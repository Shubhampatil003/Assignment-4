import java.util.Scanner;
	public class PrintNum{
	public static void main(String[] args){
	int x,y;
	Scanner sc=new Scanner(System.in);

	System.out.println("Enter from where you have to print :");
	x=sc.nextInt();
	System.out.println("Enter upto where you have to print :");
	y=sc.nextInt();
	
	for(int i=x;i<=y;i++)
	{
	   System.out.println(i);
	}
   }
}