import java.util.Scanner;
	public class Odd1{
	public static void main(String[] args){
	int x,y;
	Scanner sc=new Scanner(System.in);
	System.out.println("Start From:");
	x=sc.nextInt();

	System.out.println("Upto:");
	y=sc.nextInt();

	System.out.println("Odd Numbers between the given range are : " );
	for(int i=x;i<=y;i++)
	{
	  if(i%2!=0)
	  System.out.println(i);
	}
	
    }
}