package week2.day2;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Aug26Task1 {
	
	// Create a class implements set
	//1) ADdd multiple mobiles and confirm dups are not added
	//Pick the first mobile/item which purchased// for 2nd qn go for Linked Hashset and List
	
	public void multileMobiles()
	{
		Set<String> multileMobiles= new <String> HashSet();
		multileMobiles.add("Reliance");
		multileMobiles.add("Nokia");
		multileMobiles.add("MI");
		multileMobiles.add("Honor");
		System.out.println(multileMobiles);
		
	}
	
	public void multileMobilesDups()
	{
		Set<String> multileMobiles= new <String> HashSet();
		multileMobiles.add("Reliance");
		multileMobiles.add("Nokia");
		multileMobiles.add("MI");
		multileMobiles.add("Honor");
		multileMobiles.add("Nokia");
		System.out.println(multileMobiles);
		
	}
	public void pickFirstMobile()
	{
		
		Set<String> multileMobiles= new <String> HashSet();
		multileMobiles.add("Reliance");
		multileMobiles.add("Nokia");
		multileMobiles.add("MI");
		multileMobiles.add("Honor");
		multileMobiles.add("Moto");
		System.out.println(multileMobiles);
		
		List<String> lsd = new ArrayList<String>();
		
		lsd.addAll(multileMobiles);
		String firstmobile = lsd.get(0);
		System.out.println(firstmobile);
		
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Aug26Task1 task = new Aug26Task1();
	//	task.multileMobiles();
		//task.multileMobilesDups();
		task. pickFirstMobile();
		
		
		

		
	}

}
