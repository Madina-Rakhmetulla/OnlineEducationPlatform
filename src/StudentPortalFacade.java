import java.util.HashMap;
import java.util.Map;

public class StudentPortalFacade {
    private final Map<Student, Course> enrolled = new HashMap<>();

    public void enrollInCourse(Student student, Course course) {
        if (!isAllowed(student, course)) {
            System.out.println(student.getName() + " (" + student.getYear() + " year) cannot enroll in this course.");
            return;
        }
        enrolled.put(student, course);
        System.out.println(student.getName() + " enrolled successfully!");
    }

    public void startLearning(Student student) {
        Course c = enrolled.get(student);
        if (c == null) {
            System.out.println(student.getName() + " has no enrolled course.");
            return;
        }
        System.out.println(student.getName() + " started learning:");
        c.deliverContent(student);
    }

    public void completeCourse(Student student) {
        System.out.println(student.getName() + " completed the course!");
        System.out.println("Total experience: " + student.getExperiencePoints());
        if (student.hasRecommendation()) {
            System.out.println("Mentor recommendation received!");
        }
        if (student.hasPassedMathProExam()) {
            System.out.println("Math ProExam passed — Programming course unlocked!");
        }
        System.out.println();
    }

    private boolean isAllowed(Student student, Course course) {
        String base = course.getBaseCourseName();

        if (student.getYear() == 1) {
            if (!base.equals("Math")) return false;
            return student.getMathSkill() >= 40;
        }

        if (student.getYear() == 2 || student.getYear() == 3) {
            if (!base.equals("Programming")) return false;
            if (student.getCodingSkill() < 50) return false;
            return student.hasPassedMathProExam();
        }

        return false;
    }
}