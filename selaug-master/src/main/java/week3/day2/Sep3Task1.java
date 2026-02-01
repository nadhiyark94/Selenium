package week3.day2;

import java.util.Scanner;

public class Sep3Task1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scan= new Scanner(System.in);
		System.out.println("Enter num1");
		int num1= scan.nextInt();

		System.out.println("Enter num2");
		int num2= scan.nextInt();
		int reminder;
		int result=0;
		int n;

		for(int i=num1; i<=num2; i++)
		{
			n=i;
			while(n!=0)
			{
				reminder = n%10;
				result= result+reminder*reminder*reminder;
				n=n/10;

			}

			if(result==i)
			{
				System.out.println(i);
			}
			result=0;
		}

	}

}
