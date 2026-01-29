package librarymanagementsystem;

import java.util.Scanner;

public class MainApp {

	public static void main(String[] args) {
		   Scanner sc=new Scanner(System.in);

		        while(true){
		            System.out.println("\n===== Library Management System =====");
		            System.out.println("1. Add Book");
		            System.out.println("2. View Books");
		            System.out.println("3. Register Student");
		            System.out.println("4. View Students");
		            System.out.println("5. Issue Book");
		            System.out.println("6. Return Book");
		            System.out.println("7. Exit");
		            System.out.print("Choose: ");
		            int ch = sc.nextInt();

		            switch(ch){
		                case 1:
		                    System.out.print("Title: ");
		                    String t=sc.next();
		                    System.out.print("Author: ");
		                    String a=sc.next();
		                    BookDAO.addBook(t,a);
		                    break;

		                case 2:
		                    BookDAO.viewBooks();
		                    break;

		                case 3:
		                    System.out.print("Student Name: ");
		                    String n=sc.next();
		                    System.out.print("Course: ");
		                    String c=sc.next();
		                    StudentDAO.addStudent(n,c);
		                    break;

		                case 4:
		                    StudentDAO.viewStudents();
		                    break;

		                case 5:
		                    System.out.print("Book ID: ");
		                    int b=sc.nextInt();
		                    System.out.print("Student ID: ");
		                    int s=sc.nextInt();
		                    TransactionDAO.issueBook(b,s);
		                    break;

		                case 6:
		                    System.out.print("Book ID: ");
		                    int rb=sc.nextInt();
		                    TransactionDAO.returnBook(rb);
		                    break;

		                case 7:
		                    System.out.println("👋 Exiting Library System...");
		                    System.exit(0);
		            }
		        }
		    }


}
