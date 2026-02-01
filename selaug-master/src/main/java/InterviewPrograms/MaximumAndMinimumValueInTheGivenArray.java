package InterviewPrograms;

import java.util.Scanner;

public class MaximumAndMinimumValueInTheGivenArray {


		public static void main(String[] args) {
			// wap for the maximum and minimum value in given int array
			
			Scanner scan = new Scanner(System.in);
			System.out.println("Enter the aray range");
			int range = scan.nextInt();

			int array[]= new int[range];
			
			for(int i=0; i<range;i++)
			{
				array[i]=scan.nextInt();
			}
			for(int i=0; i<range;i++)
			{
				System.out.println(array[i]);
			}
			
			int  max =array[0];
			for(int i=1;i<range;i++)
			{ 
				
				if(max<array[i])
				{
					max=array[i];
				}
				
			}
			System.out.println("maximum number is"+max);
			
			
			int min =array[0];
			for(int i=1;i<range;i++)
			{
				
				if(min>array[i])
				{
					min=array[i];
				}
					
			}
			System.out.println("minimum number is"+min);
				
			
			/*
			for(int i=0; i<range;i++)
			{
				for(int j=0;j<range-1;j++)
				{
					if(array[j]>array[j+1])
					{
						int temp= array[j];
						array[j]=array[j+1];
						array[j+1]=temp;
					}
				}
				
				
			}
			
			System.out.println("Minimum number is"+array[0]);
			System.out.println("Max number is"+array[range-1]);
			*/
			
		
					
		}

	}


