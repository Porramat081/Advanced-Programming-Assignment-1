import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class Menu {

    private List<Course> courses = new ArrayList<>();
    private Session session = new Session();

    public Menu(String pathFile) throws FileNotFoundException {
        File fileObj = new File(pathFile);
        Scanner reader = new Scanner(fileObj);
        int count = 1;
        while(reader.hasNextLine()){
            String data = reader.nextLine().trim();
            if(count != 1){
                String[] parts = data.split(",");

                int capacity = parts[1].equals("n/a") ? -1 : Integer.parseInt(parts[1]);
                double duration = Double.parseDouble(parts[6]);

                Course course = new Course(parts[0] ,capacity , parts[2] , parts[3] , parts[4] , parts[5], duration);

                courses.add(course);
            }
            count += 1;
        }
        reader.close();

    }

    public void startMenu(){
        Scanner scanner = new Scanner(System.in);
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
            session.selectCourseToEnroll(matchingList);
        }else{
            System.out.println("Searching course not found");
        }

    }
}
