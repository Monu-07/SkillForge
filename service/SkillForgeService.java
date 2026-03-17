package skillforge.service;

import skillforge.model.*;
import skillforge.dsa.*;

public class SkillForgeService {

    private final LearnerBST learnerBST = new LearnerBST();
    private final SkillForgeMap<String, Learner> learnerMap = new SkillForgeMap<>();
    private final SkillForgeMap<String, Course> courseMap = new SkillForgeMap<>();
    private final SkillForgeMap<String, Assessment> assessmentMap = new SkillForgeMap<>();
    private final SkillForgeMap<String, Certificate> certificateMap = new SkillForgeMap<>();
    private final AttemptLinkedList attemptList = new AttemptLinkedList();
    private final SimpleStack<String> undoStack = new SimpleStack<>();
    private final SimpleStack<String> sessionStack = new SimpleStack<>();
    private final TicketQueue ticketQueue = new TicketQueue();
    private final MentorCircularQueue mentorQueue = new MentorCircularQueue(10);
    private final MaxHeap<SupportTicket> ticketHeap = new MaxHeap<>(50);
    private final MaxHeap<Learner> topLearnersHeap = new MaxHeap<>(100);

    private int lCount = 100, cCount = 10, aCount = 10, atCount = 1000, tCount = 5000, certCount = 9000;

    public SkillForgeService() {
        seedData();
    }

    private void seedData() {
        addCourse("C001", "Java Fundamentals", "Programming", 8, new String[]{"Intro to Java", "OOP", "Java Certified"});
        addCourse("C002", "Data Structures", "CS Core", 10, new String[]{"Arrays", "Trees", "Algorithm Specialist"});
        addCourse("C003", "Web Development", "Web", 12, new String[]{"HTML/CSS", "JavaScript", "Full Stack"});
        addCourse("C004", "Machine Learning", "AI/ML", 14, new String[]{"Python ML", "Deep Learning", "ML Engineer"});
        addCourse("C005", "Cybersecurity", "Security", 10, new String[]{"Network Security", "Ethical Hacking"});

        addAssessment("A001", "C001", "Java Basics Quiz", 60.0);
        addAssessment("A002", "C001", "OOP Final Exam", 70.0);
        addAssessment("A003", "C002", "DSA Midterm", 65.0);
        addAssessment("A004", "C002", "Algorithms Final", 75.0);
        addAssessment("A005", "C003", "Web Dev Project", 60.0);

        addLearner("L001", "Solomon Emmanuel", "emmanuel@email.com", 92.5, "C002");
        addLearner("L002", "Seetha Ram", "seetharam@email.com", 78.3, "C001");
        addLearner("L003", "Siddhu Kumar", "siddhu@email.com", 85.0, "C003");
        addLearner("L004", "Sai Sarvan", "sai@email.com", 61.2, "C004");
        addLearner("L005", "Veera Babu", "veera@email.com", 95.8, "C002");
        addLearner("L006", "Tarak Pavan Tej", "tarak@email.com", 70.0, "C001");

        recordAttempt("AT1001", "L001", "A003", 88.0, "15-01-2026");
        recordAttempt("AT1002", "L001", "A004", 91.0, "10-02-2026");
        recordAttempt("AT1003", "L002", "A001", 72.0, "16-01-2026");
        recordAttempt("AT1004", "L003", "A005", 80.0, "25-01-2026");
        recordAttempt("AT1005", "L004", "A001", 45.0, "01-02-2026");

        raiseTicket("TK5001", "L004", "Cannot access course materials", 3);
        raiseTicket("TK5002", "L002", "Video playback issue", 2);
        raiseTicket("TK5003", "L001", "Assessment submission error", 4);

        mentorQueue.add("Prof.A Anjana Mam");
        mentorQueue.add("Ms. Manasa Mam");
        mentorQueue.add("Ms. Smitha Mam");
        mentorQueue.add("Ms. Rose Rani Mam");

        issueCertificate("CERT9001", "L001", "C001", "30-01-2026", 92.5);
        issueCertificate("CERT9002", "L005", "C002", "14-02-2026", 95.8);

        sessionStack.push("Dashboard");
        sessionStack.push("My Courses");
        sessionStack.push("DSA Course");
    }

    // ---------- LEARNER ----------
    public String addLearner(String id, String name, String email, double score, String courseId) {
        if (id == null || id.isBlank()) id = "L" + (++lCount);
        Learner l = new Learner(id, name, email, score, courseId);
        learnerBST.insert(l);
        learnerMap.put(id, l);
        topLearnersHeap.insert(l, score);
        return id;
    }

    public Learner findLearner(String id) { return learnerMap.get(id); }

    public void displayAllById() {
        System.out.println("  Learners sorted by ID:");
        learnerBST.displaySortedById();
    }

    public void displayAllByScore() {
        System.out.println("  Learners sorted by score:");
        Learner[] sorted = LearnerBST.sortByScore(learnerBST.getAllLearners());
        for (int i = 0; i < sorted.length; i++)
            if (sorted[i] != null) System.out.println("  " + (i + 1) + ". " + sorted[i]);
    }

    public boolean removeLearner(String id) {
        if (learnerBST.delete(id)) { learnerMap.remove(id); return true; }
        return false;
    }

    // ---------- COURSE ----------
    public String addCourse(String id, String title, String category, int weeks, String[] path) {
        if (id == null || id.isBlank()) id = "C" + (++cCount);
        courseMap.put(id, new Course(id, title, category, weeks, path));
        return id;
    }

    public Course findCourse(String id) { return courseMap.get(id); }
    public void displayAllCourses() { courseMap.displayAll(); }

    // ---------- ASSESSMENT ----------
    public String addAssessment(String id, String courseId, String title, double passing) {
        if (id == null || id.isBlank()) id = "A" + (++aCount);
        assessmentMap.put(id, new Assessment(id, courseId, title, passing));
        return id;
    }

    public Assessment findAssessment(String id) { return assessmentMap.get(id); }
    public void displayAllAssessments() { assessmentMap.displayAll(); }

    // ---------- ATTEMPTS ----------
    public String recordAttempt(String id, String learnerId, String assessId, double score, String date) {
        if (id == null || id.isBlank()) id = "AT" + (++atCount);
        attemptList.addAttempt(new AttemptNode(id, learnerId, assessId, score, date));
        return id;
    }

    public void displayAllAttempts() { attemptList.displayAll(); }
    public void displayAttemptsByLearner(String id) { attemptList.displayByLearner(id); }
    public void displayAttemptsByAssessment(String id) { attemptList.displayByAssessment(id); }

    public void pushUndo(String action) {
        undoStack.push(action);
        System.out.println("  Action saved: " + action);
    }

    public void undoLast() {
        String a = undoStack.pop();
        System.out.println(a != null ? "  Undone: " + a : "  Nothing to undo.");
    }

    public void displayUndoStack() { undoStack.display(); }

    // ---------- SESSION ----------
    public void navigateTo(String page) { sessionStack.push(page); System.out.println("  Navigated to: " + page); }

    public void navigateBack() {
        String from = sessionStack.pop();
        if (from == null) { System.out.println("  No history."); return; }
        System.out.println("  Back from: " + from + " | Now at: " + (sessionStack.peek() != null ? sessionStack.peek() : "Start"));
    }

    public void displaySessionHistory() { sessionStack.display(); }

    // ---------- SUPPORT TICKETS ----------
    public String raiseTicket(String id, String learnerId, String issue, int priority) {
        if (id == null || id.isBlank()) id = "TK" + (++tCount);
        SupportTicket t = new SupportTicket(id, learnerId, issue, priority);
        ticketQueue.enqueue(t);
        ticketHeap.insert(t, priority);
        return id;
    }

    public void processNextTicket() {
        SupportTicket t = ticketQueue.dequeue();
        if (t == null) return;
        t.setStatus("RESOLVED");
        System.out.println("  Processed: " + t);
        String mentor = mentorQueue.assignNext();
        if (mentor != null) {
            System.out.println("  Assigned to: " + mentor);
            mentorQueue.returnMentor(mentor);
        }
    }

    public void displayTicketQueue() { ticketQueue.display(); }
    public void displayUrgentTickets() { ticketHeap.display(); }

    // ---------- MENTOR ----------
    public void addMentor(String name) { mentorQueue.add(name); }
    public void displayMentors() { mentorQueue.display(); }

    public void assignMentor() {
        String m = mentorQueue.assignNext();
        if (m != null) {
            System.out.println("  Assigned: " + m);
            mentorQueue.returnMentor(m);
        }
    }

    // ---------- CERTIFICATES ----------
    public String issueCertificate(String id, String learnerId, String courseId, String date, double score) {
        if (id == null || id.isBlank()) id = "CERT" + (++certCount);
        certificateMap.put(id, new Certificate(id, learnerId, courseId, date, score));
        return id;
    }

    public Certificate findCertificate(String id) { return certificateMap.get(id); }
    public void displayAllCertificates() { certificateMap.displayAll(); }

    // ---------- ANALYTICS ----------
    public void displayTopLearners() { topLearnersHeap.display(); }
}
