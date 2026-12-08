import java.util.ArrayList;
import java.util.List;

public class Student {
    private final String studentId;
    private final String name;
    private final List<Course> enrolledCourses = new ArrayList<>();
    private final List<String> completedCourseCodes = new ArrayList<>();

    public Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public List<Course> getEnrolledCourses() { return enrolledCourses; }
    public List<String> getCompletedCourseCodes() { return completedCourseCodes; }

    public boolean hasCompleted(String courseCode) {
        return completedCourseCodes.contains(courseCode);
    }

    public void markCompleted(String courseCode) {
        if (!hasCompleted(courseCode)) completedCourseCodes.add(courseCode);
    }

    public void addCourse(Course course) {
        enrolledCourses.add(course);
    }
}
