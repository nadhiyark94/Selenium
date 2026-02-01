package week2.day1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;



public class Collections2 {
	// Create  a new class with main method and that should have all ur mobilephone
	//findout count of mobile
	//print the lease but one mobile name
	//and print all the phone in the AsCii order
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<String> mobilephones =new ArrayList<String>();
		mobilephones.add("Reliance");
		mobilephones.add("Karbon");
		mobilephones.add("MI");
		mobilephones.add("honor");
		
		System.out.println(mobilephones);
		
		/*for(String eachmobile : mobilephones) {
		System.out.println(eachmobile);
		}*/
		
		int count =mobilephones.size();
		System.out.println(count);
		
		String lastmobilephone = mobilephones.get(count-2);
		System.out.println(lastmobilephone);
		
	
		
		 Collections.sort(mobilephones);
		System.out.println(mobilephones);
		
		
		

	}

}
