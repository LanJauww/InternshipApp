package entity;

import adt.ListInterface;

public class Applicant {
    private String applicantID;
    private String name;
    private String email;
    private String phone;
    private String fieldOfStudy;
    private double cgpa;
    private String university;
    private ListInterface<Skill> skills;
    private ListInterface<String> preferredLocations;

    public Applicant(String applicantID, String name, String email, String phone,
                     String fieldOfStudy, double cgpa, String university,
                     ListInterface<Skill> skills, ListInterface<String> preferredLocations) {
        this.applicantID = applicantID;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.fieldOfStudy = fieldOfStudy;
        this.cgpa = cgpa;
        this.university = university;
        this.skills = skills;
        this.preferredLocations = preferredLocations;
    }

    // Getters
    public String getApplicantID() {
        return applicantID;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getFieldOfStudy() {
        return fieldOfStudy;
    }

    public double getCgpa() {
        return cgpa;
    }

    public String getUniversity() {
        return university;
    }

    public ListInterface<Skill> getSkills() {
        return skills;
    }
    public ListInterface<String> getPreferredLocations() {
        return preferredLocations;
    }
    
    
    @Override
    public String toString() {
        return "ID: " + applicantID + ", Name: " + name + ", Email: " + email +
               ", Phone: " + phone + ", Field: " + fieldOfStudy + ", CGPA: " + cgpa +
               ", University: " + university;
    }
}
