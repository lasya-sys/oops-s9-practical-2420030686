package base;
import java.util.Scanner;


public class ReadArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];

        System.out.println("Enter 5 elements:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Entered elements:");
        for (int num : arr) {
            System.out.println(num);
        }

        sc.close();
    }
}


