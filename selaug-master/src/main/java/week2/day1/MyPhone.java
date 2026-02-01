package week2.day1;

public class MyPhone {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Printing Honor properties ::");

		Honor obj = new Honor();
		obj.dailler();
		obj.sendMsg();
		obj.sendMsg("Hi");
		obj.fingerPrintUnlock();

		System.out.println("Printing MobilePhone properties ::");
		MobilePhone obj1 = new MobilePhone();
		obj1.dailler();
	
		
		
		MobilePhoneDesign obj2 = new MobilePhone (); // MobilePhoneDesign interface here
		obj2.sim(); 
		obj2.wifiSupport();
		








	}

}

