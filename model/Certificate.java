package skillforge.model;

public class Certificate {
    private String certificateId;
    private String learnerId;
    private String courseId;
    private String issueDate;
    private double finalScore;

    public Certificate(String certificateId, String learnerId, String courseId, String issueDate, double finalScore) {
        this.certificateId = certificateId;
        this.learnerId = learnerId;
        this.courseId = courseId;
        this.issueDate = issueDate;
        this.finalScore = finalScore;
    }

    public String getCertificateId() { return certificateId; }
    public String getLearnerId() { return learnerId; }
    public String getCourseId() { return courseId; }
    public String getIssueDate() { return issueDate; }
    public double getFinalScore() { return finalScore; }

    @Override
    public String toString() {
        return "CertID: " + certificateId + " | Learner: " + learnerId
                + " | Course: " + courseId + " | Date: " + issueDate + " | Score: " + finalScore + "%";
    }
}
