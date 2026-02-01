package week1.day2;
import java.util.Scanner;

public class PrimeNumber {

	

	

		public static void main(String[] args) {
			Scanner scan = new Scanner(System.in);
			int n1 = scan.nextInt();
			int n2 = scan.nextInt();
			int count = 0;
			for(int i = n1; i<=n2 ; i++) {
				count = 0;
				for (int j = 1; j <= i; j++) {
					if(i%j==0) {
						count++;
					}
				}if (count==2) {
					System.out.println(i);
				}

	}

		}}
