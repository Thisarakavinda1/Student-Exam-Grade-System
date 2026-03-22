// Singleton class managing result processing
public class ResultManager {

    // Single instance
    private static ResultManager instance;

    private ResultManager() {}

    public static ResultManager getInstance() {
        if (instance == null)
            instance = new ResultManager();
        return instance;
    }

    public void showFinalResult( double average) {
        Grade finalGrade = GradeFactory.getGrade(average);

        System.out.println("\n===== Final Result =====");
        System.out.println("Average Marks: " + average);
        System.out.println("Final Grade  : " + finalGrade.getGradeName());
    }
}

