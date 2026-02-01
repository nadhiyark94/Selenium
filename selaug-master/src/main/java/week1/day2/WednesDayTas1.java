package week1.day2;

import java.util.Scanner;

public class WednesDayTas1 {

	public static void main(String[] args) {
		// Write a java program to findout the laegest of the 3 given numbers

		Scanner scan = new Scanner(System.in);

		System.out.println("ENter num1");

		int num1= scan.nextInt();
		System.out.println("ENter num2");

		int num2= scan.nextInt();
		System.out.println("ENter num3");

		int num3= scan.nextInt();
		
		if(num1>num2 && num1>num3)
		{
			System.out.println("Largest num is "+ num1);
		}
		else if(num2>num1 && num2>num3)
		{
			System.out.println("Largest num is "+ num2);
		}
		
		else if(num3>num1 && num3>num2)
		{
			System.out.println("Largest num is "+ num3);
		}



	}

}
