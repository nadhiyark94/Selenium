package week2.day2;

import java.util.Scanner;

public class Aug29Task1 {
	
	
	public void arithmaticOperation(int number1,int number2,String operation )
	{
		int result=0;
		switch(operation)
		{
		case "Add":
			result =(number1+number2);
			break;
		case "Subtract":
			result =(number1-number2);
			break;
		case "Multipy":
			result =(number1*number2);
			break;
		case "Divide":
			result =(number1/number2);
			break;
			default:
				System.out.println("Invalid operation");
							
		
		}
		System.out.println(result);
		
	}
		
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter number1");
		int number1 = scan.nextInt();
		System.out.println("Enter number2");
		int number2 = scan.nextInt();
		System.out.println("Enter the operation as Add/ Subtract/Multipy/Divide ");
		String operation = scan.next();
		
		Aug29Task1 obj = new Aug29Task1();
		obj.arithmaticOperation(number1,number2,operation );
	}
	}


