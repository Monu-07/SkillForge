package skillforge.model;

public class Assessment {
    private String assessmentId;
    private String courseId;
    private String title;
    private double passingScore;

    public Assessment(String assessmentId, String courseId, String title, double passingScore) {
        this.assessmentId = assessmentId;
        this.courseId = courseId;
        this.title = title;
        this.passingScore = passingScore;
    }

    public String getAssessmentId() { return assessmentId; }
    public String getCourseId() { return courseId; }
    public String getTitle() { return title; }
    public double getPassingScore() { return passingScore; }

    @Override
    public String toString() {
        return "ID: " + assessmentId + " | Course: " + courseId
                + " | Title: " + title + " | Passing Score: " + passingScore + "%";
    }
}
