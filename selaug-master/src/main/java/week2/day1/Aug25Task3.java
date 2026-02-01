package week2.day1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Aug25Task3 {

	public static void main(String[] args) {
		
		Scanner scan= new Scanner(System.in);
		System.out.println("Enter a string");
		String text = scan.nextLine();
		
		System.out.println(text);
		
		char array[]= text.toCharArray();
		int size= array.length;
		int count;
		
		
		
			
	List<Character> test= new ArrayList<Character>();
	
	
	for(char eachchar:array)
	{
		test.add(eachchar);
	}
	
	
	System.out.println(test);
	

	
	//Collections.sort(test);
	//System.out.println(test);
		
	


	

}
}
