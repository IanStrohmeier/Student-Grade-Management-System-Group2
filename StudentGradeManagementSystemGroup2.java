package CS155;

import java.util.Scanner;

public class StudentGradeManagementSystemGroup2 {
	
	private static final int maxStudents = 50;
	private  static String[] names = new String[maxStudents];
	private static int[] grades = new int[maxStudents];
	private static int numOfStudents = 0;
	static Scanner input = new Scanner(System.in);
	
	public static void main(String[] args) {
		int choice;
		System.out.println("Welcome to Student Grade Management System");
		do {
			printMenu();
			System.out.print("Enter your choice: ");
			choice = input.nextInt();
			input.nextLine();
			switch (choice) {
				case 1: 
					addStudent();
					break;
				case 2: 
					displayAll();
					break;
				case 3:
					findGrade();
					break;
				case 4: 
					classAverage();
					break;
				case 5:
					highestAndLowest();
					break;
				case 6:
					System.out.println("Goodbye");
					break;
				default:
					System.out.println("Invalid choice. Please enter a number from 1 to 6.");
			}
			System.out.println();
		} while (choice != 6);
	}

	public static void printMenu()
	{
		System.out.println("1. Add Student and Grade");
		System.out.println("2. Display All Students and Grades");
		System.out.println("3. Find a Student's Grade");
		System.out.println("4. Calculate Class Average");
		System.out.println("5. Find Highest and Lowest Grades");
		System.out.println("6. Exit");
	}
	public static void addStudent() {
		//doesn't let you add another student if the student array is full.
		if ( numOfStudents == maxStudents)
		{
			System.out.println("Class is full");
			return;
		}
		//get name
		System.out.println("Enter student name: ");
		String name = input.nextLine().trim();

		//this makes it so the name cannot be empty.
		if (name.isEmpty())
		{
			System.out.println("Name cannot be empty.");
			return;
		}
		//get the grade
		System.out.println("Enter student grade: ");
		int grade = input.nextInt();
		input.nextLine();

		// if it isn't within the 0 - 100 limit, reject it.
		if (grade < 0 || grade > 100)
		{
			System.out.println("Please enter a value between 0 and 100");
			return;
		}

		//if everything gets through, save it to the current index num and increase count by 1.
		names[numOfStudents] = name;
		grades[numOfStudents] = grade;
		numOfStudents++;
		
	}
	public static void displayAll() {
		// edge case, if there are no students say so.
		if (numOfStudents == 0)
		{
			System.out.println("There are no students in database yet.");
			return;
		}
		//Header
		System.out.println("List of Students and Grades: ");
		//loop that runs through the arrays and prints all indexes.
		for ( int i = 0; i < numOfStudents; i++)
		{
			System.out.println( names[i] + (" - ") + grades[i]);
		}		
	}
	public static void findGrade() {
		if (numOfStudents == 0) {
			System.out.println("No students in the system.");
			return;
		}
		System.out.print("Enter student name to search: ");
		String searchName = input.nextLine().trim();
		boolean found = false;
		for (int i = 0; i < numOfStudents; i++) {
			if (names[i].equalsIgnoreCase(searchName)) {
				System.out.println(names[i] + "'s grade is: " + grades[i]);
				found = true;
				break;
			}
		}
		if (!found) {
			System.out.println("Student not found.");
	}}
	public static void classAverage() {
		if (numOfStudents == 0) {
			System.out.println("No students in the system.");
			return;
		}
		int sum = 0;
		for (int i = 0; i < numOfStudents; i++) {
			sum += grades[i];
		}
		double average = (double) sum / numOfStudents;
		System.out.printf("Class Average: %.2f\n", average);
		
	} 
	public static void highestAndLowest() {

        if (numOfStudents == 0) {
            System.out.println("No students in the system.");
            return;
        }
        int highestIndex = 0;
        int lowestIndex = 0;

        for (int i = 1; i < numOfStudents; i++) {
            if (grades[i] > grades[highestIndex]) {
                highestIndex = i;
            }
            if (grades[i] < grades[lowestIndex]) {
                lowestIndex = i;
            }
        }
        System.out.println("Highest Grade: " +
                names[highestIndex] + " - " + grades[highestIndex]);
        System.out.println("Lowest Grade: " +
                names[lowestIndex] + " - " + grades[lowestIndex]);
    }
}
