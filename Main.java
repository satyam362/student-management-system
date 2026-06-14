import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        StudentDAO dao = new StudentDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                sc.nextLine();
                System.out.print("Name: "); String name = sc.nextLine();
                System.out.print("Age: "); int age = sc.nextInt();
                sc.nextLine();
                System.out.print("Email: "); String email = sc.nextLine();
                System.out.print("Course: "); String course = sc.nextLine();
                dao.addStudent(new Student(name, age, email, course));
            } else if (choice == 2) {
                dao.viewStudents();
            } else if (choice == 3) {
                System.out.print("Student ID: "); int id = sc.nextInt();
                sc.nextLine();
                System.out.print("New Course: "); String course = sc.nextLine();
                dao.updateStudent(id, course);
            } else if (choice == 4) {
                System.out.print("Student ID: "); int id = sc.nextInt();
                dao.deleteStudent(id);
            } else {
                break;
            }
        }
        System.out.println("Goodbye!");
    }
}