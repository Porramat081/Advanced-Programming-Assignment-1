import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args)  {
        try {
            Menu menu = new Menu("src/course.csv");
            System.out.println("\nWelcome to MyTimetable!");
            menu.startMenu();

        }catch (FileNotFoundException e) {
            e.printStackTrace();
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void separateDashLine(){
        System.out.println("-".repeat(100));
    }
}
