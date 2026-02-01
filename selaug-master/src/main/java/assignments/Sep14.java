package assignments;

import java.util.Scanner;

public class Sep14 {
	public static void main(String[] args) {
	System.out.println("Enter the Number:");
	Scanner scan = new Scanner(System.in);
	int n = scan.nextInt();
	int sum=0;
	
	for(int i=0;i<n;i++)
	{
		if(i%3==0 || i%5==0)
		{
			System.out.println(i);
					
			sum=sum+i;
		}
	
	}
	System.out.println(sum);
		
	
	
	}
	

}
