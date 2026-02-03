package control;

import boundary.*;
import dao.Initializer;
import utility.MessageUI;
import adt.ListInterface;
import entity.Applicant;
import entity.Company;
import entity.Job;
import entity.Skill;
import entity.InterviewSchedule;

import java.util.Scanner;

public class main {

    private Scanner sc;
    private ApplicantManager applicantManager;
    private ListInterface<Company> companyList;
    private ListInterface<Job> jobList;
    private ListInterface<Skill> skillList;
    private ListInterface<Applicant> applicantList;
    private ListInterface<InterviewSchedule> interviewList;
    private JobManager jobManager;
    

    public main() {
        this.sc = new Scanner(System.in);
        this.applicantManager = new ApplicantManager();
        Initializer initializer = new Initializer();
        this.companyList = initializer.getCompanyList();
        this.jobList = initializer.getJobList();
        this.skillList = initializer.getSkillList();
        this.applicantList = initializer.getApplicantList();
        this.interviewList = initializer.getInterviewList();
        this.jobManager = new JobManager(jobList);

        for (Applicant applicant : applicantList) {
            applicantManager.addApplicant(applicant);
            
        }
    }

    public void runApplicationApp() {
        int choice;
        InterviewControl interviewControl = new InterviewControl(jobList, applicantList, interviewList);
        InterviewUI interviewUI = new InterviewUI(interviewControl, companyList, jobList);

        do {
            System.out.println("\n+-------------------------------------------+");
            System.out.println("|      TARUMT Internship Portal - Main Menu   |");
            System.out.println("+-------------------------------------------+");
            System.out.println("| 1  | Applicant                             |");
            System.out.println("| 2  | Staff                                 |");
            System.out.println("| 3  | View Matching Report                  |");
            System.out.println("| 4  | Show Interview                        |");
            System.out.println("| 0  | Quit                                  |");
            System.out.println("+-------------------------------------------+");
            System.out.print("Select an option >> ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    ApplicantUI ui = new ApplicantUI(applicantManager,jobManager,skillList);
                    ui.applicantMenu();
                    break;
                case 2:
                    new EmployeeUI(companyList, jobList, skillList, applicantList, interviewList).run();
                    break;
                case 3:
                    MatchingReport matchReport = new MatchingReport(jobList, applicantList);
                    matchReport.showMatchingReportMenu(sc);
                    break;
                case 4:
                    interviewUI.runInterviewMenu();
                    break;
                case 0:
                    MessageUI.displayExitMessage();
                    break;
                default:
                    MessageUI.displayInvalidChoiceMessage();
            }
        } while (choice != 0);
    }

    public static void main(String[] args) {
        new main().runApplicationApp();
    }
}
