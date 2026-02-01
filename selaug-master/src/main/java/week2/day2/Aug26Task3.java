package week2.day2;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Aug26Task3 {
			// Validate credit card number
			//AdharCard
			//Company Password
			//Company mailiD
			//Email ID
			
	public void validateCreditCard()
	{
		String cardnumber = "4893 7709 0054 7746";
		String  pat ="\\d{4}\\s{1}\\d{4}\\s{1}\\d{4}\\s{1}\\d{4}";
		Pattern p=Pattern.compile(pat);
		Matcher m=p.matcher(cardnumber);
		System.out.println(m.matches());
		
		
	}
	public void adharCard()
	{
		String adhar = "8557 5648 5034";
		String  pat ="\\d{4}\\s{1}\\d{4}\\s{1}\\d{4}";
		Pattern p=Pattern.compile(pat);
		Matcher m=p.matcher(adhar);
		System.out.println(m.matches());
				
	}
	
	public void companyPassword()
	{
		String password= "Sriram6@1994";
		//String pat = "[a-z A-Z]{6}\\d{1}\\W{1}\\d{4}";
		String pat = "[a-z A-Z]{6}\\d{1}.\\d{4}";
		
		
		Pattern p=Pattern.compile(pat);
		Matcher m= p.matcher(password);
		System.out.println(m.matches());
		
	}
	
	public void companyMailID() {
		String compmaild = "nadhiya.kumaraswamy@capgemini.com";
		String pat ="[a-z]{3,}\\W{1}[a-z]{3,}\\W{1}[a-z]{9}\\W{1}[a-z]{3}";
		Pattern p= Pattern.compile(pat);
		Matcher m= p.matcher(compmaild)	;
	System.out.println(m.matches());
		
	}
	
	public void eMailID() {
		String mail = "nadhiya@gmail.com";
		String pat ="[a-z]{1,}\\W{1}[a-z]{5}\\W{1}[a-z]{3}";
		Pattern p = Pattern.compile(pat);
		Matcher m= p.matcher(mail);
		System.out.println(m.matches());
	}


	public static void main(String[] args) {
		Aug26Task3 obj1 = new Aug26Task3();
		obj1.validateCreditCard();
		Aug26Task3 obj2 = new Aug26Task3();
		obj2.adharCard();
		Aug26Task3 obj3 = new Aug26Task3();
		obj3.companyPassword();
		Aug26Task3 obj4 = new Aug26Task3();
		obj4.companyMailID();
		Aug26Task3 obj5 = new Aug26Task3();
		obj5.eMailID();
		
	}

}
