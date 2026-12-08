import java.io.Serializable;
import java.time.DayOfWeek;
import java.time.LocalTime;

public class Course implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String code;
    private final String title;
    private final DayOfWeek day;
    private final LocalTime startTime;
    private final LocalTime endTime;
    private final String prerequisiteCode;

    public Course(String code, String title, DayOfWeek day,
                  LocalTime startTime, LocalTime endTime, String prerequisiteCode) {
        this.code = code;
        this.title = title;
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
        this.prerequisiteCode = prerequisiteCode;
    }

    public String getCode() { return code; }
    public String getTitle() { return title; }
    public DayOfWeek getDay() { return day; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }
    public String getPrerequisiteCode() { return prerequisiteCode; }

    public boolean overlaps(Course other) {
        return day == other.day &&
               startTime.isBefore(other.endTime) &&
               other.startTime.isBefore(endTime);
    }

    @Override
    public String toString() {
        String prerequisite = prerequisiteCode == null ? "None" : prerequisiteCode;
        return String.format("%-9s | %-24s | %-9s | %s-%s | Prerequisite: %s",
                code, title, day, startTime, endTime, prerequisite);
    }
}
