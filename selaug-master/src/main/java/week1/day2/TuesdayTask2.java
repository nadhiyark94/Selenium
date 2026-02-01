package week1.day2;

import java.util.Scanner;

public class TuesdayTask2 {

	public static void main(String[] args) {
		//Write a simpale java program to check whether the given number is an palindrome or not
	
	Scanner scan = new Scanner(System.in);
	
	System.out.println("Enter a number");
	
	
	int n= scan.nextInt();
	int reverse=0;
	
	int temp =n;
	
	while(n!=0) {
		
		reverse= reverse*10+ n%10;
		n=n/10;
				
	}
	System.out.println("Reverse of a number is" +reverse);
	
	
	
	if(temp==reverse)
	{
		System.out.println(temp +" is a palindrome");
	}
		else
		{
			System.out.println(temp +" is not a palindrome");
		}
	}

}
