package base;

public class StringMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	     String str = "  Java Programming  ";

	        System.out.println("Original String: '" + str + "'");
	        System.out.println("Trimmed: '" + str.trim() + "'");
	        System.out.println("Lowercase: " + str.toLowerCase());
	        System.out.println("Uppercase: " + str.toUpperCase());
	        System.out.println("Length: " + str.length());
	        System.out.println("Character at index 5: " + str.charAt(5));
	        System.out.println("Substring (5 to 15): " + str.substring(5, 15));
	        System.out.println("Replace 'Java' with 'Python': " + str.replace("Java", "Python"));
	        System.out.println("Starts with '  Java': " + str.startsWith("  Java"));
	        System.out.println("Ends with 'ing  ': " + str.endsWith("ing  "));
	        System.out.println("Contains 'gram': " + str.contains("gram"));
	    }
	}

