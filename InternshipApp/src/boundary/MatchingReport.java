package boundary;

import adt.ListInterface;
import control.MatchingEngine;
import entity.Applicant;
import entity.Job;
import utility.MessageUI;

import java.util.Scanner;

public class MatchingReport {

    private ListInterface<Job> jobList;
    private ListInterface<Applicant> applicantList;
    private MatchingEngine matchingEngine; // Declare MatchingEngine instance

    // Constructor to initialize job and applicant lists and MatchingEngine
    public MatchingReport(ListInterface<Job> jobList, ListInterface<Applicant> applicantList) {
        this.jobList = jobList;
        this.applicantList = applicantList;
        this.matchingEngine = new MatchingEngine(jobList);  // Initialize MatchingEngine with job list
    }

    // Method to display the Matching Report menu
    public void showMatchingReportMenu(Scanner sc) {
        int reportChoice;

        do {
            System.out.println("\n=== Matching Report Menu ===");
            System.out.println("1. Display Matching Summary");
            System.out.println("2. Display Detailed Matching Report");
            System.out.println("0. Back to Main Menu");
            System.out.print("Enter your choice: ");

            reportChoice = getIntInput(sc);

            switch (reportChoice) {
                case 1:
                    showMatchingSummary(sc);  // Call the method to display matching summary
                    break;
                case 2:
                    showDetailedMatchingReport(sc);
                    break;
                case 0:
                    MessageUI.returnMenuMsg();
                    break;
                default:
                    MessageUI.displayInvalidChoiceMessage();
            }

        } while (reportChoice != 0);
    }

    // Method to show matching summary
    private void showMatchingSummary(Scanner sc) {
        if (jobList == null || applicantList == null || jobList.getNumberOfEntries() == 0 || applicantList.getNumberOfEntries() == 0) {
            System.out.println("Job list or Applicant list is empty. Exiting...");
            return;
        }

        // Now we call the MatchingEngine's showMatchingSummary
        matchingEngine.showMatchingSummary(applicantList);  // Call MatchingEngine's method to show summary

        System.out.println("\nPress Enter to return to the Matching Report Menu.");
        sc.nextLine();
    }

    // Method to show detailed matching report for a selected job
    private void showDetailedMatchingReport(Scanner sc) {
        if (jobList == null || applicantList == null || jobList.getNumberOfEntries() == 0 || applicantList.getNumberOfEntries() == 0) {
            System.out.println("Job list or Applicant list is empty. Exiting...");
            return;
        }

        System.out.println("\n=== Select a Job for Detailed Matching Report ===");
        for (int i = 1; i <= jobList.getNumberOfEntries(); i++) {
            System.out.println(i + ". " + jobList.getEntry(i).getTitle());
        }

        int jobChoice;
        do {
            System.out.print("Enter the job number to match: ");
            jobChoice = getIntInput(sc);

            if (jobChoice < 1 || jobChoice > jobList.getNumberOfEntries()) {
                System.out.println("Invalid job number. Please try again.");
            }
        } while (jobChoice < 1 || jobChoice > jobList.getNumberOfEntries());

        Job selectedJob = jobList.getEntry(jobChoice);
        MatchingEngine.displayDetailedReport(selectedJob, applicantList);

        System.out.println("\nPress Enter to return to the Matching Report Menu.");
        sc.nextLine();
    }

    // Helper method to get integer input from the user
    private int getIntInput(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter a valid number.");
            sc.next();
        }
        int input = sc.nextInt();
        sc.nextLine(); // Consume the leftover newline
        return input;
    }
}
