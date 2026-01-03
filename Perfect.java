import java.util.Scanner;
	public class Perfect{
	public static void main(String[] args){
	int n;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter A Number :");
	n=sc.nextInt();
        int temp=n;
	int sum=0;

	
	for(int i=1;i<n;i++){
		if(n%i==0)
		sum+=i;
		}
	if(sum==temp)
	System.out.println("Perfect Number !");
	else
	System.out.println("Not A Perfect Number !");
	}
}
		