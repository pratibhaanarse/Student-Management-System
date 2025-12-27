package com.StudentManagementSystem;

import java.util.ArrayList;
import java.util.Scanner;

public class SMS {
	
	public static class studmgtsystem{
		private ArrayList<Student> students=new ArrayList<Student>();
		
		public void addstudent(Student s) {
			students.add(s);
			System.out.println("student added successfully");
		}
		
		public void viewstudent() {
			
			if(students.isEmpty()) {
				System.out.println("student not found");
				
			}
			else {
				for(Student s:students) {
					System.out.println(s);
					
				}
				
			}
				
		}
		public void searchstudent(int id) {
			for(Student s:students) {
				if(s.getId()==id) {
					System.out.println("Student found"+s);
					
					
				}
				else {
					System.out.println("student not found");
				}
			}
			
		}
		
		public void deletestudent(int id) {
			for(Student s:students) {
				if(s.getId()==id) {
					students.remove(s);
					System.out.println("student deleted successfully");
					
				}
				
			}
			System.out.println("student not found");
		}
		
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		studmgtsystem sms=new studmgtsystem();
		
		int choice;
		
		do {
			System.out.println("\n----Student Management system----");
			System.out.println("1.Add student:");
			System.out.println("2.veiw student:");
			System.out.println("3.search student:");
			System.out.println("4.delete student:");
			System.out.println("Exit");
			System.out.println("Enter your choice:");
			
			choice=sc.nextInt();
			
			switch (choice) {
			case 1:	
				System.out.println("Enter student id:");
				int id=sc.nextInt();
				System.out.println("Enter student name:");
				String name=sc.nextLine();
				System.out.println("Enter course name:");
				String course=sc.nextLine();
				
				Student s=new Student(id, name, course);
				sms.addstudent(s);
				break;
				
			case 2:
				sms.viewstudent();
				break;
			case 3:
				System.out.println("Enter id to serach student:");
				sms.searchstudent(sc.nextInt());
				break;
			case 4:
				System.out.println("Enter id to delete student:");
				sms.deletestudent(sc.nextInt());
			case 5:
				System.out.println("Exiting..Thank you!");
				
			default:
				System.out.println("Invalid choice");
				
				
			}
		}while(choice!=5);
		
		
		sc.close();
		
	}
	

	

}
