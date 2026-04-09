import java.util.Scanner;

public class GradeTracker {
    public static void main(String[] args) {
        int[] grades = {88, 72, 95, 64, 81};
        String[] names = {"Alice", "Bob", "Carol", "Dan", "Eve"};
        
        Scanner kb = new Scanner(System.in);
        
        System.out.print("Enter student number to update (1 to 5): ");
        int studentNum = kb.nextInt();
        System.out.print("Enter new grade: ");
        int newGrade = kb.nextInt();
        
        grades[studentNum - 1] = newGrade;

        System.out.println("Grade Tracker loaded.");
        System.out.printf("%-8s %5s%n", "Student", "Score");
        System.out.println("=============");

        for (int i = 0; i < names.length; i++) {
            System.out.printf("%-8s %3d%n", names[i], grades[i]);
        }

        int sum = 0;
        for (int i = 0; i < grades.length; i++) {
            sum += grades[i];
        }
        
        double average = (double) sum / grades.length;

        System.out.println("=============");
        System.out.printf("%-8s %5.1f%n", "Average", average);

        int max = grades[0];
        int min = grades[0];

        for (int i = 1; i < grades.length; i++) {
            if (grades[i] > max) {
                max = grades[i];
            }
            if (grades[i] < min) {
                min = grades[i];
            }
        }

        System.out.printf("Highest: %d%n", max);
        System.out.printf("Lowest: %d%n", min);
        
        kb.close();
    }
}
