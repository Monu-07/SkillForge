package skillforge.model;

public class SupportTicket {
    private String ticketId;
    private String learnerId;
    private String issue;
    private int priority;
    private String status;

    public SupportTicket(String ticketId, String learnerId, String issue, int priority) {
        this.ticketId = ticketId;
        this.learnerId = learnerId;
        this.issue = issue;
        this.priority = priority;
        this.status = "OPEN";
    }

    public String getTicketId() { return ticketId; }
    public String getLearnerId() { return learnerId; }
    public String getIssue() { return issue; }
    public int getPriority() { return priority; }
    public String getStatus() { return status; }
    public void setStatus(String s) { this.status = s; }

    public String getPriorityLabel() {
        switch (priority) {
            case 1: return "LOW";
            case 2: return "MEDIUM";
            case 3: return "HIGH";
            case 4: return "CRITICAL";
            default: return "UNKNOWN";
        }
    }

    @Override
    public String toString() {
        return "TicketID: " + ticketId + " | Learner: " + learnerId
                + " | Priority: " + getPriorityLabel() + " | Status: " + status + " | Issue: " + issue;
    }
}
