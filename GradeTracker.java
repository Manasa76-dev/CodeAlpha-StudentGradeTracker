import java.util.ArrayList;
import java.util.Scanner;

public class GradeTracker {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Student Grade Tracker =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Calculate Statistics");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();
                    sc.nextLine();

                    students.add(new Student(name, marks));
                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students available.");
                    } else {
                        System.out.println("\n===== Student Records =====");

                        for (Student s : students) {
                            System.out.println(
                                    "Name: " + s.getName()
                                            + " | Marks: " + s.getMarks()
                                            + " | Grade: " + s.getGrade());
                        }
                    }
                    break;

                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No students available.");
                        break;
                    }

                    int total = 0;
                    int highest = students.get(0).getMarks();
                    int lowest = students.get(0).getMarks();

                    for (Student s : students) {
                        int studentMarks = s.getMarks();

                        total += studentMarks;

                        if (studentMarks > highest) {
                            highest = studentMarks;
                        }

                        if (studentMarks < lowest) {
                            lowest = studentMarks;
                        }
                    }

                    double average = (double) total / students.size();

                    System.out.println("\n===== Statistics =====");
                    System.out.printf("Average Marks: %.2f%n", average);
                    System.out.println("Highest Marks: " + highest);
                    System.out.println("Lowest Marks: " + lowest);

                    break;

                case 4:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}