package skillforge.model;

public class Learner {
    private String learnerId;
    private String name;
    private String email;
    private double skillScore;
    private String courseId;

    public Learner(String learnerId, String name, String email, double skillScore, String courseId) {
        this.learnerId = learnerId;
        this.name = name;
        this.email = email;
        this.skillScore = skillScore;
        this.courseId = courseId;
    }

    public String getLearnerId() { return learnerId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public double getSkillScore() { return skillScore; }
    public String getCourseId() { return courseId; }
    public void setSkillScore(double s) { this.skillScore = s; }
    public void setEmail(String e) { this.email = e; }

    @Override
    public String toString() {
        return "ID: " + learnerId + " | Name: " + name + " | Email: " + email
                + " | Score: " + skillScore + " | Course: " + courseId;
    }
}
