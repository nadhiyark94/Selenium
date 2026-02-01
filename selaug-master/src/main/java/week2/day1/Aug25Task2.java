package week2.day1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Aug25Task2 {

	public static void main(String[] args) {
		
		Scanner scan= new Scanner(System.in);
		System.out.println("Enter a string");
		String input = scan.nextLine();
		
		System.out.println(input);
		
		String text=input.toUpperCase();
		
		char array[]= text.toCharArray();
	
		
		
			
	List<Character> test= new ArrayList<Character>();
	
	for(char eachchar:array)
	{
		test.add(eachchar);
	}
	
	// Printing characters in the ArrayList
	System.out.println(test);
	
	// Printing Characters in the sorted order
	
	Collections.sort(test);
	System.out.println(test);
	
	//Printing the characters in the reverse sorted order
	
	Collections.reverse(test);
	
	
	System.out.println(test);


	

}
}
