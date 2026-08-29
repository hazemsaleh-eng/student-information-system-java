package studentmanagement;

import java.util.ArrayList;
import java.util.Comparator;

public class StudentManager {

    private ArrayList<Student> students;


    public StudentManager() {

        students =
                new ArrayList<>();
    }


    // Add Student
    public boolean addStudent(
            Student student) {

        if (searchStudentById(
                student.getStudentId())
                != null) {

            return false;
        }

        students.add(student);

        return true;
    }


    // Used by DataManager
    public ArrayList<Student> getStudents() {

        return new ArrayList<>(
                students
        );
    }


    // Display All Students
    public void displayAllStudents() {

        if (students.isEmpty()) {

            System.out.println(
                    "No students found."
            );

            return;
        }

        System.out.println(
                "\n===== Students List ====="
        );

        for (Student student :
                students) {

            student.displayInfo();

            System.out.println(
                    "-------------------------"
            );
        }
    }


    // Search Student By ID
    public Student searchStudentById(
            String studentId) {

        for (Student student :
                students) {

            if (student
                    .getStudentId()
                    .equalsIgnoreCase(
                            studentId)) {

                return student;
            }
        }

        return null;
    }


    // Update Student
    public boolean updateStudent(
            String studentId,
            String newName,
            int newAge) {

        Student student =
                searchStudentById(
                        studentId
                );

        if (student != null) {

            student.setName(
                    newName
            );

            student.setAge(
                    newAge
            );

            return true;
        }

        return false;
    }


    // Delete Student
    public boolean deleteStudent(
            String studentId) {

        Student student =
                searchStudentById(
                        studentId
                );

        if (student != null) {

            students.remove(student);

            return true;
        }

        return false;
    }


    // Student Count
    public int getStudentCount() {

        return students.size();
    }


    // Student Statistics
    public void displayStatistics() {

        if (students.isEmpty()) {

            System.out.println(
                    "No students found."
            );

            return;
        }

        double totalAverages = 0;

        int studentsWithGrades = 0;

        int passedStudents = 0;

        int failedStudents = 0;

        Student highestStudent = null;

        Student lowestStudent = null;


        for (Student student :
                students) {

            if (student.getCourseCount()
                    == 0) {

                continue;
            }

            double average =
                    student
                            .calculateWeightedAverage();

            totalAverages += average;

            studentsWithGrades++;


            if (highestStudent == null
                    || average >
                    highestStudent
                            .calculateWeightedAverage()) {

                highestStudent =
                        student;
            }


            if (lowestStudent == null
                    || average <
                    lowestStudent
                            .calculateWeightedAverage()) {

                lowestStudent =
                        student;
            }


            if (average >= 50) {

                passedStudents++;

            } else {

                failedStudents++;
            }
        }


        System.out.println(
                "\n================================="
        );

        System.out.println(
                "       Student Statistics"
        );

        System.out.println(
                "================================="
        );


        System.out.println(
                "Total Students: "
                        + students.size()
        );

        System.out.println(
                "Students With Grades: "
                        + studentsWithGrades
        );


        if (studentsWithGrades == 0) {

            System.out.println(
                    "No course grades available."
            );

            System.out.println(
                    "================================="
            );

            return;
        }


        double overallAverage =
                totalAverages
                        / studentsWithGrades;


        System.out.printf(
                "Overall Average: %.2f%n",
                overallAverage
        );


        System.out.println(
                "\nHighest Average:"
        );

        System.out.printf(
                "%s - %.2f%n",
                highestStudent.getName(),
                highestStudent
                        .calculateWeightedAverage()
        );


        System.out.println(
                "\nLowest Average:"
        );

        System.out.printf(
                "%s - %.2f%n",
                lowestStudent.getName(),
                lowestStudent
                        .calculateWeightedAverage()
        );


        System.out.println(
                "\nPassed Students: "
                        + passedStudents
        );

        System.out.println(
                "Failed Students: "
                        + failedStudents
        );

        System.out.println(
                "================================="
        );
    }


    // Sort By Name
    public void displayStudentsSortedByName() {

        if (students.isEmpty()) {

            System.out.println(
                    "No students found."
            );

            return;
        }


        ArrayList<Student> sortedStudents =
                new ArrayList<>(students);


        sortedStudents.sort(
                Comparator.comparing(
                        Student::getName,
                        String.CASE_INSENSITIVE_ORDER
                )
        );


        displaySortedStudents(
                sortedStudents,
                "Students Sorted By Name"
        );
    }


    // Sort By ID
    public void displayStudentsSortedById() {

        if (students.isEmpty()) {

            System.out.println(
                    "No students found."
            );

            return;
        }


        ArrayList<Student> sortedStudents =
                new ArrayList<>(students);


        sortedStudents.sort(
                Comparator.comparing(
                        Student::getStudentId,
                        String.CASE_INSENSITIVE_ORDER
                )
        );


        displaySortedStudents(
                sortedStudents,
                "Students Sorted By ID"
        );
    }


    // Highest To Lowest
    public void displayStudentsByGradeDescending() {

        if (students.isEmpty()) {

            System.out.println(
                    "No students found."
            );

            return;
        }


        ArrayList<Student> sortedStudents =
                new ArrayList<>(students);


        sortedStudents.sort(
                (student1, student2) -> {

                    if (student1.getCourseCount() == 0
                            && student2.getCourseCount() == 0) {

                        return 0;
                    }

                    if (student1.getCourseCount() == 0) {
                        return 1;
                    }

                    if (student2.getCourseCount() == 0) {
                        return -1;
                    }

                    return Double.compare(
                            student2
                                    .calculateWeightedAverage(),
                            student1
                                    .calculateWeightedAverage()
                    );
                }
        );


        displaySortedStudents(
                sortedStudents,
                "Average: Highest to Lowest"
        );
    }


    // Lowest To Highest
    public void displayStudentsByGradeAscending() {

        if (students.isEmpty()) {

            System.out.println(
                    "No students found."
            );

            return;
        }


        ArrayList<Student> sortedStudents =
                new ArrayList<>(students);


        sortedStudents.sort(
                (student1, student2) -> {

                    if (student1.getCourseCount() == 0
                            && student2.getCourseCount() == 0) {

                        return 0;
                    }

                    if (student1.getCourseCount() == 0) {
                        return 1;
                    }

                    if (student2.getCourseCount() == 0) {
                        return -1;
                    }

                    return Double.compare(
                            student1
                                    .calculateWeightedAverage(),
                            student2
                                    .calculateWeightedAverage()
                    );
                }
        );


        displaySortedStudents(
                sortedStudents,
                "Average: Lowest to Highest"
        );
    }


    private void displaySortedStudents(
            ArrayList<Student> sortedStudents,
            String title) {

        System.out.println(
                "\n===== "
                        + title
                        + " ====="
        );

        for (Student student :
                sortedStudents) {

            student.displayInfo();

            System.out.println(
                    "-------------------------"
            );
        }
    }
}