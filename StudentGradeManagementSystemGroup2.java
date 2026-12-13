package CS155;

import java.util.Scanner;

public class StudentGradeManagementSystemGroup2 {
	
	private static final int maxStudents = 50;
	private  static String[] names = new String[maxStudents];
	private static int[] grades = new int[maxStudents];
	private static int numOfStudents = 0;
	
	public static void main(String[] args) {
		int choice;
		System.out.println("Welcome to Student Grade Management System");
		do {
			printMenu();
			choice = nextInt("Enter your choice: ");
			choice = input.nextInt();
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

	static void printMenu()
	{
		System.out.println("1. Add Student and Grade");
		System.out.println("2. Display All Students and Grades");
		System.out.println("3. Find a Student's Grade");
		System.out.println("4. Claculate Class Average");
		System.out.println("5. Find Highest and Lowest Grades");
		System.out.println("6. Exit");
	}
	static void addStudent() {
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
	static void displayAll() {
		
	}
	static void findGrade() {
		
	}
	static void classAverage() {
		
	} 
	static void highestAndLowest() {
		
	}
}
