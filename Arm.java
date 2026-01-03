import java.util.Scanner;
	public class Arm{
	public static void main(String[] args){
	String str;
	int res=0;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a Number : ");
	str=sc.next();

        int n=str.length();

	for(int i=0;i<str.length();i++)
	{
	  int digit=str.charAt(i)-'0';
	  
	  res+=Math.pow(digit,n);
	}

	  int num=Integer.parseInt(str);
	  if(res==num)
	  System.out.println("It is a Armstrong Number!");
	  else
	  System.out.println("It is not a Armstrong Number!");

	}
}