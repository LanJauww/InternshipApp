package control;

import adt.ListInterface;
import adt.DoublyLinkedList;
import entity.Applicant;
import entity.InterviewSchedule;
import entity.Job;

public class InterviewControl {

    private ListInterface<InterviewSchedule> interviewList;
    private ListInterface<Job> jobList;
    private ListInterface<Applicant> applicantList;

    public InterviewControl(ListInterface<Job> jobList, ListInterface<Applicant> applicantList, ListInterface<InterviewSchedule> interviewList) {
        this.jobList = jobList;
        this.applicantList = applicantList;
        this.interviewList = interviewList != null ? interviewList : new DoublyLinkedList<>();
    }

    public void loadRatedInterviews(ListInterface<InterviewSchedule> ratedInterviews) {
        for (int i = 1; i <= ratedInterviews.getNumberOfEntries(); i++) {
            InterviewSchedule schedule = ratedInterviews.getEntry(i);
            this.interviewList.add(schedule);
        }
    }

    public void addSchedule(InterviewSchedule schedule) {
        interviewList.add(schedule);
    }

    public ListInterface<InterviewSchedule> getInterviewList() {
        return interviewList;
    }

    public void displayAllSchedules() {
        if (interviewList.isEmpty()) {
            System.out.println("No interviews have been scheduled yet.");
            return;
        }

        System.out.println("\n--- Scheduled Interview Slots ---");
        for (int i = 1; i <= interviewList.getNumberOfEntries(); i++) {
            System.out.println(interviewList.getEntry(i));
            System.out.println("------------------------");
        }
    }

    public void displayAvailableJobInterviewSlots() {
        System.out.println("\n--- Available Interview Time Slots ---");
        for (int i = 1; i <= jobList.getNumberOfEntries(); i++) {
            Job job = jobList.getEntry(i);
            System.out.printf("%2d. %-25s @ %-20s | %s\n",
                    i, job.getTitle(), job.getCompany().getName(), job.getInterviewStartDateTime());
        }
    }

    public Job getJobByIndex(int index) {
        if (index >= 1 && index <= jobList.getNumberOfEntries()) {
            return jobList.getEntry(index);
        }
        return null;
    }

    public ListInterface<Applicant> getAllApplicants() {
        return this.applicantList;
    }

    public void addApplicant(Applicant applicant) {
        applicantList.add(applicant);
    }

    public ListInterface<Applicant> getSuccessfulApplicants() {
        bubbleSortInterviewByScore();

        ListInterface<Applicant> successful = new DoublyLinkedList<>();
        for (int i = 1; i <= interviewList.getNumberOfEntries(); i++) {
            InterviewSchedule schedule = interviewList.getEntry(i);
            if (schedule.getScore() >= 70) {
                successful.add(schedule.getApplicant());
            }
        }
        return successful;
    }

    private void bubbleSortInterviewByScore() {
        int n = interviewList.getNumberOfEntries();
        for (int i = 1; i < n; i++) {
            for (int j = 1; j <= n - i; j++) {
                InterviewSchedule current = interviewList.getEntry(j);
                InterviewSchedule next = interviewList.getEntry(j + 1);
                if (current.getScore() < next.getScore()) {
                    interviewList.replace(j, next);
                    interviewList.replace(j + 1, current);
                }
            }
        }
    }

    public void removeJob(Job job) {
        for (int i = 1; i <= jobList.getNumberOfEntries(); i++) {
            if (jobList.getEntry(i).equals(job)) {
                jobList.remove(i);
                break;
            }
        }
    }

    public InterviewSchedule getInterviewByJob(Job job) {
        for (int i = 1; i <= interviewList.getNumberOfEntries(); i++) {
            InterviewSchedule schedule = interviewList.getEntry(i);
            if (schedule.getJob() == job || schedule.getJob().equals(job)) {
                return schedule;
            }
        }
        return null;
    }

    public ListInterface<Job> getAllJobs() {
        return this.jobList;
    }
}
