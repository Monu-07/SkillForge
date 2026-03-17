package skillforge.model;

public class Course {
    private String courseId;
    private String title;
    private String category;
    private int durationWeeks;
    private String[] certificationPath;

    public Course(String courseId, String title, String category, int durationWeeks, String[] certificationPath) {
        this.courseId = courseId;
        this.title = title;
        this.category = category;
        this.durationWeeks = durationWeeks;
        this.certificationPath = certificationPath;
    }

    public String getCourseId() { return courseId; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public int getDurationWeeks() { return durationWeeks; }

    public String getCertPathStr() {
        if (certificationPath == null || certificationPath.length == 0) return "N/A";
        return String.join(" -> ", certificationPath);
    }

    @Override
    public String toString() {
        return "ID: " + courseId + " | Title: " + title + " | Category: " + category
                + " | Duration: " + durationWeeks + " weeks | Path: " + getCertPathStr();
    }
}
