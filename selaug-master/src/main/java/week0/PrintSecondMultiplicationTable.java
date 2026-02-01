package week0;

import java.util.Scanner;

public class PrintSecondMultiplicationTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scan = new Scanner(System.in);
		
		System.out.print("Enter the table number you want: ");
		int n = scan.nextInt();
		
		
		
		for (int i=1; i<=20; i++) {
			
		int a = n*i;
			
		System.out.println(n +"*"+ i+"="+(a));
		}
		

	}

}
