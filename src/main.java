import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Login login = new Login();

        // Login
        if (!login.authenticate()) {
            System.out.println("Exiting Program...");
            return;
        }

        StudentDAO dao = new StudentDAO();

        int choice;

        do {

            System.out.println("\n====================================");
            System.out.println("   STUDENT MANAGEMENT SYSTEM");
            System.out.println("====================================");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {

                case 1:

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    System.out.print("Enter Semester: ");
                    int semester = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();

                    Student student = new Student(name, course, semester, email, phone);

                    dao.addStudent(student);

                    break;

                case 2:

                    dao.displayStudents();

                    break;

                case 3:

                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    Student s = dao.searchStudent(id);

                    if (s != null) {
                        System.out.println(s);
                    } else {
                        
                        System.out.println("Student Not Found.");
                    }

                    break;

                case 4:

                    System.out.print("Enter Student ID to Update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    Student existing = dao.searchStudent(updateId);

                    if (existing == null) {
                        System.out.println("Student Not Found.");
                        break;
                    }

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Course: ");
                    String newCourse = sc.nextLine();

                    System.out.print("Enter New Semester: ");
                    int newSemester = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter New Email: ");
                    String newEmail = sc.nextLine();

                    System.out.print("Enter New Phone: ");
                    String newPhone = sc.nextLine();

                    Student updatedStudent = new Student(
                            updateId,
                            newName,
                            newCourse,
                            newSemester,
                            newEmail,
                            newPhone
                    );

                    dao.updateStudent(updatedStudent);

                    break;

                case 5:

                    System.out.print("Enter Student ID to Delete: ");
                    int deleteId = sc.nextInt();

                    dao.deleteStudent(deleteId);

                    break;

                case 6:

                    System.out.println("Thank You for Using Student Management System.");
                    break;

                default:

                    System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 6);

        sc.close();
    }
}