public class ProgrammingCourse implements Course {
    @Override
    public void deliverContent(Student student) {
        System.out.println("Teaching Programming concepts...");
    }

    @Override
    public String getBaseCourseName() {
        return "Programming";
    }
}