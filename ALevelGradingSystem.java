/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.vu.alevelgradingsystem;

/**
 *
 * @author VU-STUDENT
 */
import java.util.Scanner;
public class ALevelGradingSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Step 1: Prompt user for score
        System.out.print("Enter student's score out of 100: ");
        int score = input.nextInt();

        // Step 2: Initialize variables for grade and remark
        int grade;
        String remark;

        // Step 3: Determine grade using if-else-if statements
        if (score >= 80 && score <= 100) {
            grade = 1;
            remark = "Distinction";
        } else if (score >= 75) {
            grade = 2;
            remark = "Distinction";
        } else if (score >= 66) {
            grade = 3;
            remark = "Credit";
        } else if (score >= 60) {
            grade = 4;
            remark = "Credit";
        } else if (score >= 50) {
            grade = 5;
            remark = "Credit";
        } else if (score >= 45) {
            grade = 6;
            remark = "Credit";
        } else if (score >= 35) {
            grade = 7;
            remark = "Pass";
        } else if (score >= 30) {
            grade = 8;
            remark = "Pass";
        } else if (score >= 0) {
            grade = 9;
            remark = "Fail";
        } else {
            // Validation for invalid score
            grade = 0;
            remark = "Invalid Score";
        }

        // Step 4: Display results
        System.out.println("\n--- Student Examination Result ---");
        System.out.println("Score: " + score);
        System.out.println("Grade: " + grade);
        System.out.println("Remark: " + remark);
        System.out.println("----------------------------------");

        input.close();
    }
}

   