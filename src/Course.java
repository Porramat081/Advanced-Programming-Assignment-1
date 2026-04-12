import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Course {
/*
    Class Course : collect detail of course data and method manipulating those details
*/
    private String courseName;
    private int capacity;
    private String year;
    private String deliveryMode;
    private String dayOfLecture;
    private String dateOfLecture;
    private double durationOfLecture;

    public Course(String courseName, int capacity, String year, String deliveryMode, String dayOfLecture, String dateOfLecture, double durationOfLecture) {
        this.courseName = courseName;
        this.capacity = capacity;
        this.year = year;
        this.deliveryMode = deliveryMode;
        this.dayOfLecture = dayOfLecture;
        this.dateOfLecture = dateOfLecture;
        this.durationOfLecture = durationOfLecture;
    }

    public String getCourseName(){
        return this.courseName;
    }

    // Generating course duration
    public String generateCourseTime(){
        double hoursToAdd = this.durationOfLecture;

        // Using time formatter to create readable time string
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("H:mm");
        DateTimeFormatter outFormatter = DateTimeFormatter.ofPattern("HH:mm");

        LocalTime time = LocalTime.parse(this.dateOfLecture,inputFormatter);

        long totalMinutes = (long)(hoursToAdd * 60);
        LocalTime newTime = time.plusMinutes(totalMinutes);

        return String.format("%s %s-%s",this.dayOfLecture.substring(0,3),time.format(outFormatter),newTime.format(outFormatter));
    }

    // Displaying course's detail in terminal
    public void displayCourse(int index){
        String result = String.format("\t%d) %-30s \t %-20s \t %-20s" , index , this.courseName , this.deliveryMode ,this.generateCourseTime());
        System.out.println(result);
    }
}
