package dao;

import adt.DoublyLinkedList;
import adt.ListInterface;
import entity.*;

public class InterviewInitializer {

    public ListInterface<InterviewSchedule> initializeRatedInterviews(ListInterface<Job> jobList) {
        ListInterface<InterviewSchedule> list = new DoublyLinkedList<>();

        ListInterface<Skill> emptySkills = new DoublyLinkedList<>();
        ListInterface<String> emptyLocations = new DoublyLinkedList<>();

        Applicant a1 = new Applicant("A9001", "Raymond Chua", "raymond@example.com", "12345678", "Software", 3.1, "UM", emptySkills, emptyLocations);
        Applicant a2 = new Applicant("A9002", "Sarah Wong", "sarah@example.com", "23456789", "Finance", 3.6, "UTAR", emptySkills, emptyLocations);
        Applicant a3 = new Applicant("A9003", "Lucas Goh", "lucas@example.com", "34567890", "Education", 3.0, "UUM", emptySkills, emptyLocations);
        Applicant a4 = new Applicant("A9004", "Elaine Tan", "elaine@example.com", "45678901", "Retail", 3.8, "UKM", emptySkills, emptyLocations);
        Applicant a5 = new Applicant("A9005", "Daniel Teo", "daniel@example.com", "56789012", "Tech", 3.2, "MMU", emptySkills, emptyLocations);

        Applicant[] pastApplicants = { a1, a2, a3, a4, a5 };

        for (int i = 0; i < 20 && i < jobList.getNumberOfEntries(); i++) {
            Job job = jobList.getEntry(i + 1);
            Applicant applicant = pastApplicants[i % pastApplicants.length];

            InterviewSchedule schedule = new InterviewSchedule(applicant, job);
            schedule.setRating(70 + (i % 30)); // Ratings between 70 and 99
            schedule.setStatus("Completed");
            schedule.setBookedTime(java.time.LocalDateTime.now().minusDays(10 + i));
            list.add(schedule);
        }

        return list;
    }
}
