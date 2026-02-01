package week1.day2;

import java.util.Scanner;

public class ClassWork2 {

	public static void main(String[] args) {
		// Given string name list ="Sarath,Gopi,Babu", print the name starts with 'S' and contains 'a'

		
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the string ");
		String namelist=scan.nextLine();
		
		String[] data = namelist.split(",");
				
		for(int i=0; i<data.length;i++)
		{
		
		if(data[i].startsWith("s") && data[i].contains("a"))
		{
			System.out.println(data[i]);
		}
		}

		
	 
		
		
		

}}
