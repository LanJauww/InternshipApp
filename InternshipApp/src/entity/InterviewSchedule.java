package entity;

import java.time.LocalDateTime;

public class InterviewSchedule {

    private Applicant applicant;
    private String scheduledTime;
    private double score;             
    private double rating;            
    private String status;           
    private LocalDateTime bookedTime; 
    private Job job;

    public InterviewSchedule(Applicant applicant, Job job) {
        this.applicant = applicant;
        this.job = job;
        this.scheduledTime = job.getInterviewStartDateTime();
        this.score = Math.random() * 100;
        this.rating = -1;
        this.status = "Available";
        this.bookedTime = LocalDateTime.now();
    }

    public Applicant getApplicant() {
        return applicant;
    }

    public String getScheduledTime() {
        return scheduledTime;
    }

    public double getScore() {
        return score;
    }

    public double getRating() {
        return rating;
    }

    public String getStatus() {
        return status;
    }

    public Job getJob() {
        return job;
    }

    public LocalDateTime getBookedTime() {
        return bookedTime;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setBookedTime(LocalDateTime time) {
        this.bookedTime = time;
    }

    @Override
    public String toString() {
        return "Applicant: " + (applicant != null ? applicant.getName() : "N/A")
                + "\nJob Title: " + job.getTitle()
                + "\nCompany: " + job.getCompany().getName()
                + "\nIndustry: " + job.getCompany().getIndustry()
                + "\nInterview Time: " + scheduledTime
                + "\nScore: " + String.format("%.2f", score)
                + (rating >= 0 ? ("\nRating: " + String.format("%.2f", rating)) : "")
                + "\nStatus: " + status;
    }
}
