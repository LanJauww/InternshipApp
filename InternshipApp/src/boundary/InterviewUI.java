package boundary;

import adt.*;
import control.InterviewControl;
import control.MatchingEngine;
import entity.*;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class InterviewUI {

    private final InterviewControl interviewControl;
    private final ListInterface<Company> companyList;
    private final ListInterface<Job> jobList;
    private final Scanner sc = new Scanner(System.in);
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm a (EEEE)");

    public InterviewUI(InterviewControl interviewControl, ListInterface<Company> companyList, ListInterface<Job> jobList) {
        this.interviewControl = interviewControl;
        this.companyList = companyList;
        this.jobList = jobList;
    }

    public void runInterviewMenu() {
        int choice;
        do {
            System.out.println("\n=== Interview Scheduling Menu ===");
            System.out.println("1. View & Filter Available Interview Jobs");
            System.out.println("2. Schedule Interview for Matched Applicant");
            System.out.println("3. Add Interview Slot for Existing Company");
            System.out.println("4. Update Interview Time");
            System.out.println("5. Remove Interview Slot");
            System.out.println("6. Rate Completed Interviews");
            System.out.println("7. Interview Report");
            System.out.println("0. Return to Main Menu");

            choice = getIntInput("Enter your choice: ", 0, 7);

            switch (choice) {
                case 1:
                    viewAndFilterAvailableJobs();
                    break;
                case 2:
                    scheduleInterviewForMatchedApplicant();
                    break;
                case 3:
                    addInterviewSlotForExistingCompany();
                    break;
                case 4:
                    updateInterviewSlot();
                    break;
                case 5:
                    deleteInterviewSlot();
                    break;
                case 6:
                    rateInterview();
                    break;
                case 7:
                    viewRatedInterviews();
                    break;
                case 0:
                    System.out.println("Returning to Main Menu...");
                    break;
                default:
                    System.out.println(" Invalid option. Please try again.");
            }
        } while (choice != 0);
    }

    public void viewAndFilterAvailableJobs() {
        System.out.println("\n=== View & Filter Interview Jobs ===");
        System.out.println("1. View All");
        System.out.println("2. Filter by Company Name");
        System.out.println("3. Filter by Job Title");
        int filterChoice = getIntInput("Select an option: ", 1, 3);

        boolean found = false;
        String keyword = "";

        if (filterChoice != 1) {
            System.out.print("Enter keyword: ");
            keyword = sc.nextLine().toLowerCase();
        }

        System.out.println("\n--- Interview Job Listings ---");

        for (int i = 1; i <= jobList.getNumberOfEntries(); i++) {
            Job job = jobList.getEntry(i);
            InterviewSchedule iv = interviewControl.getInterviewByJob(job);
            String status = iv != null ? getStatus(iv) : "Available";

            boolean match = true;

            if (filterChoice == 2) {
                match = job.getCompany().getName().toLowerCase().contains(keyword);
            } else if (filterChoice == 3) {
                match = job.getTitle().toLowerCase().contains(keyword);
            }

            if (match) {
                found = true;
                System.out.printf("%d. %-25s @ %-20s | %-30s | Status: %s\n",
                        i, job.getTitle(), job.getCompany().getName(),
                        job.getInterviewStartDateTime(), status);
            }
        }

        if (!found) {
            System.out.println(" No matching interview jobs found.");
        }
    }

    private String getStatus(InterviewSchedule iv) {
        if ("Removed".equalsIgnoreCase(iv.getStatus())) {
            return "Removed";
        }

        if (iv.getRating() >= 0) {
            return "Completed";
        }

        if (iv.getBookedTime() != null) {
            long minutesSinceBooked = Duration.between(iv.getBookedTime(), LocalDateTime.now()).toMinutes();
            if (minutesSinceBooked >= 1) {
                return "Rating";
            }
            return "Ongoing";
        }

        return "Available";
    }

    public void deleteInterviewSlot() {
        ListInterface<Job> jobs = interviewControl.getAllJobs();
        for (int i = 1; i <= jobs.getNumberOfEntries(); i++) {
            Job job = jobs.getEntry(i);
            try {
                LocalDateTime scheduled = LocalDateTime.parse(job.getInterviewStartDateTime(), formatter);
                if (Duration.between(LocalDateTime.now(), scheduled).toHours() >= 24) {
                    System.out.printf("%d. %s at %s\n", i, job.getTitle(), job.getInterviewStartDateTime());
                }
            } catch (Exception ignored) {
            }
        }

        int index = getIntInput("Select interview to remove: ", 1, jobList.getNumberOfEntries());
        Job job = jobList.getEntry(index);
        InterviewSchedule existing = interviewControl.getInterviewByJob(job);

        if (existing != null) {
            existing.setStatus("Removed");
        } else {
            InterviewSchedule placeholder = new InterviewSchedule(null, job);
            placeholder.setStatus("Removed");
            interviewControl.addSchedule(placeholder);
        }
        System.out.println(" Interview marked as removed.");
    }

    public void rateInterview() {
        ListInterface<InterviewSchedule> list = interviewControl.getInterviewList();
        ListInterface<InterviewSchedule> ratingList = new DoublyLinkedList<>();

        for (int i = 1; i <= list.getNumberOfEntries(); i++) {
            InterviewSchedule s = list.getEntry(i);
            if ("Rating".equals(getStatus(s))) {
                ratingList.add(s);
            }
        }

        if (ratingList.isEmpty()) {
            System.out.println(" No interviews waiting for rating.");
            return;
        }

        for (int i = 1; i <= ratingList.getNumberOfEntries(); i++) {
            InterviewSchedule s = ratingList.getEntry(i);
            System.out.printf("%d. %s @ %s (%s)\n", i, s.getApplicant().getName(), s.getJob().getTitle(), s.getScheduledTime());
        }

        int choice = getIntInput("Select interview to rate: ", 1, ratingList.getNumberOfEntries());
        InterviewSchedule selected = ratingList.getEntry(choice);

        double rating = getDoubleInput("Enter rating (0–100): ", 0, 100);
        selected.setRating(rating);
        selected.setStatus("Completed");
        System.out.println(" Interview rated.");
    }

    public void updateInterviewSlot() {
        ListInterface<Job> jobs = interviewControl.getAllJobs();
        for (int i = 1; i <= jobs.getNumberOfEntries(); i++) {
            Job job = jobs.getEntry(i);
            try {
                LocalDateTime scheduled = LocalDateTime.parse(job.getInterviewStartDateTime(), formatter);
                if (Duration.between(LocalDateTime.now(), scheduled).toHours() >= 24) {
                    System.out.printf("%d. %s @ %s\n", i, job.getTitle(), job.getInterviewStartDateTime());
                }
            } catch (Exception ignored) {
            }
        }

        int index = getIntInput("Select interview to update: ", 1, jobList.getNumberOfEntries());
        Job job = jobList.getEntry(index);

        LocalDateTime scheduled = LocalDateTime.parse(job.getInterviewStartDateTime(), formatter);
        if (Duration.between(LocalDateTime.now(), scheduled).toHours() < 24) {
            System.out.println(" Can only update interview at least 1 day before.");
            return;
        }

        System.out.print("Enter new date/time (e.g. 2025-06-12 10:00 AM (Wednesday)): ");
        String newDate = sc.nextLine();
        System.out.print("Enter new duration (e.g. 45 minutes): ");
        String newDuration = sc.nextLine();

        job.setInterviewStartDateTime(newDate);
        job.setInterviewDuration(newDuration);
        System.out.println(" Interview updated.");
    }

    public void addInterviewSlotForExistingCompany() {
        System.out.println("\n=== Add Interview Slot ===");
        for (int i = 1; i <= companyList.getNumberOfEntries(); i++) {
            Company c = companyList.getEntry(i);
            System.out.println(i + ". " + c.getName() + " (" + c.getLocation() + ")");
        }

        int index = getIntInput("Select a company (1-" + companyList.getNumberOfEntries() + "): ", 1, companyList.getNumberOfEntries());
        Company selected = companyList.getEntry(index);

        if (selected == null) {
            System.out.println(" Company not found.");
            return;
        }

        System.out.print("Enter date (yyyy-MM-dd): ");
        String date = sc.nextLine();

        System.out.print("Enter time (hh:mm AM/PM): ");
        String time = sc.nextLine();

        LocalDateTime dateTime = LocalDateTime.parse(date + " " + time, DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm a"));
        String formatted = dateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm a (EEEE)"));

        for (int i = 1; i <= jobList.getNumberOfEntries(); i++) {
            Job job = jobList.getEntry(i);
            if (job.getCompany().equals(selected)
                    && job.getInterviewStartDateTime().equalsIgnoreCase(time)) {
                System.out.println(" Slot already exists.");
                return;
            }
        }

        System.out.print("Job Title: ");
        String jobTitle = sc.nextLine();
        double salary = getDoubleInput("Salary: ", 0, Double.MAX_VALUE);
        int exp = getIntInput("Experience Required (years): ", 0, 50);
        double cgpa = getDoubleInput("Min CGPA: ", 0.0, 4.0);
        int intern = getIntInput("Internship Period (years): ", 0, 10);
        System.out.print("Duration (e.g. 45 minutes): ");
        String duration = sc.nextLine();

        Job job = new Job(jobTitle, selected, selected.getLocation(), salary, exp, cgpa, intern, duration, formatted);
        jobList.add(job);
        System.out.println(" Slot added for " + jobTitle + " at " + selected.getName());
    }

    public void scheduleInterviewForMatchedApplicant() {
        ListInterface<Applicant> allApplicants = interviewControl.getAllApplicants();
        ListInterface<Applicant> matchedApplicants = new DoublyLinkedList<>();

        for (int i = 1; i <= allApplicants.getNumberOfEntries(); i++) {
            Applicant app = allApplicants.getEntry(i);
            for (int j = 1; j <= jobList.getNumberOfEntries(); j++) {
                Job job = jobList.getEntry(j);
                if (MatchingEngine.isMatched(app, job)) {
                    matchedApplicants.add(app);
                    break;
                }
            }
        }

        if (matchedApplicants.isEmpty()) {
            System.out.println("❌ No matched applicants.");
            return;
        }

        for (int i = 1; i <= matchedApplicants.getNumberOfEntries(); i++) {
            Applicant a = matchedApplicants.getEntry(i);
            System.out.println(i + ". " + a.getName() + " | CGPA: " + a.getCgpa());
        }

        int selectedIdx = getIntInput("Select applicant: ", 1, matchedApplicants.getNumberOfEntries());
        Applicant selectedApplicant = matchedApplicants.getEntry(selectedIdx);

        ListInterface<Job> matchedJobs = new DoublyLinkedList<>();
        for (int i = 1; i <= jobList.getNumberOfEntries(); i++) {
            Job job = jobList.getEntry(i);
            InterviewSchedule existingSchedule = interviewControl.getInterviewByJob(job);
            boolean isRemoved = existingSchedule != null && "Removed".equalsIgnoreCase(existingSchedule.getStatus());

            if (MatchingEngine.isMatched(selectedApplicant, job) && !isRemoved) {
                matchedJobs.add(job);
                System.out.println(matchedJobs.getNumberOfEntries() + ". " + job.getTitle()
                        + " @ " + job.getCompany().getName() + " | " + job.getInterviewStartDateTime());
            }
        }

        if (matchedJobs.isEmpty()) {
            System.out.println("❌ No matched jobs found for this applicant.");
            return;
        }

        int jobChoice = getIntInput("Select job: ", 1, matchedJobs.getNumberOfEntries());
        Job selectedJob = matchedJobs.getEntry(jobChoice);

        InterviewSchedule existingSchedule = interviewControl.getInterviewByJob(selectedJob);
        if (existingSchedule != null && "Removed".equalsIgnoreCase(existingSchedule.getStatus())) {
            System.out.println("❌ This interview slot has been removed and cannot be scheduled.");
            return;
        }

        InterviewSchedule schedule = new InterviewSchedule(selectedApplicant, selectedJob);
        interviewControl.addSchedule(schedule);

        System.out.println("✅ Interview scheduled for " + selectedApplicant.getName()
                + " at " + selectedJob.getCompany().getName() + " for job "
                + selectedJob.getTitle() + " on " + selectedJob.getInterviewStartDateTime());
    }

    public void viewRatedInterviews() {
        ListInterface<InterviewSchedule> all = interviewControl.getInterviewList();
        ListInterface<InterviewSchedule> rated = new DoublyLinkedList<>();

        for (int i = 1; i <= all.getNumberOfEntries(); i++) {
            InterviewSchedule s = all.getEntry(i);
            if (s.getRating() >= 0) {
                rated.add(s);
            }
        }

        if (rated.isEmpty()) {
            System.out.println("No interviews have been rated yet.");
            return;
        }

        for (int i = 1; i < rated.getNumberOfEntries(); i++) {
            for (int j = 1; j <= rated.getNumberOfEntries() - i; j++) {
                if (rated.getEntry(j).getRating() < rated.getEntry(j + 1).getRating()) {
                    InterviewSchedule temp = rated.getEntry(j);
                    rated.replace(j, rated.getEntry(j + 1));
                    rated.replace(j + 1, temp);
                }
            }
        }

        System.out.println("\n====================== Rated Interviews ======================");
        System.out.printf("%-4s %-20s %-25s %-20s %-10s\n", "No.", "Applicant", "Job Title", "Company", "Rating");
        System.out.println("--------------------------------------------------------------------------");

        for (int i = 1; i <= rated.getNumberOfEntries(); i++) {
            InterviewSchedule s = rated.getEntry(i);
            System.out.printf("%-4d %-20s %-25s %-20s %-10.2f\n",
                    i,
                    s.getApplicant() != null ? s.getApplicant().getName() : "N/A",
                    s.getJob().getTitle(),
                    s.getJob().getCompany().getName(),
                    s.getRating());
        }

        System.out.println("==========================================================================");
    }

    private int getIntInput(String prompt, int min, int max) {
        int input;
        while (true) {
            System.out.print(prompt);
            try {
                input = Integer.parseInt(sc.nextLine());
                if (input >= min && input <= max) {
                    return input;
                }
                System.out.printf(" Please enter a number between %d and %d.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
            }
        }
    }

    private double getDoubleInput(String prompt, double min, double max) {
        double input;
        while (true) {
            System.out.print(prompt);
            try {
                input = Double.parseDouble(sc.nextLine());
                if (input >= min && input <= max) {
                    return input;
                }
                System.out.printf("Please enter a number between %.1f and %.1f.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid decimal number.");
            }
        }
    }
}
