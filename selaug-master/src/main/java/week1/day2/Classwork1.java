package week1.day2;

import java.util.Scanner;

public class Classwork1 {

	public static void main(String[] args) {
		
		// Findout occurance of given character 'a' in the string
		//to read characters dyanamicllay
		//scan.next().charAt(0);

		System.out.println("Enter a string ");
		Scanner scan= new Scanner(System.in);
		String input =scan.nextLine();

		char[] array =input.toCharArray();
		System.out.println(array);
		int count=0;

		for(char a: array)
		{

			if(a=='a'||a=='A')
			{
				count=count+1;
			}
		}


		System.out.println(count);
	}


}





