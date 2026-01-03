import java.util.Scanner;
	public class DigitCount{
	public static void main(String[] args){
	String str;
	int count=0;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a Number : ");
	str=sc.next();

	for(int i=0;i<str.length();i++)
	{
	  count++;
	}
	 System.out.println("no.of digits in a given number is : " + count);
	}
}