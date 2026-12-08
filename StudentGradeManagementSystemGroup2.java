package CS155;

import java.util.Scanner;

public class StudentGradeManagementSystemGroup2 {
	
	private static final int maxStudents = 50;
	private  static String[] names = new String[maxStudents];
	private static int[] grades = new int[maxStudents];
	
	
	public static void main(String[] args) {
		int choice;
		System.out.println("Welcome to Student Grade Management System");
		do {
			printMenu();
			choice = nextInt("Enter your choice: ");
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
		System.out.println("1. Add Student 
	}
	
}
