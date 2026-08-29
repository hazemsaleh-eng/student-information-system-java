package studentmanagement;

import java.util.Scanner;

public class Main {

    static Scanner scanner =
            new Scanner(System.in);

    public static void main(String[] args) {

        StudentManager manager =
                new StudentManager();
        DataManager.loadData(manager);

        int choice;

        do {

            System.out.println(
                    "\n================================="
            );

            System.out.println(
                    "   Student Information System"
            );

            System.out.println(
                    "================================="
            );

            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Student Count");
            System.out.println("7. Student Statistics");
            System.out.println("8. Sort Students");
            System.out.println("9. Add Course With Grade");
            System.out.println("10. Display Student Courses");
            System.out.println("11. Update Course Grade");
            System.out.println("12. Remove Course");
            System.out.println("0. Exit");

            System.out.println(
                    "================================="
            );

            choice =
                    readInt("Enter your choice: ");

            switch (choice) {

                // Add Student
                case 1:

                    System.out.println(
                            "\n--- Add New Student ---"
                    );

                    System.out.print(
                            "Enter student name: "
                    );

                    String name =
                            scanner.nextLine();

                    if (name.trim().isEmpty()) {

                        System.out.println(
                                "Name cannot be empty."
                        );

                        break;
                    }

                    int age =
                            readInt(
                                    "Enter student age: "
                            );

                    if (age <= 0) {

                        System.out.println(
                                "Age must be greater than 0."
                        );

                        break;
                    }

                    System.out.print(
                            "Enter student ID: "
                    );

                    String studentId =
                            scanner.nextLine();

                    if (studentId.trim().isEmpty()) {

                        System.out.println(
                                "Student ID cannot be empty."
                        );

                        break;
                    }

                    if (manager.searchStudentById(
                            studentId) != null) {

                        System.out.println(
                                "Student ID already exists."
                        );

                        break;
                    }

                    Student newStudent =
                            new Student(
                                    name,
                                    age,
                                    studentId
                            );

                    if (manager.addStudent(newStudent)) {

                        System.out.println(
                                "Student added successfully."
                        );
                    }

                    break;


                // Display Students
                case 2:

                    manager.displayAllStudents();

                    break;


                // Search
                case 3:

                    System.out.println(
                            "\n--- Search Student ---"
                    );

                    System.out.print(
                            "Enter student ID: "
                    );

                    String searchId =
                            scanner.nextLine();

                    Student foundStudent =
                            manager.searchStudentById(
                                    searchId
                            );

                    if (foundStudent != null) {

                        System.out.println(
                                "\nStudent Found:"
                        );

                        foundStudent.displayInfo();

                    } else {

                        System.out.println(
                                "Student not found."
                        );
                    }

                    break;


                // Update Student
                case 4:

                    System.out.println(
                            "\n--- Update Student ---"
                    );

                    System.out.print(
                            "Enter student ID to update: "
                    );

                    String updateId =
                            scanner.nextLine();

                    Student studentToUpdate =
                            manager.searchStudentById(
                                    updateId
                            );

                    if (studentToUpdate == null) {

                        System.out.println(
                                "Student not found."
                        );

                        break;
                    }

                    System.out.println(
                            "\nCurrent Information:"
                    );

                    studentToUpdate.displayInfo();

                    System.out.print(
                            "\nEnter new name: "
                    );

                    String newName =
                            scanner.nextLine();

                    if (newName.trim().isEmpty()) {

                        System.out.println(
                                "Name cannot be empty."
                        );

                        break;
                    }

                    int newAge =
                            readInt(
                                    "Enter new age: "
                            );

                    if (newAge <= 0) {

                        System.out.println(
                                "Age must be greater than 0."
                        );

                        break;
                    }

                    if (manager.updateStudent(
                            updateId,
                            newName,
                            newAge)) {

                        System.out.println(
                                "Student updated successfully."
                        );
                    }

                    break;


                // Delete Student
                case 5:

                    System.out.println(
                            "\n--- Delete Student ---"
                    );

                    System.out.print(
                            "Enter student ID to delete: "
                    );

                    String deleteId =
                            scanner.nextLine();

                    Student studentToDelete =
                            manager.searchStudentById(
                                    deleteId
                            );

                    if (studentToDelete == null) {

                        System.out.println(
                                "Student not found."
                        );

                        break;
                    }

                    studentToDelete.displayInfo();

                    System.out.print(
                            "\nAre you sure? (yes/no): "
                    );

                    String confirm =
                            scanner.nextLine();

                    if (confirm.equalsIgnoreCase(
                            "yes")) {

                        if (manager.deleteStudent(
                                deleteId)) {

                            System.out.println(
                                    "Student deleted successfully."
                            );
                        }

                    } else {

                        System.out.println(
                                "Delete operation cancelled."
                        );
                    }

                    break;


                // Student Count
                case 6:

                    System.out.println(
                            "Total Students: "
                                    + manager
                                    .getStudentCount()
                    );

                    break;


                // Statistics
                case 7:

                    manager.displayStatistics();

                    break;


                // Sorting
                case 8:

                    System.out.println(
                            "\n===== Sort Students ====="
                    );

                    System.out.println(
                            "1. Sort By Name"
                    );

                    System.out.println(
                            "2. Sort By Student ID"
                    );

                    System.out.println(
                            "3. Average: Highest to Lowest"
                    );

                    System.out.println(
                            "4. Average: Lowest to Highest"
                    );

                    int sortChoice =
                            readInt(
                                    "Enter your choice: "
                            );

                    switch (sortChoice) {

                        case 1:
                            manager
                            .displayStudentsSortedByName();
                            break;

                        case 2:
                            manager
                            .displayStudentsSortedById();
                            break;

                        case 3:
                            manager
                            .displayStudentsByGradeDescending();
                            break;

                        case 4:
                            manager
                            .displayStudentsByGradeAscending();
                            break;

                        default:

                            System.out.println(
                                    "Invalid sorting option."
                            );
                    }

                    break;


                // Add Course
                case 9:

                    System.out.println(
                            "\n--- Add Course With Grade ---"
                    );

                    System.out.print(
                            "Enter student ID: "
                    );

                    String courseStudentId =
                            scanner.nextLine();

                    Student courseStudent =
                            manager.searchStudentById(
                                    courseStudentId
                            );

                    if (courseStudent == null) {

                        System.out.println(
                                "Student not found."
                        );

                        break;
                    }

                    System.out.print(
                            "Enter course ID: "
                    );

                    String courseId =
                            scanner.nextLine();

                    System.out.print(
                            "Enter course name: "
                    );

                    String courseName =
                            scanner.nextLine();

                    int creditHours =
                            readInt(
                                    "Enter credit hours: "
                            );

                    if (creditHours <= 0) {

                        System.out.println(
                                "Credit hours must be greater than 0."
                        );

                        break;
                    }

                    double courseGrade =
                            readDouble(
                                    "Enter course grade: "
                            );

                    if (courseGrade < 0
                            || courseGrade > 100) {

                        System.out.println(
                                "Grade must be between 0 and 100."
                        );

                        break;
                    }

                    Course newCourse =
                            new Course(
                                    courseId,
                                    courseName,
                                    creditHours
                            );

                    if (courseStudent
                            .addEnrollment(
                                    newCourse,
                                    courseGrade)) {

                        System.out.println(
                                "Course and grade added successfully."
                        );

                    } else {

                        System.out.println(
                                "Course could not be added."
                        );
                    }

                    break;


                // Display Courses
                case 10:

                    System.out.print(
                            "Enter student ID: "
                    );

                    String displayId =
                            scanner.nextLine();

                    Student studentCourses =
                            manager.searchStudentById(
                                    displayId
                            );

                    if (studentCourses == null) {

                        System.out.println(
                                "Student not found."
                        );

                        break;
                    }

                    studentCourses.displayCourses();

                    if (studentCourses
                            .getCourseCount() > 0) {

                        System.out.println(
                                "\nTotal Credit Hours: "
                                        + studentCourses
                                        .calculateTotalCreditHours()
                        );

                        System.out.printf(
                                "Simple Average: %.2f%n",
                                studentCourses
                                .calculateCourseAverage()
                        );

                        System.out.printf(
                                "Weighted Average: %.2f%n",
                                studentCourses
                                .calculateWeightedAverage()
                        );
                    }

                    break;


                // Update Course Grade
                case 11:

                    System.out.println(
                            "\n--- Update Course Grade ---"
                    );

                    System.out.print(
                            "Enter student ID: "
                    );

                    String updateCourseStudentId =
                            scanner.nextLine();

                    Student updateCourseStudent =
                            manager.searchStudentById(
                                    updateCourseStudentId
                            );

                    if (updateCourseStudent == null) {

                        System.out.println(
                                "Student not found."
                        );

                        break;
                    }

                    updateCourseStudent
                            .displayCourses();

                    System.out.print(
                            "\nEnter course ID to update: "
                    );

                    String updateCourseId =
                            scanner.nextLine();

                    Enrollment enrollmentToUpdate =
                            updateCourseStudent
                            .findEnrollmentByCourseId(
                                    updateCourseId
                            );

                    if (enrollmentToUpdate == null) {

                        System.out.println(
                                "Course not found."
                        );

                        break;
                    }

                    System.out.println(
                            "Current Grade: "
                                    + enrollmentToUpdate
                                    .getGrade()
                    );

                    double newCourseGrade =
                            readDouble(
                                    "Enter new grade: "
                            );

                    if (newCourseGrade < 0
                            || newCourseGrade > 100) {

                        System.out.println(
                                "Grade must be between 0 and 100."
                        );

                        break;
                    }

                    if (updateCourseStudent
                            .updateCourseGrade(
                                    updateCourseId,
                                    newCourseGrade)) {

                        System.out.println(
                                "Course grade updated successfully."
                        );
                    }

                    break;


                // Remove Course
                case 12:

                    System.out.println(
                            "\n--- Remove Course ---"
                    );

                    System.out.print(
                            "Enter student ID: "
                    );

                    String removeCourseStudentId =
                            scanner.nextLine();

                    Student removeCourseStudent =
                            manager.searchStudentById(
                                    removeCourseStudentId
                            );

                    if (removeCourseStudent == null) {

                        System.out.println(
                                "Student not found."
                        );

                        break;
                    }

                    removeCourseStudent
                            .displayCourses();

                    System.out.print(
                            "\nEnter course ID to remove: "
                    );

                    String removeCourseId =
                            scanner.nextLine();

                    Enrollment enrollmentToRemove =
                            removeCourseStudent
                            .findEnrollmentByCourseId(
                                    removeCourseId
                            );

                    if (enrollmentToRemove == null) {

                        System.out.println(
                                "Course not found."
                        );

                        break;
                    }

                    enrollmentToRemove
                            .displayEnrollmentInfo();

                    System.out.print(
                            "\nAre you sure? (yes/no): "
                    );

                    String removeConfirm =
                            scanner.nextLine();

                    if (removeConfirm
                            .equalsIgnoreCase("yes")) {

                        if (removeCourseStudent
                                .removeCourse(
                                        removeCourseId)) {

                            System.out.println(
                                    "Course removed successfully."
                            );
                        }

                    } else {

                        System.out.println(
                                "Remove operation cancelled."
                        );
                    }

                    break;


                // Exit
                case 0:

                    DataManager.saveData(manager);

                    System.out.println(
                            "Program closed successfully."
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid choice. Please try again."
                    );
            }

        } while (choice != 0);

        scanner.close();
    }


    public static int readInt(
            String message) {

        while (true) {

            try {

                System.out.print(message);

                return Integer.parseInt(
                        scanner.nextLine()
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input. "
                        + "Please enter a valid integer."
                );
            }
        }
    }


    public static double readDouble(
            String message) {

        while (true) {

            try {

                System.out.print(message);

                return Double.parseDouble(
                        scanner.nextLine()
                );

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input. "
                        + "Please enter a valid number."
                );
            }
        }
    }
}