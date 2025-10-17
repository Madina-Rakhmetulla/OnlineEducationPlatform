public class MathCourse implements Course {
    @Override
    public void deliverContent(Student student) {
        System.out.println("Teaching Math fundamentals...");
    }

    @Override
    public String getBaseCourseName() {
        return "Math";
    }
}