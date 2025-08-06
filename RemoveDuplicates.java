package base;
import java.util.*;



public class RemoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr = {1, 2, 2, 3, 4, 4, 5};
        Set<Integer> unique = new LinkedHashSet<>();

        for (int num : arr) {
            unique.add(num);
        }

        System.out.println("Unique elements:");
        for (int num : unique) {
            System.out.println(num);
        }
    }
}
