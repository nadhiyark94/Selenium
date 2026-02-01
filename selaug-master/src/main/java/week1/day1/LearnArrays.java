package week1.day1;

import java.util.Scanner;

public class LearnArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String  mobileModal[] = new String[3];
		Scanner scr = new Scanner(System.in);
		int size = mobileModal.length;
		for(int i=0; i<size; i++) {
			mobileModal[i]=scr.next();
		}
		for(int i=0; i<size; i++) {
			System.out.println(mobileModal[i]);
		}
		}
	}
	


