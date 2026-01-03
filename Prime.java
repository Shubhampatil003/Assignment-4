import java.util.Scanner;
	public class Prime{
	public static void main(String[] args){
	int n;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter A Number : " );
	n=sc.nextInt();
	int flag=1;
	for(int i=1;i<=Math.sqrt(n);i++){
		if(n%i==0)
		flag=0;
		break;
	
		}
	if(flag==1)
	System.out.println("It is A prime Number !");
	else
	System.out.println("Not prime !");
	}
}