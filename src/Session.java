import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Session {
/*
    Class Session : collect array of enrolled course in current session
    and method that manipulate that array
*/
    private List<Course> enrolledCourse = new ArrayList<>();

    // select course from given parameter Course list
    public void selectCourseToEnroll(List<Course> matchingList){
        Scanner scanner = new Scanner(System.in);

        Main.separateDashLine();
        System.out.println("> Select from matching list");
        Main.separateDashLine();
        for(int i = 0 ; i < matchingList.size() ; i++){
            String result = String.format("%d) %s",i+1, matchingList.get(i).getCourseName());
            System.out.println(result);
        }

        // back to main menu
        System.out.println((matchingList.size()+1)+") Go to main menu");

        System.out.print("Please select: ");
        int option = scanner.nextInt();

        if(option > 0 && option <= matchingList.size()){
            boolean isEnrolled = false;
            Course selectedCourse = matchingList.get(option-1);

            // Checking if user already enrolled this course
            for(Course course:this.enrolledCourse){
                if(course.getCourseName().equals(selectedCourse.getCourseName())){
                   isEnrolled = true;
                   break;
                }
            }

            // if already enrolled , just show the message
            if(isEnrolled){
                System.out.println("You've already enrolled this course");
            }else{
                // if not enrolled yet , call function enrolling course
                this.enrolledCourse.add(selectedCourse);
                System.out.println("You have enrolled in the course "+selectedCourse.getCourseName()+"!");
            }
        }

    }

    // course withdraw method
    public void selectCourseToWithdraw(){
        if(this.enrolledCourse.isEmpty()){
            System.out.println("You don’t have any courses enrolled.");
        }else{
            Scanner scanner = new Scanner(System.in);

            Main.separateDashLine();
            System.out.println("Please choose a course to withdraw:");
            Main.separateDashLine();
            for(int i = 0 ; i < this.enrolledCourse.size() ; i ++){
                enrolledCourse.get(i).displayCourse(i+1);
            }
            System.out.println(String.format("\t%d) Go to main menu" , this.enrolledCourse.size()+1));
            System.out.print("Please select: ");
            int selectedOption = scanner.nextInt();

            if(selectedOption <= this.enrolledCourse.size() && selectedOption > 0){
                System.out.println("You have withdrawn from "+this.enrolledCourse.get(selectedOption-1).getCourseName()+" !");
                this.enrolledCourse.remove(selectedOption-1);
            }

        }
    }

    // display course in enrolled course array
    public void showEnrolledCourse(){
        if(this.enrolledCourse.isEmpty()){
            System.out.println("You don’t have any courses enrolled.");
        }else{
            Main.separateDashLine();
            System.out.println("You have enrolled into the following course(s):");
            Main.separateDashLine();
            for(int i = 0 ; i < this.enrolledCourse.size() ; i ++){
                enrolledCourse.get(i).displayCourse(i+1);
            }
        }
    }
}
