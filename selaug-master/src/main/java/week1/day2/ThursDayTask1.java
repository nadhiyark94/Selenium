package week1.day2;

import java.util.Scanner;

public class ThursDayTask1 {

	public static void main(String[] args) {
		// wap to reverse the given number
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n= scan.nextInt();
		int reverse =0;
		
		
		
		while(n!=0)
			
		{
		
			 reverse= reverse*10+n%10;
			n=n/10;
		}

		System.out.println("Reverse of the number is "+reverse);
	}

}
