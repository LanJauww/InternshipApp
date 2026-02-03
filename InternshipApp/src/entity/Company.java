package entity;

import adt.DoublyLinkedList;
import adt.ListInterface;

public class Company {

    private String companyId;
    private String name;
    private String location;
    private String industry;
    private ListInterface<Job> jobPostings;
    private static int ComCounter = 1;

    public Company(String name, String location, String industry) {
        this.companyId = "COMP-" + generateComId();
        this.name = name;
        this.location = location;
        this.industry = industry;
        this.jobPostings = new DoublyLinkedList<>();
    }

    public String getCompanyId() {
        return companyId;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getIndustry() {
        return industry;
    }

    public ListInterface<Job> getJobPostings() {
        return jobPostings;
    }

    private static String generateComId() {
        String id = String.format("JOB-%06d", ComCounter);
        ComCounter++;
        return id;
    }

    @Override
    public String toString() {
        return "Company Name: " + name + ", Industry: " + industry + ", Location: " + location;
    }

    public ListInterface<Job> getJobs() {
        return jobPostings;
    }

}
