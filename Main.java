// Program to calculate the average grade of a student
// Author: Felipe Torres
// Date: 2025-09-02

public class Main {

    // Method to calculate average grade
    public static double calculateAverage(int[] grades) {
        int sum = 0;
        for (int i = 0; i < grades.length; i++) {
            sum += grades[i]; // Add each grade
        }
        return (double) sum / grades.length;
    }

    public static void main(String[] args) {
        // Example array of grades
        int[] grades = {80, 70, 90, 60, 85};

        double average = calculateAverage(grades);

        System.out.println("Average grade: " + average);

        // Conditional structure to check if the student passed
        if (average >= 70) {
            System.out.println("The student passed.");
        } else {
            System.out.println("The student failed.");
        }
    }
}
