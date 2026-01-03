import java.util.Scanner;
	public class Odd{
	public static void main(String[] args){
	int n;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter N:");
	n=sc.nextInt();
	
	System.out.println("Odd Numbers Upto N are : " );
	for(int i=1;i<=n;i++)
	{
	  if(i%2!=0)
	  System.out.println(i);
	}
	
    }
}