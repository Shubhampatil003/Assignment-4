import java.util.Scanner;
	public class Linear{
	public static void main(String[] args){
	int n;
	int i;
	System.out.println("Enter number of Elements:");
        Scanner sc=new Scanner(System.in);
	n=sc.nextInt();
	int[] a=new int[n];
	
	for(i=0;i<n;i++)
	{
	  a[i]=sc.nextInt();
	}
	System.out.println("Enter element for search : ");
	int key = sc.nextInt();

	boolean flag= true;
	
	for(i=0; i<a.length; i++){
	
		if(key == a[i]){
			flag = false;
			break;	
		}
	}
	if(flag)
		System.out.println("NOT FOUND !!");
	else
		System.out.println("FOUND AT " + i + " index !");
		
		}
}		