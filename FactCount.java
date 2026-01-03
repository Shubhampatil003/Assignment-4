import java.util.Scanner;
	public class FactCount{
	public static void main(String[] args){
	int n;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter A number:");
	n=sc.nextInt();
	int fact=0;

	for(int i=1;i<=n;i++){
		if(n%i==0)
		fact++;
		}
	System.out.println("Number of Factors for a Given number is: " + fact);
	}
}

