import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static StudentManagementSystem sms = new StudentManagementSystem();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. Edit Student");
            System.out.println("3. Remove Student");
            System.out.println("4. Search Student");
            System.out.println("5. Display All Students");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": addStudent(); break;
                case "2": editStudent(); break;
                case "3": removeStudent(); break;
                case "4": searchStudent(); break;
                case "5": displayAll(); break;
                case "6": System.exit(0);
                default: System.out.println("Invalid option.");
            }
        }
    }

    private static void addStudent() {
        System.out.print("Roll Number: ");
        int roll = readInt();
        if (sms.searchStudent(roll) != null) {
            System.out.println("Roll number already exists.");
            return;
        }
        System.out.print("Name: "); String name = readNonEmpty();
        System.out.print("Grade: "); String grade = readNonEmpty();
        System.out.print("Email: "); String email = readNonEmpty();

        if (sms.addStudent(new Student(name, roll, grade, email)))
            System.out.println("Added successfully.");
        else System.out.println("Failed to add.");
    }

    private static void editStudent() {
        System.out.print("Enter roll number to edit: ");
        int roll = readInt();
        Student s = sms.searchStudent(roll);
        if (s == null) { System.out.println("Not found."); return; }

        System.out.print("New Name (current: " + s.getName() + "): ");
        String name = sc.nextLine().trim();
        if (!name.isEmpty()) s.setName(name);

        System.out.print("New Grade (current: " + s.getGrade() + "): ");
        String grade = sc.nextLine().trim();
        if (!grade.isEmpty()) s.setGrade(grade);

        System.out.print("New Email (current: " + s.getEmail() + "): ");
        String email = sc.nextLine().trim();
        if (!email.isEmpty()) s.setEmail(email);

        sms.addStudent(s); // overwrite
        System.out.println("Updated successfully.");
    }

    private static void removeStudent() {
        System.out.print("Enter roll number to remove: ");
        int roll = readInt();
        if (sms.removeStudent(roll)) System.out.println("Removed.");
        else System.out.println("Not found.");
    }

    private static void searchStudent() {
        System.out.print("Enter roll number to search: ");
        int roll = readInt();
        Student s = sms.searchStudent(roll);
        if (s != null) System.out.println(s);
        else System.out.println("Not found.");
    }

    private static void displayAll() {
        System.out.printf("%-5s %-20s %-6s %-25s\n", "Roll", "Name", "Grade", "Email");
        for (Student s : sms.getAllStudents()) System.out.println(s);
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (Exception e) {
                System.out.print("Enter a valid integer: ");
            }
        }
    }

    private static String readNonEmpty() {
        while (true) {
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.print("Cannot be empty. Try again: ");
        }
    }
}
