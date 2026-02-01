package week2.day1;

public class MobilePhone extends TeleCom implements MobilePhoneDesign {
	String front;
	
	public void dailler()
	{
		System.out.println("Make a voice call");
	}

	
	public void sendMsg ()
	{
		System.out.println("send a text msg");
	}
	
	public void voiceCall() {
		System.out.println("Do voice msgs");
	}
	
	public void takePics() {
		System.out.println("Take photos");
	}
	
	public void takePics(String front) {
		System.out.println("Take photos");
	}
	
	public void connectLine()
	{
		System.out.println("Wireless");
	}


	@Override
	public void wifiSupport() {
		// TODO Auto-generated method stub
		System.out.println("Wifi Support is available for ur mobile");
	}


	@Override
	public void sim() {
		// TODO Auto-generated method stub
		System.out.println("We can inser SIM in the mobile");
		
	}

}
