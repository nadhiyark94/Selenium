package week1.day1;

import java.util.Scanner;

public class Mobile {
	
	public void sendMsg(int number)
	{
		System.out.println(number  + "Good Morning");
		
	}


public static void main(String args[])

{
	
	Mobile a = new Mobile();
	System.out.println("Enter size of array:");
	
	
	Scanner scan = new Scanner(System.in);
	int n= scan.nextInt();
	
	int mobilenumber[]= new int[n];
	System.out.println("Enter Mobile numbers into the array:");
	
	for(int i=0; i<n; i++)
	{
		 mobilenumber[i]= scan.nextInt();
	}
	for(int i=0; i<n; i++) {
		System.out.println(mobilenumber[i]);
	}
	for(int eachmobile:mobilenumber) {
		a.sendMsg( eachmobile);
		
	}
	
	
	
	
		
		
	
	
	

}
}



