import java.util.Scanner;
	public class Even{
	public static void main(String[] args){
	int n;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter N:");
	n=sc.nextInt();
	
	System.out.println("Even Numbers Upto N are : " );
	for(int i=1;i<=n;i++)
	{
	  if(i%2==0)
	  System.out.println(i);
	}
	
    }
}