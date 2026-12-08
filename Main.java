import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("       COURSE REGISTRATION & CLASH DETECTOR");
        System.out.println("==============================================");

        System.out.print("Enter student ID: ");
        String id = scanner.nextLine().trim();
        if (id.isEmpty()) id = "STU001";

        System.out.print("Enter student name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) name = "Student";

        Student student = new Student(id, name);
        RegistrationSystem system = new RegistrationSystem(student);

        boolean running = true;
        while (running) {
            showMenu(student);
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1: showCourses(system); break;
                case 2: enrollCourse(system); break;
                case 3: showEnrolled(student); break;
                case 4: completeCourse(system); break;
                case 5: showCompleted(student); break;
                case 6:
                    System.out.println("Thank you for using the registration system!");
                    running = false;
                    break;
                default: System.out.println("Invalid choice. Select 1 to 6.");
            }
        }
        scanner.close();
    }

    private static void showMenu(Student student) {
        System.out.println("\\n--------------- MAIN MENU ---------------");
        System.out.println("Student: " + student.getName() + " (" + student.getStudentId() + ")");
        System.out.println("1. View Available Courses");
        System.out.println("2. Enroll in a Course");
        System.out.println("3. View Enrolled Courses");
        System.out.println("4. Mark an Enrolled Course as Completed");
        System.out.println("5. View Completed Courses");
        System.out.println("6. Exit");
        System.out.println("-----------------------------------------");
    }

    private static void showCourses(RegistrationSystem system) {
        System.out.println("\\nAVAILABLE COURSES");
        System.out.println("--------------------------------------------------------------------------------");
        for (Course course : system.getCourses()) System.out.println(course);
    }

    private static void enrollCourse(RegistrationSystem system) {
        System.out.print("Enter course code to enroll: ");
        String code = scanner.nextLine().trim();
        try {
            system.enroll(code);
            System.out.println("SUCCESS: Enrollment completed!");
        } catch (ScheduleConflictException e) {
            System.out.println("SCHEDULE CONFLICT: " + e.getMessage());
        } catch (PrerequisiteMissingException e) {
            System.out.println("PREREQUISITE MISSING: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("REGISTRATION ERROR: " + e.getMessage());
        }
    }

    private static void showEnrolled(Student student) {
        System.out.println("\\nENROLLED COURSES");
        if (student.getEnrolledCourses().isEmpty()) {
            System.out.println("No courses enrolled yet.");
            return;
        }
        for (Course course : student.getEnrolledCourses()) System.out.println(course);
    }

    private static void completeCourse(RegistrationSystem system) {
        System.out.print("Enter enrolled course code to mark completed: ");
        String code = scanner.nextLine().trim();
        try {
            system.completeCourse(code);
            System.out.println("Course marked as completed. Its prerequisite is now satisfied.");
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    private static void showCompleted(Student student) {
        System.out.println("\\nCOMPLETED COURSES");
        if (student.getCompletedCourseCodes().isEmpty()) {
            System.out.println("No completed courses yet.");
            return;
        }
        for (String code : student.getCompletedCourseCodes()) System.out.println(code);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("Enter a valid number.");
            }
        }
    }
}
