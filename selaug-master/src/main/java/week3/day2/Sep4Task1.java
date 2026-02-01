package week3.day2;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Sep4Task1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a= {13,65,15,67,88,65,13,99,67,13,65,87,13};

		for(int i=0; i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{

				if( a[i]==a[j])

					System.out.println(a[i]);


			}
		}
		

		Set <Integer> dupnumbers = new HashSet<Integer>();
		for(int i=0; i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{

				if( a[i]==a[j])

					dupnumbers.add(a[i]);


			}
		}
		System.out.println(dupnumbers);
		
	}

}
