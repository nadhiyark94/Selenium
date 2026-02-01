package week1.day1;

import java.util.Scanner;

public class LearningOnSwitch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Number1");
		int number1 = scan.nextInt();
		System.out.println("Enter Number2");
		int number2 = scan.nextInt();
		System.out.println("Enter your choice");
		int choice = scan.nextInt();
		
		switch(choice){
		case 1:
		System.out.println("Sum="+(number1+number2));
		break;
		case 2:
			System.out.println("Sub3 ="+(number1-number2));
			break;
			
		case 3:
			System.out.println("multilplicatio="+(number1*number2));
			break;
			
			default:
				System.out.println("Invalid choice");
			
			
		
		
		


		}}

}
