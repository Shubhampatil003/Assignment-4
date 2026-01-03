import java.util.Scanner;
	public class Digit{
	public static void main(String[] args){
	String str;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the Number : ");
	str=sc.next();
	
	for(int i=0;i<str.length();i++)
	{
	  System.out.println("Digit at " + (i + 1) +" place is: " + str.charAt(i));
	}
     }
}