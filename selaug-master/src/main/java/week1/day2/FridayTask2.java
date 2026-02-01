package week1.day2;

import java.util.Scanner;

public class FridayTask2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner br = new Scanner (System.in);
		System.out.println("Enter the no. of elements");

		int n = br.nextInt();
		int arr[]=new int[n];
		System.out.println("Enter the elements");
		for(int i=0;i<n;i++)
			arr[i] = br.nextInt();

		for(int i=0;i<n;i++)
		{
			for(int j=0;j<n-1;j++)
			{
				if(arr[j]>arr[j+1]){
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}System.out.println("\n Ascending  array");
		System.out.println("\n");
		for(int i=0;i<n;i++) {

		System.out.println(arr[i]);
		}

		System.out.println("\n decending  array");
		System.out.println("\n");
		for(int i=n;i>0;i--)
		{

			System.out.println(arr[i-1]);
		}

		


	}

}
