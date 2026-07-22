import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n========== Student Management System ==========");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();

                    students.add(new Student(id, name, department, cgpa));

                    System.out.println("\nStudent Added Successfully!");

                    break;

                case 2:

                    if (students.isEmpty()) {
                        System.out.println("\nNo Student Records Found!");
                    } else {
                        System.out.println("\n===== Student Details =====");
                        for (Student s : students) {
                            s.display();
                        }
                    }

                    break;

                case 3:

                    System.out.println("\nThank You!");
                    break;

                default:

                    System.out.println("\nInvalid Choice! Please try again.");
            }

        } while (choice != 3);

        sc.close();
    }
}
