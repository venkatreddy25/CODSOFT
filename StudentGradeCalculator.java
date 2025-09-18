import java.util.Scanner;

public class StudentGradeCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
        System.out.print("Enter the number of subjects: ");
        int numberSubjects = sc.nextInt();
        
        
        int[] marks = new int[numberSubjects];
        int totalMarks = 0;
        
    
        for (int i = 0; i < numberSubjects; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            totalMarks += marks[i];  
        }
        
        
        double avgpercentage = (double) totalMarks / numberSubjects;
        
        
        char grade = 'F'; 
        if (avgpercentage >= 90) {
            grade = 'A';
        } else if (avgpercentage >= 80) {
            grade = 'B';
        } else if ( avgpercentage >= 70) {
            grade = 'C';
        } else if ( avgpercentage >= 60) {
            grade = 'D';
        } else if ( avgpercentage >= 50) {
            grade = 'E';
        }
        
        
        System.out.println("\nTotal Marks: " + totalMarks + " out of " + (numberSubjects * 100));
        System.out.println("Average Percentage: " +  avgpercentage + "%");
        System.out.println("Grade: " + grade);
        
        sc.close();
    }
}4

