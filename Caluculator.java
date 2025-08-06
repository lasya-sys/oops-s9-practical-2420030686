package base;

import java.util.Scanner;

public class Caluculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner input = new Scanner(System.in);
		
		System.out.print("Enter the first number: ");
		int num1 = input.nextInt();
		
		System.out.print("Enter the second number: ");
		int num2 = input.nextInt();
		
		int sum = num1 + num2;
		int difference = num1 - num2;
		int product = num1 * num2;
		
		double division = (num2 !=0)? (double) num1/ num2 : Double.NaN;
		int modulus = (num2 !=0) ? num1 % num2 :0;
		
		System.out.println("Addition: " + sum);
		System.out.println("Subtraction: " + difference);
		System.out.println("Multiplication: " + product);
		
		if(num2 !=0) {
			System.out.println("Division: " + division);
			System.out.println("Modulus: " + modulus);
		}else {
			System.out.println("Cannot divide or mod by zero.");
		}
		input.close();
		
		

	}

}
