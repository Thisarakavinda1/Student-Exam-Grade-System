import java.util.Scanner;

// Main application class
public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("====================================");
        System.out.println("       Student Results System          ");
        System.out.println("====================================");

        // Student name input
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        // Number of subjects
        System.out.print("Enter number of subjects: ");
        int subjects = sc.nextInt();

        double total = 0;

        // Arrays to store marks and grades
        double[] marksArray = new double[subjects];
        String[] gradeArray = new String[subjects];

        // Input marks
        for (int i = 0; i < subjects; i++) {

            double mark;

            while (true) {
                System.out.print("Enter marks for Subject " + (i + 1) + ": ");

                if (sc.hasNextDouble()) {
                    mark = sc.nextDouble();

                    if (mark >= 0 && mark <= 100)
                        break;
                } else {
                    sc.next();
                }

                System.out.println("Invalid marks! Try again.");
            }

            // Store mark
            marksArray[i] = mark;

            // Get grade from factory
            Grade g = GradeFactory.getGrade(mark);
            gradeArray[i] = g.getGradeName();

            total += mark;
        }

        // Print table
        System.out.println("\n========== Subject Results ==========");
        System.out.println("Student Name:"+ name);
        System.out.println("--------------------------------------");
        System.out.println("Subject\t\tMarks\t\tGrade");
      
        for (int i = 0; i < subjects; i++) {
            System.out.println(
                (i + 1) + "\t\t" +
                marksArray[i] + "\t\t" +
                gradeArray[i]
            );
        }

        double average = total / subjects;

        // Show final result using Singleton
        ResultManager manager = ResultManager.getInstance();
        manager.showFinalResult(average);

        sc.close();
    }
}
