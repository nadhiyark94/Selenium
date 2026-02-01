package assignments;

import java.util.Scanner;

public class Oct7Task1 {

	public static void main(String[] args) {
		// wap to print only number from the given string
		// i/p: Hello 1 World 2 welcome 3
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter a string");
		String str = scan.nextLine();
		//System.out.println(str);
		
		char[] charArray = str.toCharArray();
		//System.out.println(charArray);
		int length = charArray.length;
		//System.out.println(length);
		
		
		for(int i=0; i<length;i++)
		{
			
			
		if((int)charArray[i]>=48 && (int)charArray[i]<=57 )
		{
			System.out.println(charArray[i]);
		}
		

	}
		
	

}
}
