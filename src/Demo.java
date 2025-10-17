public class Demo {
    public static void main(String[] args) {
        StudentPortalFacade portal = new StudentPortalFacade();

        Student aliya = new Student("Aliya", 1, 45, 20);
        Course mathCourse = new CertificateDecorator(
                new MentorSupportDecorator(new MathCourse())
        );
        portal.enrollInCourse(aliya, mathCourse);
        portal.startLearning(aliya);
        portal.completeCourse(aliya);

        Student dias = new Student("Dias", 2, 60, 80);
        Course programmingCourse = new GamificationDecorator(
                new CertificateDecorator(new ProgrammingCourse()));
        portal.enrollInCourse(dias, programmingCourse);
        portal.startLearning(dias);
        portal.completeCourse(dias);

        Student mira = new Student("Mira", 3, 50, 75);
        Course prog = new CertificateDecorator(new ProgrammingCourse());
        portal.enrollInCourse(mira, prog);
        portal.startLearning(mira);
        portal.completeCourse(mira);
    }
}