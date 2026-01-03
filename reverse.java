import java.util.Scanner;
	public class reverse{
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
	  System.out.println("Reverse of a given number is : " + rev);
	  
	}
}