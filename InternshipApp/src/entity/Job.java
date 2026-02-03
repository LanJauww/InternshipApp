package entity;

import adt.DoublyLinkedList;
import adt.ListInterface;

public class Job {

    private static int jobCounter = 1;
    private String jobId;
    private String title;
    private Company company;
    private String location;
    private double salary;
    private int experienceRequired;
    private double requiredCgpa;
    private int internshipPeriodYears;
    private String interviewDuration;
    private String interviewStartDateTime;
    private ListInterface<String> requiredSkills;

    public Job(String title, Company company, String location, double salary, int experienceRequired,
            double requiredCgpa, int internshipPeriodYears, String interviewDuration, String interviewStartDateTime) {
        this.jobId = generateJobId();
        this.title = title;
        this.company = company;
        this.location = location;
        this.salary = salary;
        this.experienceRequired = experienceRequired;
        this.requiredCgpa = requiredCgpa;
        this.internshipPeriodYears = internshipPeriodYears;
        this.interviewDuration = interviewDuration;
        this.interviewStartDateTime = interviewStartDateTime;
        this.requiredSkills = new DoublyLinkedList<>();
    }

    public String getJobId() {
        return jobId;
    }

    public String getTitle() {
        return title;
    }

    public Company getCompany() {
        return company;
    }

    public String getLocation() {
        return location;
    }

    public double getSalary() {
        return salary;
    }

    public int getExperienceRequired() {
        return experienceRequired;
    }

    public double getRequiredCgpa() {
        return requiredCgpa;
    }

    public int getInternshipPeriodYears() {
        return internshipPeriodYears;
    }

    public String getInterviewDuration() {
        return interviewDuration;
    }

    public String getInterviewStartDateTime() {
        return interviewStartDateTime;
    }

    public ListInterface<String> getRequiredSkills() {
        return requiredSkills;
    }

    public void addSkill(String skill) {
        requiredSkills.add(skill);
    }

    public void setInterviewStartDateTime(String interviewStartDateTime) {
        this.interviewStartDateTime = interviewStartDateTime;
    }

    public void setInterviewDuration(String interviewDuration) {
        this.interviewDuration = interviewDuration;
    }

    private static String generateJobId() {
        String id = String.format("JOB-%06d", jobCounter);
        jobCounter++;
        return id;
    }

    @Override
    public String toString() {
        StringBuilder skillList = new StringBuilder();
        if (!requiredSkills.isEmpty()) {
            for (int i = 1; i <= requiredSkills.getNumberOfEntries(); i++) {
                skillList.append(requiredSkills.getEntry(i));
                if (i < requiredSkills.getNumberOfEntries()) {
                    skillList.append(", ");
                }
            }
        } else {
            skillList.append("None");
        }

        return String.format(
                "\n========================================\n"
                + " Job ID           : %s\n"
                + " Title            : %s\n"
                + " Company          : %s\n"
                + " Location         : %s\n"
                + " Salary           : RM %.2f\n"
                + " Experience Req.  : %d years\n"
                + " Minimum CGPA     : %.2f\n"
                + " Internship Req.  : %d year(s)\n"
                + " Interview Time   : %s\n"
                + " Interview Date   : %s\n"
                + " Required Skills  : %s\n"
                + "========================================\n",
                jobId, title, company.getName(), location, salary, experienceRequired, requiredCgpa,
                internshipPeriodYears, interviewDuration, interviewStartDateTime, skillList
        );
    }
}
