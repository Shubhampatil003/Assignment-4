import java.util.Scanner;
	public class factorSum{
	public static void main(String[] args){
	int n;
	int sum=0;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number:");
	n=sc.nextInt();
	
	
	for(int i=1;i<=(n);i++)
	{
	 if(n%i==0)
	 sum+=i;
	}
        System.out.println("Sum of Factors is : " + sum);
   }
}