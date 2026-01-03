import java.util.Scanner;
	public class Digit1{
	public static void main(String[] args){
	String str;
	int even=0,odd=0,zero=0;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a Number : ");
	str=sc.next();

	for(int i=0;i<str.length();i++)
	{
	  int digit=str.charAt(i)-'0';
	  if(digit==0)
	  zero++;
	  else if(digit%2==0)
	  even++;
	  else
	  odd++;
	}
	  System.out.println("no.of Even digits in a given number is : " + even + "\nno.of Odd digits in a given number is : " + odd );
          System.out.println("no.of Zero digits in  a given number is : "  + zero);
	}
}