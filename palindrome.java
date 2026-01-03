import java.util.Scanner;
	public class palindrome{
	public static void main(String[] args){
	String str;
	String rev="";
	int i;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a Number : ");
	str=sc.next();
        int n=str.length();
	for(i=n-1;i>=0;i--)
	{
	  rev+=str.charAt(i);
	}
	  int result=Integer.parseInt(str);
	  int num=Integer.parseInt(rev);
	  if(num==result)
	  System.out.println("given number is a palindrome!");
       	  else
	  System.out.println("Given number is not a palindrome!");
	  
	}
}