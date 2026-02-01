package week1.day2;

import java.util.Scanner;

public class ClassWork3 {

	public static void main(String[] args) {
		// In  the given string, change the odd index character into uppercase

		System.out.println("Enter a string ");
		Scanner scan= new Scanner(System.in);
		
		String name = scan.next();
	
		
		char arr[]=name.toCharArray();
		
		/*for(int i=0;i<name.length();i=i+2)
		{		
			
		    
		    arr[i]=Character.toUpperCase(arr[i]);
		}
		
		String str = new String(arr);
		System.out.println(str);*/
		
		for(int i=0;i<name.length();i++)
		{
			if(i%2!=0)
			{
				if(name.charAt(i)>='a' && name.charAt(i)<='z')
				{
					name=name.replace(name.charAt(i), (char)(name.charAt(i)-32));
				}
			}
		}
		
		System.out.println(name);
		
		
		}
	}
	


