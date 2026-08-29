package studentmanagement;

public class Enrollment {

    private Course course;
    private double grade;

    public Enrollment(Course course, double grade) {
        this.course = course;
        this.grade = grade;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {

        if (grade >= 0 && grade <= 100) {
            this.grade = grade;
        }
    }

    public boolean isPassed() {
        return grade >= 50;
    }

    public void displayEnrollmentInfo() {

        System.out.println("Course ID: "
                + course.getCourseId());

        System.out.println("Course Name: "
                + course.getCourseName());

        System.out.println("Credit Hours: "
                + course.getCreditHours());

        System.out.println("Grade: "
                + grade);

        System.out.println("Status: "
                + (isPassed() ? "Passed" : "Failed"));
    }
}