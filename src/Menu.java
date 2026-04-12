import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class Menu {
/*
    Class Menu : collect array of all available course in csv file
    and session object for collecting current using session data
    and method for manipulating courses array
*/
    private List<Course> courses = new ArrayList<>();
    private Session session = new Session();

    // constractor starting menu that throws Exception when file not found
    public Menu(String pathFile) throws FileNotFoundException {
        // finding absolute file path
        String exactPath = Main.class.getProtectionDomain().getCodeSource().getLocation().getPath();
        File fileObj = new File(exactPath , pathFile);

        // reading content in csv file
        Scanner reader = new Scanner(fileObj);
        int count = 1;
        while(reader.hasNextLine()){
            String data = reader.nextLine().trim();

            // skip reading the first row (csv header)
            if(count != 1){
                String[] parts = data.split(",");

                int capacity = parts[1].equals("n/a") ? -1 : Integer.parseInt(parts[1]);
                double duration = Double.parseDouble(parts[6]);

                // creating course object by data of each row in csv file
                Course course = new Course(parts[0] ,capacity , parts[2] , parts[3] , parts[4] , parts[5], duration);

                // adding new course object to courses array
                courses.add(course);
            }
            count += 1;
        }
        reader.close();

    }

    // start menu method
    public void startMenu(){
        Scanner scanner = new Scanner(System.in);
        // showing main program menu
        while(true){
            Main.separateDashLine();
            System.out.println("> Select from main menu");
            Main.separateDashLine();
            System.out.println("1) Search by keyword to enroll");
            System.out.println("2) Show my enrolled courses");
            System.out.println("3) Withdraw from a course");
            System.out.println("4) Exit");

            System.out.print("Please select : ");
            int option = scanner.nextInt();

            if(option == 4) {
                System.out.println("Exit the program , Bye");
                break;
            } else if (option == 1) this.searchCourse();
            else if(option == 2) this.session.showEnrolledCourse();
            else if (option == 3) this.session.selectCourseToWithdraw();
            else System.out.println("Invalid input please select only 1 - 4");
        }
        scanner.close();
    }

    // searching course method
    public void searchCourse(){
        Scanner scanner = new Scanner(System.in);

        System.out.print("Please provide a keyword: ");
        String keyword = scanner.nextLine().toLowerCase().trim();

        List<Course> matchingList = new ArrayList<>();

        for(Course course:this.courses){
            if(course.getCourseName().toLowerCase().contains(keyword)){
                matchingList.add(course);
            }
        }

        if(!matchingList.isEmpty()){
            this.session.selectCourseToEnroll(matchingList);
        }else{
            System.out.println("Searching course not found");
        }

    }
}
