package week2.class2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ip");
		try {
		int i =sc.nextInt();
		int j = sc.nextInt();
		
		System.out.println(i/j);
		throw (new ArrayIndexOutOfBoundsException());
		}catch (ArithmeticException e) {
		System.out.println("Should not enter zero");
		}
		finally {
			System.out.println("Allways runnable");
		}
	}
}