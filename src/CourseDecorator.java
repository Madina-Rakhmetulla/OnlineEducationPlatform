public abstract class CourseDecorator implements Course {
    protected final Course course;

    protected CourseDecorator(Course course) {
        this.course = course;
    }

    @Override
    public void deliverContent(Student student) {
        course.deliverContent(student);
    }

    @Override
    public String getBaseCourseName() {
        return course.getBaseCourseName();
    }
}