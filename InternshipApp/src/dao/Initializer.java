package dao;

import adt.*;
import dao.*;
import entity.*;

public class Initializer {

    private ListInterface<Company> companyList = new DoublyLinkedList<>();
    private ListInterface<Job> jobList = new DoublyLinkedList<>();
    private ListInterface<Skill> skillList = new DoublyLinkedList<>();
    private ListInterface<Applicant> applicantList = new DoublyLinkedList<>();
    private ListInterface<InterviewSchedule> interviewList = new DoublyLinkedList<>();

    public Initializer() {
        CompanyInitializer IniCompany = new CompanyInitializer();
        companyList = IniCompany.initializeCompanies();

        JobInitializer IniJob = new JobInitializer();
        jobList = IniJob.initializeJobs(companyList);

        SkillInitializer iniSkill = new SkillInitializer();
        skillList = iniSkill.initializeSkills();

        ApplicantInitializer iniApplicant = new ApplicantInitializer();
        applicantList = iniApplicant.initializeApplicants();

        InterviewInitializer ratedList = new InterviewInitializer();
        interviewList = ratedList.initializeRatedInterviews(jobList);

    }

    public ListInterface<Company> getCompanyList() {
        return companyList;
    }

    public ListInterface<Job> getJobList() {
        return jobList;
    }

    public ListInterface<Skill> getSkillList() {
        return skillList;
    }

    public ListInterface<Applicant> getApplicantList() {
        return applicantList;
    }

    public ListInterface<InterviewSchedule> getInterviewList() {
        return interviewList;
    }
}