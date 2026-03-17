package skillforge.model;

public class AttemptNode {
    public String attemptId;
    public String learnerId;
    public String assessmentId;
    public double score;
    public String date;
    public boolean passed;
    public AttemptNode next;

    public AttemptNode(String attemptId, String learnerId, String assessmentId, double score, String date) {
        this.attemptId = attemptId;
        this.learnerId = learnerId;
        this.assessmentId = assessmentId;
        this.score = score;
        this.date = date;
        this.passed = score >= 60.0;
        this.next = null;
    }

    @Override
    public String toString() {
        return "AttemptID: " + attemptId + " | Learner: " + learnerId
                + " | Assessment: " + assessmentId + " | Score: " + score
                + " | Date: " + date + " | " + (passed ? "PASSED" : "FAILED");
    }
}
