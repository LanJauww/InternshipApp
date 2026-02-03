package dao;

import adt.*;
import entity.*;

public class JobInitializer {

    public ListInterface<Job> initializeJobs(ListInterface<Company> companyList) {
        ListInterface<Job> jobList = new DoublyLinkedList<>();

        // Reuse the 5 companies
        Company c1 = companyList.getEntry(1); // Smart Networks
        Company c2 = companyList.getEntry(2); // NextGen Enterprises
        Company c3 = companyList.getEntry(3); // Asia Holdings
        Company c4 = companyList.getEntry(4); // Digital Group
        Company c5 = companyList.getEntry(5); // Techno Corp

        // Jobs for c1
        jobList.add(addJob("Software Engineer", c1, "Kuala Lumpur", 5500, 2, 3.0, 1, "45 minutes", "2025-05-12 10:00 AM (Monday)", "Java Programming"));
        jobList.add(addJob("Network Administrator", c1, "Kuala Lumpur", 5200, 3, 2.9, 1, "45 minutes", "2025-05-14 11:00 AM (Wednesday)", "Networking"));
        jobList.add(addJob("System Analyst", c1, "Kuala Lumpur", 5800, 4, 3.2, 1, "45 minutes", "2025-05-18 9:30 AM (Saturday)", "Systems Analysis"));
        jobList.add(addJob("Cloud Support Engineer", c1, "Cyberjaya", 5000, 2, 3.1, 1, "30 minutes", "2025-05-22 2:00 PM (Wednesday)", "Cloud Computing"));

        // Jobs for c2
        jobList.add(addJob("Education Consultant", c2, "Shah Alam", 4800, 1, 3.2, 0, "30 minutes", "2025-05-13 9:30 AM (Tuesday)", "Project Management"));
        jobList.add(addJob("Academic Advisor", c2, "Petaling Jaya", 4600, 1, 3.3, 0, "45 minutes", "2025-05-19 3:00 PM (Sunday)", "Strategic Planning"));
        jobList.add(addJob("Curriculum Developer", c2, "Shah Alam", 5200, 2, 3.5, 1, "45 minutes", "2025-05-25 11:00 AM (Saturday)", "Instructional Design"));
        jobList.add(addJob("Training Coordinator", c2, "Cyberjaya", 4700, 2, 3.1, 1, "30 minutes", "2025-05-28 10:00 AM (Tuesday)", "Leadership"));

        // Jobs for c3
        jobList.add(addJob("Finance Analyst", c3, "Cyberjaya", 6200, 3, 3.3, 1, "1 hour", "2025-05-14 11:00 AM (Wednesday)", "Financial Analysis"));
        jobList.add(addJob("Accountant", c3, "Kuala Lumpur", 5900, 2, 3.0, 1, "30 minutes", "2025-05-21 10:00 AM (Tuesday)", "Accounting"));
        jobList.add(addJob("Investment Advisor", c3, "Penang", 6800, 4, 3.5, 1, "45 minutes", "2025-05-26 3:30 PM (Monday)", "Investment Strategy"));
        jobList.add(addJob("Credit Risk Officer", c3, "Shah Alam", 6100, 3, 3.2, 1, "45 minutes", "2025-06-01 10:30 AM (Sunday)", "Risk Management"));

        // Jobs for c4
        jobList.add(addJob("Retail Manager", c4, "Petaling Jaya", 4500, 2, 2.8, 1, "30 minutes", "2025-05-15 2:00 PM (Thursday)", "Strategic Planning"));
        jobList.add(addJob("Store Supervisor", c4, "Johor Bahru", 4300, 2, 2.9, 1, "45 minutes", "2025-05-20 11:30 AM (Monday)", "Inventory Management"));
        jobList.add(addJob("Visual Merchandiser", c4, "Penang", 4700, 1, 3.0, 1, "30 minutes", "2025-05-24 10:00 AM (Friday)", "Creativity"));
        jobList.add(addJob("Customer Service Lead", c4, "Shah Alam", 4800, 1, 3.1, 0, "30 minutes", "2025-05-30 2:00 PM (Thursday)", "Customer Service"));

        // Jobs for c5
        jobList.add(addJob("Backend Developer", c5, "Johor Bahru", 5700, 2, 3.1, 1, "45 minutes", "2025-05-16 9:00 AM (Friday)", "Java Programming"));
        jobList.add(addJob("Full Stack Developer", c5, "Petaling Jaya", 6300, 3, 3.4, 1, "45 minutes", "2025-06-02 10:30 AM (Tuesday)", "Web Development"));
        jobList.add(addJob("UI/UX Designer", c5, "Cyberjaya", 5400, 2, 3.2, 1, "45 minutes", "2025-06-05 11:00 AM (Friday)", "UI/UX Design"));
        jobList.add(addJob("DevOps Engineer", c5, "Kuala Lumpur", 6500, 3, 3.4, 1, "45 minutes", "2025-06-07 9:00 AM (Sunday)", "DevOps"));
        jobList.add(addJob("Technical Support Engineer", c1, "Kuala Lumpur", 4900, 1, 3.0, 1, "30 minutes", "2025-06-08 9:00 AM", "Networking"));
        jobList.add(addJob("Mobile App Developer", c1, "Cyberjaya", 6000, 2, 3.3, 1, "45 minutes", "2025-06-10 10:30 AM", "Java Programming"));
        jobList.add(addJob("IT Consultant", c1, "Petaling Jaya", 6200, 3, 3.4, 1, "45 minutes", "2025-06-12 2:00 PM", "Systems Analysis"));
        jobList.add(addJob("Penetration Tester", c1, "Cyberjaya", 6700, 3, 3.5, 1, "45 minutes", "2025-06-14 11:00 AM", "Cybersecurity"));
        jobList.add(addJob("Technical Writer", c1, "Kuala Lumpur", 4500, 1, 3.0, 0, "30 minutes", "2025-06-16 3:30 PM", "Documentation"));
        jobList.add(addJob("AI Research Assistant", c1, "Kuala Lumpur", 7100, 4, 3.6, 1, "45 minutes", "2025-06-18 10:00 AM", "Machine Learning"));

        // More jobs for c2
        jobList.add(addJob("Training Specialist", c2, "Shah Alam", 4800, 1, 3.1, 1, "45 minutes", "2025-06-09 9:00 AM", "Instructional Design"));
        jobList.add(addJob("eLearning Developer", c2, "Cyberjaya", 5200, 2, 3.2, 1, "30 minutes", "2025-06-11 10:00 AM", "Multimedia Design"));
        jobList.add(addJob("Education Technologist", c2, "Penang", 5000, 2, 3.3, 1, "30 minutes", "2025-06-13 9:30 AM", "Technology Integration"));
        jobList.add(addJob("Language Coach", c2, "Johor Bahru", 4700, 1, 3.0, 0, "30 minutes", "2025-06-15 2:00 PM", "Communication"));
        jobList.add(addJob("Student Affairs Officer", c2, "Shah Alam", 4500, 1, 2.9, 0, "30 minutes", "2025-06-17 11:00 AM", "Counseling"));
        jobList.add(addJob("Academic Strategist", c2, "Petaling Jaya", 5300, 2, 3.4, 1, "45 minutes", "2025-06-19 10:00 AM", "Strategic Planning"));

        // More jobs for c3
        jobList.add(addJob("Auditor", c3, "Kuala Lumpur", 6100, 3, 3.3, 1, "45 minutes", "2025-06-20 11:30 AM", "Accounting"));
        jobList.add(addJob("Loan Officer", c3, "Shah Alam", 5800, 2, 3.2, 1, "30 minutes", "2025-06-21 2:30 PM", "Risk Management"));
        jobList.add(addJob("Financial Planner", c3, "Cyberjaya", 6400, 3, 3.5, 1, "45 minutes", "2025-06-22 3:00 PM", "Financial Analysis"));
        jobList.add(addJob("Payroll Specialist", c3, "Petaling Jaya", 5000, 2, 3.0, 1, "30 minutes", "2025-06-23 11:00 AM", "HR Software"));
        jobList.add(addJob("Market Research Analyst", c3, "Penang", 5700, 2, 3.1, 1, "45 minutes", "2025-06-24 9:00 AM", "Market Analysis"));
        jobList.add(addJob("Tax Consultant", c3, "Kuala Lumpur", 6200, 3, 3.4, 1, "45 minutes", "2025-06-25 10:30 AM", "Taxation"));

        // More jobs for c4
        jobList.add(addJob("Sales Floor Manager", c4, "Shah Alam", 4700, 2, 2.9, 1, "30 minutes", "2025-06-26 9:00 AM", "Retail Operations"));
        jobList.add(addJob("Inventory Analyst", c4, "Cyberjaya", 4900, 2, 3.0, 1, "30 minutes", "2025-06-27 10:00 AM", "Inventory Management"));
        jobList.add(addJob("Customer Experience Lead", c4, "Johor Bahru", 5100, 2, 3.2, 1, "30 minutes", "2025-06-28 11:00 AM", "Customer Service"));
        jobList.add(addJob("Regional Store Planner", c4, "Penang", 5600, 3, 3.3, 1, "45 minutes", "2025-06-29 1:00 PM", "Logistics"));
        jobList.add(addJob("Retail Data Analyst", c4, "Petaling Jaya", 5400, 2, 3.2, 1, "45 minutes", "2025-06-30 3:00 PM", "Data Analytics"));
        jobList.add(addJob("Retail Safety Officer", c4, "Kuala Lumpur", 4700, 1, 3.0, 0, "30 minutes", "2025-07-01 9:30 AM", "Compliance"));

        // More jobs for c5
        jobList.add(addJob("Frontend Developer", c5, "Kuala Lumpur", 6100, 2, 3.2, 1, "45 minutes", "2025-07-02 11:00 AM", "UI/UX Design"));
        jobList.add(addJob("Software Tester", c5, "Petaling Jaya", 5600, 2, 3.1, 1, "30 minutes", "2025-07-03 2:00 PM", "Testing"));
        jobList.add(addJob("Data Engineer", c5, "Cyberjaya", 6600, 3, 3.4, 1, "45 minutes", "2025-07-04 10:30 AM", "Database Management"));
        jobList.add(addJob("IT Security Analyst", c5, "Shah Alam", 6700, 3, 3.5, 1, "45 minutes", "2025-07-05 9:00 AM", "Cybersecurity"));
        jobList.add(addJob("Software Architect", c5, "Kuala Lumpur", 7200, 4, 3.6, 1, "45 minutes", "2025-07-06 11:00 AM", "System Design"));
        return jobList;
    }

    private Job addJob(String title, Company company, String location, double salary, int exp, double cgpa,
            int internYears, String duration, String datetime, String skill) {
        Job job = new Job(title, company, location, salary, exp, cgpa, internYears, duration, datetime);
        job.addSkill(skill);
        return job;
    }
}
