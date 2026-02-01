package week1.day2;

import java.util.Scanner;

public class MondayTask {

	public static void main(String[] args) {
		// Write a Java Programm to find the second smallest of the given number
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter num1 :");
		int n1= scan.nextInt();
		System.out.println("Enter num2 :");
		int n2= scan.nextInt();
		System.out.println("Enter num3 :");
		int n3= scan.nextInt();
		
		if(n1>n2 && n1<n3 || n1<n2&&n1>n3 )
		{
			System.out.println("second smallest is " + n1);
		}
		
		else if(n2>n1 && n2<n3 || n2<n1&&n2>n3) {
			System.out.println("second smallest is " + n2);
			
		}
		
		else if(n3>n1 && n3<n2 || n3<n1&&n3>n2) {
			System.out.println("second smallest is " + n3);
		{
			
		}
		
		

		}}}
