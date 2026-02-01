package week1.day1;

import java.util.Scanner;

public class HomeWork2 {

	public static void main(String[] args) {
		// Write a program tp print prime numbers from 1 to 20
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter number 1");
		
		int number1 = scan.nextInt();

		System.out.println("Enter number 2");
		
		int number2 = scan.nextInt();
		int count=0;
		
		for( int i=number1; i<=number2; i++)
		{
		 count=0;
		
			for(int j=1; j<=i; j++)
			{
			 if(i%j==0)
			 {
				 count++;
			 }
			}

	
		if(count==2)
		{
			System.out.println(i);
		}
			}
}
}
