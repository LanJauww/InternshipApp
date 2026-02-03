package control;

import adt.DoublyLinkedList;
import adt.ListInterface;
import entity.Applicant;
import entity.Job;

public class ApplicantManager {

    private ListInterface<Job> jobList; 
    private ListInterface<Applicant> applicantList;

    public ApplicantManager() {
        applicantList = new DoublyLinkedList<>();
        jobList = new DoublyLinkedList<>(); // Initialize the job list 
    }

    public ListInterface<Applicant> getAllApplicants() {
        return applicantList;
    }

    // Add Applicant
    public void addApplicant(Applicant applicant) {
        applicantList.add(applicant);
        System.out.println("Applicant added: " + applicant.getName());
    }

    // Edit Applicant
    public boolean editApplicant(String applicantID, Applicant updatedApplicant) {
        for (int i = 1; i <= applicantList.getNumberOfEntries(); i++) {
            if (applicantList.getEntry(i).getApplicantID().equals(applicantID)) {
                applicantList.replace(i, updatedApplicant);
                System.out.println("Applicant updated: " + updatedApplicant.getName());
                return true;
            }
        }
        System.out.println("Applicant not found: " + applicantID);
        return false;
    }

    // Delete Applicant
    public boolean deleteApplicant(String applicantID) {
        for (int i = 1; i <= applicantList.getNumberOfEntries(); i++) {
            if (applicantList.getEntry(i).getApplicantID().equals(applicantID)) {
                applicantList.remove(i);
                System.out.println("Applicant deleted successfully.");
                return true;
            }
        }
        System.out.println("Applicant not found: " + applicantID);
        return false;
    }

    // Get Applicant by ID for editing
    public Applicant getApplicantByID(String applicantID) {
        for (int i = 1; i <= applicantList.getNumberOfEntries(); i++) {
            Applicant a = applicantList.getEntry(i);
            if (a.getApplicantID().equalsIgnoreCase(applicantID)) {
                return a;
            }
        }
        return null;
    }

    // Search Applicant by Name
    public ListInterface<Applicant> searchByName(String keyword) {
        ListInterface<Applicant> result = new DoublyLinkedList<>();
        for (Applicant a : applicantList) {
            if (a.getName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(a);
            }
        }
        return result;
    }

    // Search Applicant by field
    public ListInterface<Applicant> searchByField(String keyword) {
        ListInterface<Applicant> result = new DoublyLinkedList<>();
        for (Applicant a : applicantList) {
            if (a.getFieldOfStudy().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(a);
            }
        }
        return result;
    }

    // Sort Applicant by name
    public void sortByName() {
        int n = applicantList.getNumberOfEntries();
        for (int i = 1; i < n; i++) {
            for (int j = 1; j <= n - i; j++) {
                Applicant a1 = applicantList.getEntry(j);
                Applicant a2 = applicantList.getEntry(j + 1);
                if (a1.getName().compareToIgnoreCase(a2.getName()) > 0) {
                    applicantList.replace(j, a2);
                    applicantList.replace(j + 1, a1);
                }
            }
        }
    }

    // Sort Applicant by CGPA
    public void sortByCgpa() {
        int n = applicantList.getNumberOfEntries();
        for (int i = 1; i < n; i++) {
            for (int j = 1; j <= n - i; j++) {
                Applicant a1 = applicantList.getEntry(j);
                Applicant a2 = applicantList.getEntry(j + 1);
                if (a1.getCgpa() < a2.getCgpa()) {
                    applicantList.replace(j, a2);
                    applicantList.replace(j + 1, a1);
                }
            }
        }
    }

    public void loadInitialApplicants(ListInterface<Applicant> initialList) {
        for (Applicant applicant : initialList) {
            applicantList.add(applicant);
        }
    }

    public void showEligibleJobsByApplicantName(String name, ListInterface<Job> jobList) {
        ListInterface<Applicant> matchedApplicants = searchByName(name);

        if (matchedApplicants.getNumberOfEntries() == 0) {
            System.out.println("No applicant found with name containing: " + name);
            return;
        }

        MatchingEngine matchingEngine = new MatchingEngine(jobList);

        for (int i = 1; i <= matchedApplicants.getNumberOfEntries(); i++) {
            Applicant applicant = matchedApplicants.getEntry(i);
            System.out.println("\nApplicant: " + applicant.getName() + " (CGPA: " + applicant.getCgpa() + ")");

            // Perform matching
            matchingEngine.matchApplicantToJobs(applicant);

            ListInterface<Job> matchedJobs = matchingEngine.getMatchedJobs();

            if (matchedJobs.isEmpty()) {
                System.out.println("  No matching jobs found.");
            } else {
                System.out.println("Eligible Jobs:");
                for (int j = 1; j <= matchedJobs.getNumberOfEntries(); j++) {
                    Job job = matchedJobs.getEntry(j);
                    System.out.println("  - " + job.getTitle() + " at "
                            + (job.getCompany() != null ? job.getCompany().getName() : "Unknown Company"));
                }
            }
        }
    }

    public Job getJobID(String jobId) {
        for (Job job : jobList) {
            if (job.getJobId().equalsIgnoreCase(jobId)) {
                return job;
            }
        }
        return null; // Not found
    }
}
