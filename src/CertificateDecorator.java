public class CertificateDecorator extends CourseDecorator {
    public CertificateDecorator(Course course) {
        super(course);
    }

    @Override
    public void deliverContent(Student student) {
        super.deliverContent(student);
        int score = (int) (Math.random() * 100);
        System.out.println("Final test score: " + score);

        if (score >= 60) {
            System.out.println("Certificate granted to " + student.getName());
            if (course instanceof MathCourse || course.toString().contains("Math")) {
                student.passMathProExam();
            }
        } else {
            System.out.println(student.getName() + " did not qualify for a certificate.");
        }
    }
}