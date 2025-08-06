package base;

public class BetwiseDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 public static void main(String[] args) {
		        int a = 5;  // 0101
		        int b = 3;  // 0011

		        System.out.println("a & b = " + (a & b));   // 0101 & 0011 = 0001 -> 1
		        System.out.println("a | b = " + (a | b));   // 0101 | 0011 = 0111 -> 7
		        System.out.println("a ^ b = " + (a ^ b));   // 0101 ^ 0011 = 0110 -> 6
		        System.out.println("~a = " + (~a));         // ~0101 = 1010 -> -6 (2's complement)
		    }
		}

