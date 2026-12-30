import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;

public class ReportCardGenerator {

    public static void main(String[] args) {

        String inputFile = "students.txt";
        String outputFile = "report_card.txt";

        int totalStudents = 0;

        System.out.println("================================");
        System.out.println("      REPORT CARD GENERATOR");
        System.out.println("================================");

        try (
            BufferedReader reader = new BufferedReader(
                    new FileReader(inputFile));
            PrintWriter writer = new PrintWriter(
                    new FileWriter(outputFile))
        ) {

            writer.println("========== STUDENT REPORT CARDS ==========");
            writer.println("Maximum Marks: 500");
            writer.println();

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] data = line.split(",");

                if (data.length != 6) {
                    System.out.println("Invalid record skipped: " + line);
                    continue;
                }

                String name = data[0].trim();

                if (name.isEmpty()) {
                    System.out.println("Student name is missing.");
                    continue;
                }

                try {
                    int totalMarks = 0;
                    boolean valid = true;

                    for (int i = 1; i <= 5; i++) {

                        int marks = Integer.parseInt(data[i].trim());

                        if (marks < 0 || marks > 100) {
                            valid = false;
                            break;
                        }

                        totalMarks += marks;
                    }

                    if (!valid) {
                        System.out.println("Invalid marks for " + name);
                        continue;
                    }

                    double percentage = (totalMarks / 500.0) * 100;

                    String grade;

                    if (percentage >= 90) {
                        grade = "A+";
                    } else if (percentage >= 80) {
                        grade = "A";
                    } else if (percentage >= 70) {
                        grade = "B";
                    } else if (percentage >= 60) {
                        grade = "C";
                    } else if (percentage >= 40) {
                        grade = "D";
                    } else {
                        grade = "F";
                    }

                    writer.println("Student Name: " + name);
                    writer.println("Total Marks: " + totalMarks + "/500");
                    writer.printf("Percentage: %.2f%%%n", percentage);
                    writer.println("Grade: " + grade);
                    writer.println("----------------------------------------");

                    totalStudents++;

                    System.out.println("Report generated for " + name);

                } catch (NumberFormatException e) {
                    System.out.println("Invalid marks for " + name);
                }
            }

            writer.println();
            writer.println("Total valid students: " + totalStudents);

            System.out.println("\nTotal valid students: " + totalStudents);
            System.out.println("Report saved in " + outputFile);

        } catch (IOException e) {
            System.out.println("Error: Unable to read or create the file.");
            System.out.println("Please check whether students.txt exists.");
        }
    }
}