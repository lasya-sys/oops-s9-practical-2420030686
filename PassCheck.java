package base;

public class PassCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	    int theoryMarks = 45;
        int practicalMarks = 40;

        if (theoryMarks >= 35 && practicalMarks >= 35) {
            System.out.println("Student passed both theory and practical exams.");
        } else {
            System.out.println("Student did not pass both exams.");
        }
    }
}
