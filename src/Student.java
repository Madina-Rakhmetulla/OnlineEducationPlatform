public class Student {
    private final String name;
    private final int year;
    private int mathSkill;
    private int codingSkill;
    private boolean passedMathProExam = false;
    private int experiencePoints = 0;
    private boolean hasRecommendation = false;

    public Student(String name, int year, int mathSkill, int codingSkill) {
        this.name = name;
        this.year = year;
        this.mathSkill = mathSkill;
        this.codingSkill = codingSkill;

        if (year >= 2) {
            this.passedMathProExam = true;
        }
    }

    public String getName() { return name; }
    public int getYear() { return year; }
    public boolean hasPassedMathProExam() { return passedMathProExam; }
    public int getExperiencePoints() { return experiencePoints; }
    public boolean hasRecommendation() { return hasRecommendation; }

    public void passMathProExam() { passedMathProExam = true; }
    public void addExperience(int points) { experiencePoints += points; }
    public void addRecommendation() { hasRecommendation = true; }

    public int getMathSkill() { return mathSkill; }
    public int getCodingSkill() { return codingSkill; }
}