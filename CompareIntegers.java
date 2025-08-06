package base;

import java.util.Scanner;

public class CompareIntegers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("Enter the fisrt number: ");
		int a = scanner.nextInt();
		
		System.out.print("Enter the second number: ");
		int b = scanner.nextInt();
		
		if (a>b) {
			System.out.println(a + "is greater then" + b);
		}else if (a<b) {
			System.out.println(b + "is greater then" + a);
			
		}else {
			System.out.println("Both numbers are equal");
		}
		scanner.close();
		

	}

}
