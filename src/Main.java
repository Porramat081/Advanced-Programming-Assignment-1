// Student ID : S4144787
// Porramat Thaepngoen
// Last edited : wk 7

import java.io.FileNotFoundException;

// Program Entry Point
public class Main {
    public static void main(String[] args)  {
        try {
            // create main menu object
            Menu menu = new Menu("course.csv");
            System.out.println("\nWelcome to MyTimetable!");

            // starting menu
            menu.startMenu();

            // catching file not found error
        }catch (FileNotFoundException e) {
            e.printStackTrace();
            // catching other error
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // public method for displaying separated dash line
    public static void separateDashLine(){
        System.out.println("-".repeat(100));
    }
}
