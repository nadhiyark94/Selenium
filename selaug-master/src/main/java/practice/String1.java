package practice;

public class String1 {

	public static void main(java.lang.String[] args) {
		// TODO Auto-generated method stub
		
		String text = "testleaf"; //As literals
	System.out.println(text.length());

		char[] textOfChar = text.toCharArray();
		System.out.println(" using toCharArray : "+textOfChar.length);
		
		char[] another = {'t','e','s','t','l','e','a','f'};
		String newText = new String(another);//Creating object
		System.out.println(newText);
		
		System.out.println("The last character is :"+text.charAt(text.length()-1));
		
		Integer value = 10;

		System.out.println(value.toString()); 
		
		System.out.println("The first 4 character of Hexaware is : "+text.substring(0,4));
		
		String text1="i am nadhiya";
		String[] data = text1.split("");
		System.out.println("The array size is : "+data.length);
		System.out.println("The second character is : "+data[1]);



	}

}
