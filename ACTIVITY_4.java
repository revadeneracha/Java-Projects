package ACTIVITY_4;

public class ACTIVITY_4 {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);

	        System.out.println("Enter Roll No:");
	        int roll_no = scanner.nextInt();
	        scanner.nextLine();
	        System.out.println("Enter Name:");
	        String name = scanner.nextLine();
	        System.out.println("Enter Marks in Subject 1:");
	        int m1 = scanner.nextInt();
	        System.out.println("Enter Marks in Subject 2:");
	        int m2 = scanner.nextInt();
	        System.out.println("Enter Marks in Subject 3:");
	        int m3 = scanner.nextInt();

	   
	        Marks studentMarks = new Marks(roll_no, name, m1, m2, m3);
	        studentMarks.calculateTotal();
	        studentMarks.calculatePercentage();
	        System.out.println("\nStudent Details:");
	        studentMarks.displayDetails();
	    }
	}


