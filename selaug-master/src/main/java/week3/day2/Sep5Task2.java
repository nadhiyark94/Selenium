package week3.day2;

import java.util.Scanner;

public class Sep5Task2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter a year");
		int leapyear = scan.nextInt();

		if((leapyear%4==0) && (leapyear%100 !=0)|| (leapyear%400 ==0))
				{
			System.out.println("Leap yeAR");
				}

		else
		{
			System.out.println("not a leap year");

		}
	}

}
