package controller;

import java.util.Scanner;

import serviceimpl.ServicecmsImpl;
import services.Servicescms;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Servicescms service = new ServicecmsImpl();
		int choice;
		do {
			System.out.println("\n-----------Course Management System----------");
			System.out.println("1.Add Course");
			System.out.println("2.Display Course");
			System.out.println("3.Add Faculty");
			System.out.println("4.Display Faculty");
			System.out.println("5.Add Batch");
			System.out.println("6.Display Batch");
			System.out.println("7.Add Student");
			System.out.println("8.Display Student");
			System.out.println("9.Update Details");
			System.out.println("5.Exit");

			System.out.println("Enter your choice:-");
			choice = sc.nextInt();
			switch (choice) {
			case 1:
				service.addCourse();
				break;

			case 2:
				service.DisplayCourse();
				break;

			case 3:
				service.addFaculty();
				break;

			case 4:
				service.DisplayFaculty();
				break;
			case 5:
				service.addBatch();
				break;
			case 6:
				service.DisplayBatch();
				break;
				
			case 7:
				service.addStudent();
				break;
				
			case 8:
				service.DisplayStudent();
				break;
				
			case 9:
				service.UpdateStudent();
				break;

			}

		} while (choice != 0);

	}
}
