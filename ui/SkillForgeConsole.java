package skillforge.ui;

import skillforge.service.SkillForgeService;
import skillforge.model.*;
import java.util.Scanner;

public class SkillForgeConsole {

    private final SkillForgeService service = new SkillForgeService();
    private final Scanner sc = new Scanner(System.in);

    public void run() {
        printBanner();
        boolean running = true;
        while (running) {
            printMenu();
            switch (readInt("Enter choice: ")) {
                case 1 -> learnerMenu();
                case 2 -> courseMenu();
                case 3 -> assessmentMenu();
                case 4 -> supportMenu();
                case 5 -> mentorMenu();
                case 6 -> certificateMenu();
                case 7 -> analyticsMenu();
                case 0 -> { System.out.println("\n  Goodbye!"); running = false; }
                default -> System.out.println("  Invalid choice.");
            }
        }
        sc.close();
    }

    private void printMenu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("          SKILLFORGE - MAIN MENU");
        System.out.println("=".repeat(50));
        System.out.println("  1. Learner Management");
        System.out.println("  2. Course Management");
        System.out.println("  3. Assessments & Attempts");
        System.out.println("  4. Support Tickets");
        System.out.println("  5. Mentor Allocation");
        System.out.println("  6. Certificates");
        System.out.println("  7. Analytics");
        System.out.println("  0. Exit");
        System.out.println("=".repeat(50));
    }

    private void learnerMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- Learner Management --");
            System.out.println("  1. Add learner");
            System.out.println("  2. Find learner by ID");
            System.out.println("  3. Display all (sorted by ID)");
            System.out.println("  4. Display all (sorted by score)");
            System.out.println("  5. Remove learner");
            System.out.println("  0. Back");
            switch (readInt("  Choice: ")) {
                case 1 -> {
                    String name = readStr("  Name: ");
                    String email = readStr("  Email: ");
                    double score = readDouble("  Skill Score: ");
                    String course = readStr("  Course ID: ");
                    System.out.println("  Added: " + service.addLearner(null, name, email, score, course));
                }
                case 2 -> {
                    Learner l = service.findLearner(readStr("  Learner ID: "));
                    System.out.println(l != null ? "  " + l : "  Not found.");
                }
                case 3 -> service.displayAllById();
                case 4 -> service.displayAllByScore();
                case 5 -> System.out.println(service.removeLearner(readStr("  Learner ID: ")) ? "  Removed." : "  Not found.");
                case 0 -> back = true;
                default -> System.out.println("  Invalid.");
            }
        }
    }

    private void courseMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- Course Management --");
            System.out.println("  1. Add course");
            System.out.println("  2. Find course by ID");
            System.out.println("  3. Display all courses");
            System.out.println("  0. Back");
            switch (readInt("  Choice: ")) {
                case 1 -> {
                    String title = readStr("  Title: ");
                    String cat = readStr("  Category: ");
                    int weeks = readInt("  Duration (weeks): ");
                    String[] path = readStr("  Cert path (comma separated): ").split(",");
                    for (int i = 0; i < path.length; i++) path[i] = path[i].trim();
                    System.out.println("  Added: " + service.addCourse(null, title, cat, weeks, path));
                }
                case 2 -> {
                    Course c = service.findCourse(readStr("  Course ID: "));
                    System.out.println(c != null ? "  " + c : "  Not found.");
                }
                case 3 -> service.displayAllCourses();
                case 0 -> back = true;
                default -> System.out.println("  Invalid.");
            }
        }
    }

    private void assessmentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- Assessments & Attempts --");
            System.out.println("  1. Add assessment");
            System.out.println("  2. Record attempt");
            System.out.println("  3. View all attempts");
            System.out.println("  4. View attempts by learner");
            System.out.println("  5. View attempts by assessment");
            System.out.println("  6. Save action to undo stack");
            System.out.println("  7. Undo last action");
            System.out.println("  8. View undo history");
            System.out.println("  9. Navigate to page");
            System.out.println(" 10. Navigate back");
            System.out.println(" 11. View session history");
            System.out.println("  0. Back");
            switch (readInt("  Choice: ")) {
                case 1 -> {
                    String cid = readStr("  Course ID: ");
                    String title = readStr("  Title: ");
                    double pass = readDouble("  Passing score (%): ");
                    System.out.println("  Added: " + service.addAssessment(null, cid, title, pass));
                }
                case 2 -> {
                    String lid = readStr("  Learner ID: ");
                    String aid = readStr("  Assessment ID: ");
                    double score = readDouble("  Score (%): ");
                    String date = readStr("  Date (YYYY-MM-DD): ");
                    String id = service.recordAttempt(null, lid, aid, score, date);
                    System.out.println("  Attempt recorded: " + id + (score >= 60 ? " [PASSED]" : " [FAILED]"));
                }
                case 3 -> service.displayAllAttempts();
                case 4 -> service.displayAttemptsByLearner(readStr("  Learner ID: "));
                case 5 -> service.displayAttemptsByAssessment(readStr("  Assessment ID: "));
                case 6 -> service.pushUndo(readStr("  Describe action: "));
                case 7 -> service.undoLast();
                case 8 -> service.displayUndoStack();
                case 9 -> service.navigateTo(readStr("  Page name: "));
                case 10 -> service.navigateBack();
                case 11 -> service.displaySessionHistory();
                case 0 -> back = true;
                default -> System.out.println("  Invalid.");
            }
        }
    }

    private void supportMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- Support Tickets --");
            System.out.println("  1. Raise ticket");
            System.out.println("  2. Process next ticket");
            System.out.println("  3. View ticket queue");
            System.out.println("  4. View urgent tickets (by priority)");
            System.out.println("  0. Back");
            switch (readInt("  Choice: ")) {
                case 1 -> {
                    String lid = readStr("  Learner ID: ");
                    String issue = readStr("  Issue: ");
                    System.out.println("  Priority: 1=Low  2=Medium  3=High  4=Critical");
                    int pri = readInt("  Priority: ");
                    System.out.println("  Raised: " + service.raiseTicket(null, lid, issue, pri));
                }
                case 2 -> service.processNextTicket();
                case 3 -> service.displayTicketQueue();
                case 4 -> service.displayUrgentTickets();
                case 0 -> back = true;
                default -> System.out.println("  Invalid.");
            }
        }
    }

    private void mentorMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- Mentor Allocation --");
            System.out.println("  1. Add mentor");
            System.out.println("  2. Assign next mentor");
            System.out.println("  3. View mentor pool");
            System.out.println("  0. Back");
            switch (readInt("  Choice: ")) {
                case 1 -> service.addMentor(readStr("  Mentor name: "));
                case 2 -> service.assignMentor();
                case 3 -> service.displayMentors();
                case 0 -> back = true;
                default -> System.out.println("  Invalid.");
            }
        }
    }

    private void certificateMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- Certificates --");
            System.out.println("  1. Issue certificate");
            System.out.println("  2. Find certificate by ID");
            System.out.println("  3. Display all certificates");
            System.out.println("  0. Back");
            switch (readInt("  Choice: ")) {
                case 1 -> {
                    String lid = readStr("  Learner ID: ");
                    String cid = readStr("  Course ID: ");
                    double score = readDouble("  Final score: ");
                    String date = readStr("  Date (DD-MM-YYYY): ");
                    System.out.println("  Issued: " + service.issueCertificate(null, lid, cid, date, score));
                }
                case 2 -> {
                    Certificate c = service.findCertificate(readStr("  Certificate ID: "));
                    System.out.println(c != null ? "  " + c : "  Not found.");
                }
                case 3 -> service.displayAllCertificates();
                case 0 -> back = true;
                default -> System.out.println("  Invalid.");
            }
        }
    }

    private void analyticsMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n-- Analytics --");
            System.out.println("  1. Top performing learners");
            System.out.println("  2. Learners sorted by score");
            System.out.println("  0. Back");
            switch (readInt("  Choice: ")) {
                case 1 -> service.displayTopLearners();
                case 2 -> service.displayAllByScore();
                case 0 -> back = true;
                default -> System.out.println("  Invalid.");
            }
        }
    }

    private void printBanner() {
        System.out.println("=".repeat(50));
        System.out.println("        SKILLFORGE");
        System.out.println("   Professional Training Ecosystem");
        System.out.println("=".repeat(50));
        System.out.println("  System ready with sample data.");
    }

    private int readInt(String p) {
        System.out.print(p);
        try { return Integer.parseInt(sc.nextLine().trim()); } catch (Exception e) { return -1; }
    }

    private double readDouble(String p) {
        System.out.print(p);
        try { return Double.parseDouble(sc.nextLine().trim()); } catch (Exception e) { return 0; }
    }

    private String readStr(String p) {
        System.out.print(p);
        return sc.nextLine().trim();
    }
}
