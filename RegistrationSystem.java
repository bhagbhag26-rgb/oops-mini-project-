import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class RegistrationSystem {
    private final List<Course> courses = new ArrayList<>();
    private final Student student;

    public RegistrationSystem(Student student) {
        this.student = student;
        loadSampleCourses();
    }

    private void loadSampleCourses() {
        courses.add(new Course("OOP101", "Object Oriented Programming",
                DayOfWeek.MONDAY, LocalTime.of(9, 0), LocalTime.of(10, 0), null));
        courses.add(new Course("DSA201", "Data Structures",
                DayOfWeek.MONDAY, LocalTime.of(10, 0), LocalTime.of(11, 0), "OOP101"));
        courses.add(new Course("DBMS202", "Database Management",
                DayOfWeek.TUESDAY, LocalTime.of(9, 0), LocalTime.of(10, 0), "DSA201"));
        courses.add(new Course("JAVA203", "Advanced Java",
                DayOfWeek.MONDAY, LocalTime.of(9, 30), LocalTime.of(10, 30), "OOP101"));
        courses.add(new Course("MATH105", "Discrete Mathematics",
                DayOfWeek.WEDNESDAY, LocalTime.of(11, 0), LocalTime.of(12, 0), null));
    }

    public List<Course> getCourses() { return courses; }

    public Course findCourse(String code) {
        for (Course course : courses) {
            if (course.getCode().equalsIgnoreCase(code)) return course;
        }
        return null;
    }

    public void enroll(String courseCode)
            throws ScheduleConflictException, PrerequisiteMissingException {
        Course requested = findCourse(courseCode);
        if (requested == null) {
            throw new IllegalArgumentException("Course code not found.");
        }

        if (requested.getPrerequisiteCode() != null &&
                !student.hasCompleted(requested.getPrerequisiteCode())) {
            throw new PrerequisiteMissingException(
                    "Complete " + requested.getPrerequisiteCode() +
                    " before enrolling in " + requested.getCode() + ".");
        }

        for (Course enrolled : student.getEnrolledCourses()) {
            if (enrolled.getCode().equalsIgnoreCase(requested.getCode())) {
                throw new IllegalArgumentException("You are already enrolled in this course.");
            }
            if (requested.overlaps(enrolled)) {
                throw new ScheduleConflictException(
                        requested.getCode() + " clashes with " + enrolled.getCode() +
                        " on " + requested.getDay() + " (" +
                        requested.getStartTime() + "-" + requested.getEndTime() + ").");
            }
        }
        student.addCourse(requested);
    }

    public void completeCourse(String courseCode) {
        Course course = findCourse(courseCode);
        if (course == null) throw new IllegalArgumentException("Course code not found.");
        if (!student.getEnrolledCourses().contains(course)) {
            throw new IllegalArgumentException("Enroll in the course before marking it completed.");
        }
        student.markCompleted(course.getCode());
        student.getEnrolledCourses().remove(course);
    }
}
