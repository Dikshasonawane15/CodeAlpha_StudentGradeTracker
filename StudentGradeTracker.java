
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    String name;
    ArrayList<Double> marks;

    Student(String name, ArrayList<Double> marks) {
        this.name = name;
        this.marks = marks;
    }

    double getAverage() {
        double total = 0;
        for (double mark : marks) {
            total += mark;
        }
        return total / marks.size();
    }

    double getHighest() {
        double highest = marks.get(0);
        for (double mark : marks) {
            if (mark > highest) {
                highest = mark;
            }
        }
        return highest;
    }

    double getLowest() {
        double lowest = marks.get(0);
        for (double mark : marks) {
            if (mark < lowest) {
                lowest = mark;
            }
        }
        return lowest;
    }

    String getGrade() {
        double avg = getAverage();

        if (avg >= 90) return "A+";
        else if (avg >= 80) return "A";
        else if (avg >= 70) return "B";
        else if (avg >= 60) return "C";
        else if (avg >= 50) return "D";
        else return "Fail";
    }

    void display() {
        System.out.println("\n-------------------------");
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.printf("Average: %.2f%n", getAverage());
        System.out.println("Highest: " + getHighest());
        System.out.println("Lowest: " + getLowest());
        System.out.println("Grade: " + getGrade());
        System.out.println("-------------------------");
    }
}

public class StudentGradeTracker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Class Summary");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                sc.next();
                System.out.print("Enter choice: ");
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine().trim();

                    if (name.isEmpty()) {
                        System.out.println("Name cannot be empty.");
                        break;
                    }

                    System.out.print("Enter number of subjects: ");
                    int n = sc.nextInt();

                    if (n <= 0) {
                        System.out.println("Invalid subject count.");
                        break;
                    }

                    ArrayList<Double> marks = new ArrayList<>();

                    for (int i = 1; i <= n; i++) {
                        double mark;

                        do {
                            System.out.print("Enter marks for subject " + i + ": ");

                            while (!sc.hasNextDouble()) {
                                System.out.println("Enter a valid number.");
                                sc.next();
                                System.out.print("Enter marks: ");
                            }

                            mark = sc.nextDouble();

                            if (mark < 0 || mark > 100) {
                                System.out.println("Marks must be between 0 and 100.");
                            }

                        } while (mark < 0 || mark > 100);

                        marks.add(mark);
                    }

                    sc.nextLine();
                    students.add(new Student(name, marks));

                    System.out.println("Student added successfully!");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {
                        for (Student s : students) {
                            s.display();
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter student name: ");
                    String search = sc.nextLine();

                    boolean found = false;

                    for (Student s : students) {
                        if (s.name.equalsIgnoreCase(search)) {
                            s.display();
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No student records found.");
                    } else {
                        double total = 0;
                        Student topper = students.get(0);

                        for (Student s : students) {
                            total += s.getAverage();

                            if (s.getAverage() > topper.getAverage()) {
                                topper = s;
                            }
                        }

                        System.out.println("\n===== CLASS SUMMARY =====");
                        System.out.println("Total Students: " + students.size());
                        System.out.printf("Class Average: %.2f%n",
                                total / students.size());
                        System.out.println("Topper: " + topper.name);
                        System.out.printf("Topper Average: %.2f%n",
                                topper.getAverage());
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
