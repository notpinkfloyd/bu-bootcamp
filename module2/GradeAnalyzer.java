import java.io.*;
import java.util.ArrayList;

public class GradeAnalyzer {

    public static void main(String[] args) {

        // Step 1: read scores from file
        ArrayList<Integer> scores = readScores("scores.txt");

        // Step 2: calculate statistics
        double avg = calculateAverage(scores);

        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        for (int score : scores) {

            if (score > highest) {
                highest = score;
            }

            if (score < lowest) {
                lowest = score;
            }
        }

        // Step 3: write and print report
        writeReport(scores, avg, highest, lowest, "report.txt");
    }

    // Returns a list of valid scores read from the file
    public static ArrayList<Integer> readScores(String filename) {

        ArrayList<Integer> scores = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {

            String line;

            while ((line = reader.readLine()) != null) {

                line = line.trim();

                if (line.isEmpty()) {
                    System.out.println("Warning: Blank line skipped.");
                    continue;
                }

                try {
                    int score = Integer.parseInt(line);

                    if (score >= 0 && score <= 100) {
                        scores.add(score);
                    } else {
                        System.out.println("Warning: Score out of range: " + line);
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Warning: Invalid score: " + line);
                }
            }

        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
        }

        return scores;
    }

    // Returns the average of a list of scores
        public static double calculateAverage(ArrayList<Integer> scores) {

        if (scores.isEmpty()) {
            return 0.0;
        }

        double total = 0;

        for (int score : scores) {
            total += score;
        }

        return total / scores.size();
    }

    // Writes and prints the report
    public static void writeReport(ArrayList<Integer> scores,
                                   double avg, int high, int low,
                                   String outputFile) {

        int countA = 0;
        int countB = 0;
        int countC = 0;
        int countD = 0;
        int countF = 0;

        for (int score : scores) {
            if (score >= 90) {
                countA++;
            } else if (score >= 80) {
                countB++;
            } else if (score >= 70) {
                countC++;
            } else if (score >= 60) {
                countD++;
            } else {
                countF++;
            }
        }

        String report = "=== Grade Analysis Report ===\n";
        report += "Total valid scores: " + scores.size() + "\n";
        report += String.format("Average score: %.2f%n", avg);

        if (scores.isEmpty()) {
            report += "No valid scores found.\n";
            report += "Highest score: N/A\n";
            report += "Lowest score: N/A\n";
        } else {
            report += "Highest score: " + high + "\n";
            report += "Lowest score: " + low + "\n";
        }

        report += "\nGrade distribution:\n";
        report += "A (90-100): " + countA + "\n";
        report += "B (80-89):  " + countB + "\n";
        report += "C (70-79):  " + countC + "\n";
        report += "D (60-69):  " + countD + "\n";
        report += "F (0-59):   " + countF + "\n";

        System.out.println(report);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            writer.write(report);
        } catch (IOException e) {
            System.out.println("Could not write report: " + e.getMessage());
        }
    }
}
