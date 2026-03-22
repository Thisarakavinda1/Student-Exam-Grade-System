// Factory class to create Grade objects
public class GradeFactory {

    // Returns grade object based on marks
    public static Grade getGrade(double marks) {

        if (marks >= 75)
            return new GradeA();
        else if (marks >= 65)
            return new GradeB();
        else if (marks >= 50)
            return new GradeC();
        else
            return new Fail();
    }
}
