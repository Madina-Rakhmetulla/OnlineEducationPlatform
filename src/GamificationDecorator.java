public class GamificationDecorator extends CourseDecorator {
    public GamificationDecorator(Course course) {
        super(course);
    }

    @Override
    public void deliverContent(Student student) {
        super.deliverContent(student);
        int gainedXP = (int) (Math.random() * 50 + 10);
        student.addExperience(gainedXP);
        System.out.println(student.getName() + " earned " + gainedXP + " XP points!");
    }
}