package week1.day2;

import java.util.Scanner;

public class OccuranceOfEachChar1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub



		Scanner scan= new Scanner(System.in);
		System.out.println("Enter a string");

		String givenstring =scan.nextLine();

		System.out.println(givenstring);
		int count=0, len=0;
		do {

			char letters[] = givenstring.toCharArray();
			len =letters.length; 
			count =0;

			for(int i=0; i<len;i++)
			{
				// use ASCII codes for searching.
				if((letters[0]==letters[i]) && ((letters[0]>=65 && letters[0]<=91)
						|| (letters[0]>=97 && letters[0]<=123)))
				{
					count=count+1;

				}

			}
			if(count!=0)
			{
				// print all the repeated characters.
				System.out.println(letters[0]+" "+count+" Times");
			}

			givenstring=givenstring.replace(""+letters[0],"");

		}
		while(len!=1);

	}

}
