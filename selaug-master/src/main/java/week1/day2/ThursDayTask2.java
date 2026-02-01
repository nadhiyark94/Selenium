package week1.day2;

import java.util.Scanner;

public class ThursDayTask2 {

	public static void main(String[] args) {
		// Program1 : Fibonacci Series up to n number of terms
		// Program 2:  wap to print the Fibonacci series until the series reaches n

		Scanner scan = new Scanner(System.in);

		System.out.println("ENter a number");

	int n= scan.nextInt();
		int f1=0,f2=1,next=0;
		
		
		/*if(n<1)
			return;
		for( inti=1; i<=n; i++)
		{
			System.out.println(f2+"");
			 next = f1+f2;
			f1=f2;
			f2=next;


		}*/
		
		
		System.out.print( f1+" ");
		next = f1+f2;
		while(next<=n)
		{
			System.out.print(next+" ");
			next = f1+f2;
			f1=f2;
			f2=next;
			
		}
		
	}
}
