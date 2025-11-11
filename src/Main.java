import database.RunSQLFile;
import java.util.Scanner;
import services.BookService;
import services.IssuedBookService;
import services.StudentService;

public class Main {
    public static void main(String[] args) {
        RunSQLFile.main(null); // create database if not exists

        Scanner sc = new Scanner(System.in);
        BookService bookService = new BookService();
        StudentService studentService = new StudentService();
        IssuedBookService issueService = new IssuedBookService();

        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. List Books");
            System.out.println("3. Add Student");
            System.out.println("4. List Students");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. List Issued Books");
            System.out.println("8. Student Borrow History");
            System.out.println("9. Exit");
            System.out.print("Choose: ");
            int ch = Integer.parseInt(sc.nextLine());

            switch (ch) {
                case 1 -> {
                    System.out.print("Title: "); String t = sc.nextLine();
                    System.out.print("Author: "); String a = sc.nextLine();
                    System.out.print("ISBN: "); String i = sc.nextLine();
                    System.out.print("Category: "); String c = sc.nextLine();
                    bookService.addBook(t, a, i, c);
                }
                case 2 -> bookService.listBooks();
                case 3 -> {
                    System.out.print("Name: "); String n = sc.nextLine();
                    System.out.print("Email: "); String e = sc.nextLine();
                    System.out.print("Password: "); String p = sc.nextLine();
                    studentService.addStudent(n, e, p);
                }
                case 4 -> studentService.listStudents();
                case 5 -> {
                    System.out.print("Book ID: "); int bid = Integer.parseInt(sc.nextLine());
                    System.out.print("Student ID: "); int sid = Integer.parseInt(sc.nextLine());
                    System.out.print("Days to borrow: "); int days = Integer.parseInt(sc.nextLine());
                    issueService.issueBook(bid, sid, days);
                }
                case 6 -> {
                    System.out.print("Book ID to return: "); int id = Integer.parseInt(sc.nextLine());
                    issueService.returnBook(id);
                }
                case 7 -> issueService.listIssued();
                case 8 -> {
                    System.out.print("Student ID: "); int sid = Integer.parseInt(sc.nextLine());
                    issueService.studentHistory(sid);
                }
                case 9 -> {
                    System.out.println("👋 Exiting Library System. Goodbye!");
                    sc.close();
                    return;
                }
                default -> System.out.println("❌ Invalid option. Try again.");
            }
        }
    }
}
