package studentmanagement;

import java.util.ArrayList;

public class Student extends Person {

    private String studentId;
    private ArrayList<Enrollment> enrollments;

    // Constructor
    public Student(String name, int age, String studentId) {

        super(name, age);

        this.studentId = studentId;
        this.enrollments = new ArrayList<>();
    }

    // =========================
    // Student ID
    // =========================

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    // =========================
    // Add Course With Grade
    // =========================

    public boolean addEnrollment(
            Course course,
            double courseGrade) {

        if (courseGrade < 0 || courseGrade > 100) {
            return false;
        }

        if (findEnrollmentByCourseId(
                course.getCourseId()) != null) {

            return false;
        }

        Enrollment enrollment =
                new Enrollment(course, courseGrade);

        enrollments.add(enrollment);

        return true;
    }

    // =========================
    // Find Course
    // =========================

    public Enrollment findEnrollmentByCourseId(
            String courseId) {

        for (Enrollment enrollment : enrollments) {

            if (enrollment
                    .getCourse()
                    .getCourseId()
                    .equalsIgnoreCase(courseId)) {

                return enrollment;
            }
        }

        return null;
    }

    // =========================
    // Display Courses
    // =========================

    public void displayCourses() {

        if (enrollments.isEmpty()) {

            System.out.println(
                    "This student is not registered in any courses."
            );

            return;
        }

        System.out.println(
                "\n===== Registered Courses ====="
        );

        for (Enrollment enrollment : enrollments) {

            enrollment.displayEnrollmentInfo();

            System.out.println(
                    "-------------------------"
            );
        }
    }

    // =========================
    // Course Count
    // =========================

    public int getCourseCount() {
        return enrollments.size();
    }

    // =========================
    // Simple Average
    // =========================

    public double calculateCourseAverage() {

        if (enrollments.isEmpty()) {
            return 0;
        }

        double total = 0;

        for (Enrollment enrollment : enrollments) {
            total += enrollment.getGrade();
        }

        return total / enrollments.size();
    }

    // =========================
    // Total Credit Hours
    // =========================

    public int calculateTotalCreditHours() {

        int totalHours = 0;

        for (Enrollment enrollment : enrollments) {

            totalHours += enrollment
                    .getCourse()
                    .getCreditHours();
        }

        return totalHours;
    }

    // =========================
    // Weighted Average
    // =========================

    public double calculateWeightedAverage() {

        if (enrollments.isEmpty()) {
            return 0;
        }

        double totalWeightedGrades = 0;
        int totalCreditHours = 0;

        for (Enrollment enrollment : enrollments) {

            double courseGrade =
                    enrollment.getGrade();

            int creditHours =
                    enrollment
                            .getCourse()
                            .getCreditHours();

            totalWeightedGrades +=
                    courseGrade * creditHours;

            totalCreditHours += creditHours;
        }

        if (totalCreditHours == 0) {
            return 0;
        }

        return totalWeightedGrades
                / totalCreditHours;
    }

    // =========================
    // Update Course Grade
    // =========================

    public boolean updateCourseGrade(
            String courseId,
            double newGrade) {

        if (newGrade < 0 || newGrade > 100) {
            return false;
        }

        Enrollment enrollment =
                findEnrollmentByCourseId(courseId);

        if (enrollment != null) {

            enrollment.setGrade(newGrade);
            return true;
        }

        return false;
    }

    // =========================
    // Remove Course
    // =========================

    public boolean removeCourse(String courseId) {

        Enrollment enrollment =
                findEnrollmentByCourseId(courseId);

        if (enrollment != null) {

            enrollments.remove(enrollment);
            return true;
        }

        return false;
    }

    // =========================
    // Display Student Info
    // =========================

    @Override
    public void displayInfo() {

        super.displayInfo();

        System.out.println(
                "Student ID: " + studentId
        );

        System.out.println(
                "Registered Courses: "
                        + enrollments.size()
        );

        if (!enrollments.isEmpty()) {

            System.out.println(
                    "Total Credit Hours: "
                            + calculateTotalCreditHours()
            );

            System.out.printf(
                    "Weighted Average: %.2f%n",
                    calculateWeightedAverage()
            );

        } else {

            System.out.println(
                    "Weighted Average: N/A"
            );
        }
    }
    public ArrayList<Enrollment> getEnrollments() {
        return new ArrayList<>(enrollments);
    }
}