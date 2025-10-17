public class MentorSupportDecorator extends CourseDecorator {
    public MentorSupportDecorator(Course course) {
        super(course);
    }

    @Override
    public void deliverContent(Student student) {
        super.deliverContent(student);
        System.out.println("Mentor provided guidance to " + student.getName() + ".");
        student.addRecommendation();
    }
}