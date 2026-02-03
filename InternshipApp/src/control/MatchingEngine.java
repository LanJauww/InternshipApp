package control;

import adt.DoublyLinkedList;
import adt.ListInterface;
import entity.Applicant;
import entity.Job;
import entity.Skill;

public class MatchingEngine {

    private static final double MATCH_THRESHOLD = 50.0;
    private ListInterface<Job> matchedJobs;
    private ListInterface<Job> unmatchedJobs;
    private ListInterface<Job> jobList;

    public MatchingEngine(ListInterface<Job> jobList) {
        this.jobList = jobList;
        this.matchedJobs = new DoublyLinkedList<>();
        this.unmatchedJobs = new DoublyLinkedList<>();
    }

    public void matchApplicantToJobs(Applicant applicant) {
        matchedJobs.clear();
        unmatchedJobs.clear();

        for (int i = 1; i <= jobList.getNumberOfEntries(); i++) {
            Job job = jobList.getEntry(i);

            if (isMatched(applicant, job)) {
                matchedJobs.add(job);  // Directly add if matched
            } else {
                unmatchedJobs.add(job);
            }
        }
    }

    public ListInterface<Job> getMatchedJobs() {
        return matchedJobs;
    }

    public static void displayDetailedReport(Job job, ListInterface<Applicant> applicants) {
        ListInterface<Applicant> matchedList = new DoublyLinkedList<>();
        ListInterface<Applicant> unmatchedList = new DoublyLinkedList<>();
        double totalCGPA = 0;
        int cgpaCount = 0;

        double highestMatchedCGPA = Double.MIN_VALUE;
        double lowestMatchedCGPA = Double.MAX_VALUE;
        double highestUnmatchedCGPA = Double.MIN_VALUE;
        double lowestUnmatchedCGPA = Double.MAX_VALUE;

        for (int i = 1; i <= applicants.getNumberOfEntries(); i++) {
            Applicant app = applicants.getEntry(i);
            double cgpa = app.getCgpa();
            totalCGPA += cgpa;
            cgpaCount++;

            if (isMatched(app, job)) {
                matchedList.add(app);
                if (cgpa > highestMatchedCGPA) {
                    highestMatchedCGPA = cgpa;
                }
                if (cgpa < lowestMatchedCGPA) {
                    lowestMatchedCGPA = cgpa;
                }
            } else {
                unmatchedList.add(app);
                if (cgpa > highestUnmatchedCGPA) {
                    highestUnmatchedCGPA = cgpa;
                }
                if (cgpa < lowestUnmatchedCGPA) {
                    lowestUnmatchedCGPA = cgpa;
                }
            }
        }

        System.out.println("\n================ Matching Report ================");
        System.out.println("Job Title         : " + job.getTitle());
        System.out.println("Required Skills   : " + job.getRequiredSkills());
        System.out.println("Required CGPA     : > 3.0");
        System.out.println("Job Location      : " + (job.getLocation() != null ? job.getLocation() : "Not specified"));
        System.out.println("Company           : " + (job.getCompany() != null ? job.getCompany().getName() : "Unknown"));
        System.out.println("==================================================\n");

        displayMatchedApplicants(matchedList, job);
        displayUnmatchedApplicants(unmatchedList, job);
        displayAnalytics(applicants, matchedList, unmatchedList, totalCGPA, cgpaCount, highestMatchedCGPA, lowestMatchedCGPA, highestUnmatchedCGPA, lowestUnmatchedCGPA);
    }

    public static ListInterface<Applicant> getMatchedApplicants(Job job, ListInterface<Applicant> applicants) {
        ListInterface<Applicant> matchedList = new DoublyLinkedList<>();

        for (int i = 1; i <= applicants.getNumberOfEntries(); i++) {
            Applicant applicant = applicants.getEntry(i);
            if (isMatched(applicant, job)) {
                matchedList.add(applicant);
            }
        }

        return matchedList;
    }

    public static boolean isMatched(Applicant applicant, Job job) {
        int matchScore = 0;
        int totalCriteria = 3; // CGPA, skills, location

        // Check CGPA match (must be above 3.0)
        if (applicant.getCgpa() >= 3.0) {
            matchScore++;
        }

        // Check skill match
        boolean hasRequiredSkill = false;
        for (int i = 1; i <= applicant.getSkills().getNumberOfEntries(); i++) {
            Skill skill = applicant.getSkills().getEntry(i);
            String skillTitle = skill.getSkillTitle();
            if (job.getRequiredSkills().contains(skillTitle)) {
                hasRequiredSkill = true;
                break;
            }
        }
        if (hasRequiredSkill) {
            matchScore++;
        }

        // Check location match
        boolean locationMatch = false;
        for (int i = 1; i <= applicant.getPreferredLocations().getNumberOfEntries(); i++) {
            String preferredLocation = applicant.getPreferredLocations().getEntry(i);
            if (preferredLocation.equalsIgnoreCase(job.getLocation())) {
                locationMatch = true;
                break;
            }
        }
        if (locationMatch) {
            matchScore++;
        }

        // Calculate the match percentage
        double matchPercentage = (matchScore / (double) totalCriteria) * 100;

        // Round match percentage to 2 decimal places
        matchPercentage = Math.round(matchPercentage * 100.0) / 100.0;

        // Change threshold to over 50% now
        return matchPercentage > 50.0;
    }

    private static void displayMatchedApplicants(ListInterface<Applicant> matchedList, Job job) {
        if (matchedList.getNumberOfEntries() > 0) {
            System.out.println("\nMatched Applicants:");

            // Print table header
            System.out.printf("| %-3s | %-20s | %-25s | %-18s | %-5s | %-30s | %-25s | %-25s | %-25s | %-15s |%n",
                    "No", "Name", "Email", "Phone", "CGPA", "Skills", "Preferred Places", "Company to Apply", "Job Title", "Match %");
            System.out.println("+----+----------------------+---------------------------+-------------------+-------+-------------------------------+----------------------------+-------------------------+--------------------------+-----------------+");

            for (int i = 1; i <= matchedList.getNumberOfEntries(); i++) {
                Applicant app = matchedList.getEntry(i);

                // Prepare skills as comma-separated string
                StringBuilder skills = new StringBuilder();
                for (int j = 1; j <= app.getSkills().getNumberOfEntries(); j++) {
                    skills.append(app.getSkills().getEntry(j).getSkillTitle());
                    if (j < app.getSkills().getNumberOfEntries()) {
                        skills.append(", ");
                    }
                }

                // Prepare preferred locations as comma-separated string
                StringBuilder locations = new StringBuilder();
                for (int j = 1; j <= app.getPreferredLocations().getNumberOfEntries(); j++) {
                    locations.append(app.getPreferredLocations().getEntry(j));
                    if (j < app.getPreferredLocations().getNumberOfEntries()) {
                        locations.append(", ");
                    }
                }

                // Calculate match percentage (CGPA + skills + location)
                double matchPercentage = calculateMatchPercentage(app, job);

                // Print each matched applicant's data
                System.out.printf("| %-3d | %-20s | %-25s | %-18s | %-5.2f | %-30s | %-25s | %-25s | %-25s | %-15.2f |%n",
                        i,
                        app.getName(),
                        app.getEmail(),
                        app.getPhone(),
                        app.getCgpa(),
                        shortenString(skills.toString(), 30),
                        shortenString(locations.toString(), 25),
                        (job.getCompany() != null ? job.getCompany().getName() : "Unknown"),
                        shortenString(job.getTitle(), 25),
                        matchPercentage);
            }

            System.out.println("+----+----------------------+---------------------------+-------------------+-------+-------------------------------+----------------------------+-------------------------+--------------------------+-----------------+");
        } else {
            System.out.println("No matched applicants.\n");
        }
    }

    private static void displayUnmatchedApplicants(ListInterface<Applicant> unmatchedList, Job job) {
        if (unmatchedList.getNumberOfEntries() > 0) {
            System.out.println("\nUnmatched Applicants:");

            // Print table header (removing IC Number, similar to matched applicants)
            System.out.printf("| %-3s | %-20s | %-25s | %-18s | %-5s | %-30s | %-25s | %-25s | %-25s | %-15s |%n",
                    "No", "Name", "Email", "Phone", "CGPA", "Skills", "Preferred Places", "Company to Apply", "Job Title", "Match %");
            System.out.println("+----+----------------------+---------------------------+-------------------+-------+-------------------------------+----------------------------+-------------------------+--------------------------+-----------------+");

            for (int i = 1; i <= unmatchedList.getNumberOfEntries(); i++) {
                Applicant app = unmatchedList.getEntry(i);

                // Prepare skills as comma-separated string
                StringBuilder skills = new StringBuilder();
                for (int j = 1; j <= app.getSkills().getNumberOfEntries(); j++) {
                    skills.append(app.getSkills().getEntry(j).getSkillTitle());
                    if (j < app.getSkills().getNumberOfEntries()) {
                        skills.append(", ");
                    }
                }

                // Prepare preferred locations as comma-separated string
                StringBuilder locations = new StringBuilder();
                for (int j = 1; j <= app.getPreferredLocations().getNumberOfEntries(); j++) {
                    locations.append(app.getPreferredLocations().getEntry(j));
                    if (j < app.getPreferredLocations().getNumberOfEntries()) {
                        locations.append(", ");
                    }
                }

                // Calculate match percentage (CGPA + skills + location)
                double matchPercentage = calculateMatchPercentage(app, job);

                // Print each unmatched applicant's data
                System.out.printf("| %-3d | %-20s | %-25s | %-18s | %-5.2f | %-30s | %-25s | %-25s | %-25s | %-15.2f |%n",
                        i,
                        app.getName(),
                        app.getEmail(),
                        app.getPhone(),
                        app.getCgpa(),
                        shortenString(skills.toString(), 30),
                        shortenString(locations.toString(), 25),
                        (job.getCompany() != null ? job.getCompany().getName() : "Unknown"),
                        shortenString(job.getTitle(), 25),
                        matchPercentage);
            }

            System.out.println("+----+----------------------+---------------------------+-------------------+-------+-------------------------------+----------------------------+-------------------------+--------------------------+-----------------+");
        } else {
            System.out.println("No unmatched applicants.\n");
        }
    }

    public void showMatchingSummary(ListInterface<Applicant> applicants) {
        if (jobList == null || applicants == null || jobList.getNumberOfEntries() == 0 || applicants.getNumberOfEntries() == 0) {
            System.out.println("Job list or Applicant list is empty. Exiting...");
            return;
        }

        System.out.println("\n=== Matching Summary for All Jobs ===");
        System.out.printf("%-5s %-30s %-15s %-15s%n", "No.", "Job Title", "Matched", "Not Matched");
        System.out.println("--------------------------------------------------------");

        int totalApplicants = applicants.getNumberOfEntries();
        int highestMatchCount = Integer.MIN_VALUE;
        int lowestMatchCount = Integer.MAX_VALUE;
        Job highestMatchedJob = null;
        Job lowestMatchedJob = null;

        double totalCGPA = 0.0;
        int cgpaCount = 0;
        double highestMatchedCGPA = -1;
        double lowestMatchedCGPA = 5;
        double highestUnmatchedCGPA = -1;
        double lowestUnmatchedCGPA = 5;

        ListInterface<Applicant> matchedList = new DoublyLinkedList<>();
        ListInterface<Applicant> unmatchedList = new DoublyLinkedList<>();

        for (int i = 1; i <= jobList.getNumberOfEntries(); i++) {
            Job job = jobList.getEntry(i);

            // Get matched applicants for this job
            ListInterface<Applicant> matchedApplicants = getMatchedApplicants(job, applicants);

            int matchedCount = matchedApplicants.getNumberOfEntries();
            int unmatchedCount = totalApplicants - matchedCount;

            System.out.printf("%-5d %-30s %-15d %-15d%n",
                    i, job.getTitle(), matchedCount, unmatchedCount);

            // Track most and least matched jobs
            if (matchedCount > highestMatchCount) {
                highestMatchCount = matchedCount;
                highestMatchedJob = job;
            }
            if (matchedCount < lowestMatchCount) {
                lowestMatchCount = matchedCount;
                lowestMatchedJob = job;
            }

            // Analytics - Matched Applicants
            for (int j = 1; j <= matchedApplicants.getNumberOfEntries(); j++) {
                Applicant applicant = matchedApplicants.getEntry(j);
                if (applicant.getCgpa() >= 0) {
                    double cgpa = applicant.getCgpa();
                    totalCGPA += cgpa;
                    cgpaCount++;

                    if (cgpa > highestMatchedCGPA) {
                        highestMatchedCGPA = cgpa;
                    }
                    if (cgpa < lowestMatchedCGPA) {
                        lowestMatchedCGPA = cgpa;
                    }

                    matchedList.add(applicant);
                }
            }
        }

        // Analytics - Unmatched Applicants
        for (int k = 1; k <= applicants.getNumberOfEntries(); k++) {
            Applicant applicant = applicants.getEntry(k);

            boolean isMatched = false;
            for (int m = 1; m <= matchedList.getNumberOfEntries(); m++) {
                if (matchedList.getEntry(m).equals(applicant)) {
                    isMatched = true;
                    break;
                }
            }

            if (!isMatched) {
                unmatchedList.add(applicant);
                if (applicant.getCgpa() >= 0) {
                    double cgpa = applicant.getCgpa();
                    if (cgpa > highestUnmatchedCGPA) {
                        highestUnmatchedCGPA = cgpa;
                    }
                    if (cgpa < lowestUnmatchedCGPA) {
                        lowestUnmatchedCGPA = cgpa;
                    }
                }
            }
        }

        // Display final analytics
        System.out.println("\n=== Matching Analytics Summary ===");
        System.out.println("Total Applicants: " + totalApplicants);

        if (highestMatchedJob != null) {
            System.out.println("Job with Most Matches: " + highestMatchedJob.getTitle() + " (" + highestMatchCount + " matches)");
        }
        if (lowestMatchedJob != null) {
            System.out.println("Job with Least Matches: " + lowestMatchedJob.getTitle() + " (" + lowestMatchCount + " matches)");
        }

        displayAnalytics(applicants, matchedList, unmatchedList, totalCGPA, cgpaCount, highestMatchedCGPA, lowestMatchedCGPA, highestUnmatchedCGPA, lowestUnmatchedCGPA);
    }

    private static void displayAnalytics(ListInterface<Applicant> applicants, ListInterface<Applicant> matchedList,
            ListInterface<Applicant> unmatchedList, double totalCGPA, int cgpaCount,
            double highestMatchedCGPA, double lowestMatchedCGPA,
            double highestUnmatchedCGPA, double lowestUnmatchedCGPA) {
        System.out.println("\n--- Detailed Summary ---");
        System.out.println("Total Applicants: " + applicants.getNumberOfEntries());
        System.out.println("Total Matched: " + matchedList.getNumberOfEntries());
        System.out.println("Total Unmatched: " + unmatchedList.getNumberOfEntries());

        if (cgpaCount > 0) {
            System.out.printf("Average CGPA: %.2f\n", totalCGPA / cgpaCount);
        }

        if (matchedList.getNumberOfEntries() > 0) {
            System.out.printf("Highest CGPA among matched applicants: %.2f\n", highestMatchedCGPA);
            System.out.printf("Lowest CGPA among matched applicants: %.2f\n", lowestMatchedCGPA);
        } else {
            System.out.println("No matched applicants to display CGPA range.");
        }

        if (unmatchedList.getNumberOfEntries() > 0) {
            System.out.printf("Highest CGPA among unmatched applicants: %.2f\n", highestUnmatchedCGPA);
            System.out.printf("Lowest CGPA among unmatched applicants: %.2f\n", lowestUnmatchedCGPA);
        } else {
            System.out.println("No unmatched applicants to display CGPA range.");
        }
    }

    private static String shortenString(String str, int maxLength) {
        if (str.length() <= maxLength) {
            return str;
        } else {
            return str.substring(0, maxLength) + "...";
        }
    }

    private static double calculateMatchPercentage(Applicant app, Job job) {
        int matchScore = 0;
        int totalCriteria = 0;  // Keep track of the total criteria that could be met.

        // Check CGPA match (must be above 3.0)
        if (app.getCgpa() >= 3.0) {
            matchScore++;
        }
        totalCriteria++;  // Increment totalCriteria for CGPA check

        // Check skill match
        boolean hasRequiredSkill = false;
        for (int i = 1; i <= app.getSkills().getNumberOfEntries(); i++) {
            Skill skill = app.getSkills().getEntry(i);
            String skillTitle = skill.getSkillTitle();
            if (job.getRequiredSkills().contains(skillTitle)) {
                hasRequiredSkill = true;
                break;
            }
        }
        if (hasRequiredSkill) {
            matchScore++;
        }
        totalCriteria++;  // Increment totalCriteria for skill check

        // Check location match
        boolean locationMatch = false;
        for (int i = 1; i <= app.getPreferredLocations().getNumberOfEntries(); i++) {
            String preferredLocation = app.getPreferredLocations().getEntry(i);
            if (preferredLocation.equalsIgnoreCase(job.getLocation())) {
                locationMatch = true;
                break;
            }
        }
        if (locationMatch) {
            matchScore++;
        }
        totalCriteria++;  // Increment totalCriteria for location check

        // Calculate match percentage
        double matchPercentage = ((double) matchScore / totalCriteria) * 100;

        // Round match percentage to 2 decimal places
        matchPercentage = Math.round(matchPercentage * 100.0) / 100.0;

        return matchPercentage;
    }
}
