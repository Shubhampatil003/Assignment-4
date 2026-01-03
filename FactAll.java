import java.util.Scanner;
	public class FactAll{
	public static void main(String[] args){
	int n;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a Number !");
	n=sc.nextInt();
	int sum=0;
	int count=0;
	System.out.println("Factors of given number are : " );
	for(int i=1;i<=n;i++){
		if(n%i==0){
			System.out.print(i + " ");
			sum+=i;
			count++;
			}
		}
	System.out.println("\nSum of Factors is: " + sum);
	System.out.println("Number of Factors is : " + count);
	}
}
			
		