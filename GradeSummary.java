/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.vu.gradesummary;

/**
 *
 * @author VU-STUDENT
 */
import java.util.Scanner;
public class GradeSummary {
 public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Step 1: Declare variables
        int count = 1;                 // student counter
        int score, grade;
        String remark;

        // Step 2: Create counters for each grade (1–9)
        int g1=0, g2=0, g3=0, g4=0, g5=0, g6=0, g7=0, g8=0, g9=0;

        // Step 3: Use while loop to process 5 students
        while (count <= 5) {
            System.out.print("Enter score for student " + count + ": ");
            score = input.nextInt();

            // Determine grade and remark
            if (score >= 80 && score <= 100) {
                grade = 1; remark = "Distinction"; g1++;
            } else if (score >= 75) {
                grade = 2; remark = "Distinction"; g2++;
            } else if (score >= 66) {
                grade = 3; remark = "Credit"; g3++;
            } else if (score >= 60) {
                grade = 4; remark = "Credit"; g4++;
            } else if (score >= 50) {
                grade = 5; remark = "Credit"; g5++;
            } else if (score >= 45) {
                grade = 6; remark = "Credit"; g6++;
            } else if (score >= 35) {
                grade = 7; remark = "Pass"; g7++;
            } else if (score >= 30) {
                grade = 8; remark = "Pass"; g8++;
            } else {
                grade = 9; remark = "Fail"; g9++;
            }

            // Display student result
            System.out.println("Student " + count + " - Score: " + score + ", Grade: " + grade + ", Remark: " + remark);
            System.out.println("----------------------------------");

            count++; // move to next student
        }

        // Step 4: Display summary
        System.out.println("\n===== SUMMARY REPORT =====");
        System.out.println("Grade 1: " + g1 + " student(s)");
        System.out.println("Grade 2: " + g2 + " student(s)");
        System.out.println("Grade 3: " + g3 + " student(s)");
        System.out.println("Grade 4: " + g4 + " student(s)");
        System.out.println("Grade 5: " + g5 + " student(s)");
        System.out.println("Grade 6: " + g6 + " student(s)");
        System.out.println("Grade 7: " + g7 + " student(s)");
        System.out.println("Grade 8: " + g8 + " student(s)");
        System.out.println("Grade 9: " + g9 + " student(s)");
        System.out.println("===========================");

        input.close();
    }
}

   