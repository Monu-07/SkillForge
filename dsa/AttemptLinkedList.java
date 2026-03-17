package skillforge.dsa;

import skillforge.model.AttemptNode;

public class AttemptLinkedList {

    private AttemptNode head;
    private int size;

    public void addAttempt(AttemptNode attempt) {
        attempt.next = head;
        head = attempt;
        size++;
    }

    public void displayAll() {
        if (head == null) { System.out.println("  No attempts recorded."); return; }
        AttemptNode curr = head;
        while (curr != null) {
            System.out.println("  " + curr);
            curr = curr.next;
        }
    }

    public void displayByLearner(String learnerId) {
        AttemptNode curr = head;
        boolean found = false;
        while (curr != null) {
            if (curr.learnerId.equals(learnerId)) {
                System.out.println("  " + curr);
                found = true;
            }
            curr = curr.next;
        }
        if (!found) System.out.println("  No attempts found for learner: " + learnerId);
    }

    public void displayByAssessment(String assessmentId) {
        AttemptNode curr = head;
        int total = 0, passed = 0;
        boolean found = false;
        while (curr != null) {
            if (curr.assessmentId.equals(assessmentId)) {
                System.out.println("  " + curr);
                found = true;
                total++;
                if (curr.passed) passed++;
            }
            curr = curr.next;
        }
        if (!found) System.out.println("  No attempts found for assessment: " + assessmentId);
        else System.out.printf("  Pass rate: %d/%d (%.1f%%)%n", passed, total,
                total > 0 ? (double) passed / total * 100 : 0);
    }

    public boolean delete(String attemptId) {
        if (head == null) return false;
        if (head.attemptId.equals(attemptId)) { head = head.next; size--; return true; }
        AttemptNode curr = head;
        while (curr.next != null) {
            if (curr.next.attemptId.equals(attemptId)) {
                curr.next = curr.next.next;
                size--;
                return true;
            }
            curr = curr.next;
        }
        return false;
    }

    public int getSize() { return size; }
}
