package week1.day1;

import java.util.Scanner;

public class GreatestOfThreeNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Number1");
		int number1 = scan.nextInt();
		System.out.println("Enter Number2");
		int number2 = scan.nextInt();
		System.out.println("Enter Number3");
		int number3 = scan.nextInt();

		if(number1>number2 && number1>number3) {
			System.out.println("Number1 is greater");


		}
		else if(number2>number1 && number2>number3) {
			System.out.println("Number2 is greater");


		}
		else
		{
			System.out.println("Number3 is greater");
		}

	}}
