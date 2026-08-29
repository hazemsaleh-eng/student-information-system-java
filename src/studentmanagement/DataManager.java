package studentmanagement;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class DataManager {

    private static final String FILE_NAME =
            "students.txt";


    // =========================
    // Save Data
    // =========================
    public static void saveData(
            StudentManager manager) {

        try (BufferedWriter writer =
                     new BufferedWriter(
                             new FileWriter(
                                     FILE_NAME))) {


            for (Student student :
                    manager.getStudents()) {


                writer.write(
                        "STUDENT|"
                                + clean(
                                student.getStudentId())
                                + "|"
                                + clean(
                                student.getName())
                                + "|"
                                + student.getAge()
                );

                writer.newLine();


                for (Enrollment enrollment :
                        student.getEnrollments()) {


                    Course course =
                            enrollment.getCourse();


                    writer.write(
                            "COURSE|"
                                    + clean(
                                    student.getStudentId())
                                    + "|"
                                    + clean(
                                    course.getCourseId())
                                    + "|"
                                    + clean(
                                    course.getCourseName())
                                    + "|"
                                    + course.getCreditHours()
                                    + "|"
                                    + enrollment.getGrade()
                    );


                    writer.newLine();
                }
            }


            System.out.println(
                    "Data saved successfully."
            );


        } catch (IOException e) {

            System.out.println(
                    "Error saving data: "
                            + e.getMessage()
            );
        }
    }


    // =========================
    // Load Data
    // =========================
    public static void loadData(
            StudentManager manager) {


        File file =
                new File(FILE_NAME);


        if (!file.exists()) {

            System.out.println(
                    "No saved data found. "
                            + "Starting new system."
            );

            return;
        }


        try (BufferedReader reader =
                     new BufferedReader(
                             new FileReader(
                                     FILE_NAME))) {


            String line;


            while ((line =
                    reader.readLine())
                    != null) {


                if (line.trim().isEmpty()) {
                    continue;
                }


                String[] parts =
                        line.split(
                                "\\|",
                                -1
                        );


                try {

                    // STUDENT
                    if (parts[0]
                            .equals("STUDENT")
                            && parts.length >= 4) {


                        String studentId =
                                parts[1];


                        String name =
                                parts[2];


                        int age =
                                Integer.parseInt(
                                        parts[3]
                                );


                        Student student =
                                new Student(
                                        name,
                                        age,
                                        studentId
                                );


                        manager.addStudent(
                                student
                        );
                    }


                    // COURSE
                    else if (parts[0]
                            .equals("COURSE")
                            && parts.length >= 6) {


                        String studentId =
                                parts[1];


                        String courseId =
                                parts[2];


                        String courseName =
                                parts[3];


                        int creditHours =
                                Integer.parseInt(
                                        parts[4]
                                );


                        double grade =
                                Double.parseDouble(
                                        parts[5]
                                );


                        Student student =
                                manager
                                        .searchStudentById(
                                                studentId
                                        );


                        if (student != null) {


                            Course course =
                                    new Course(
                                            courseId,
                                            courseName,
                                            creditHours
                                    );


                            student.addEnrollment(
                                    course,
                                    grade
                            );
                        }
                    }


                } catch (NumberFormatException e) {

                    System.out.println(
                            "Invalid data line skipped: "
                                    + line
                    );
                }
            }


            System.out.println(
                    "Saved data loaded successfully."
            );


        } catch (IOException e) {

            System.out.println(
                    "Error loading data: "
                            + e.getMessage()
            );
        }
    }


    // =========================
    // Clean Text
    // =========================
    private static String clean(
            String value) {

        if (value == null) {
            return "";
        }

        return value.replace(
                "|",
                "/"
        );
    }
}