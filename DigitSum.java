import java.util.Scanner;
	public class Digit1{
	public static void main(String[] args){
	String str;
	int sum=0;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a Number : ");
	str=sc.next();

	for(int i=0;i<str.length();i++)
	{
	  int digit=str.charAt(i)-'0';
	  sum+=digit;
	}
          System.out.println("Sum of digits in a given number is : "  + sum);
	}
}