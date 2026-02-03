package boundary;

import adt.*;
import entity.*;
import utility.MessageUI;
import control.*;
import control.SkillManager;
import java.util.*;

public class EmployeeUI {

    private final Scanner sc = new Scanner(System.in);
    private ListInterface<Job> jobList;
    private ListInterface<Company> companyList;
    private ListInterface<Skill> skillList;
    private final ListInterface<Applicant> applicantList;
    private SkillManager skillMgr;
    private CompanyManager comMgr;
    private JobManager jobMgr;

    public EmployeeUI(ListInterface<Company> companyList,
            ListInterface<Job> jobList,
            ListInterface<Skill> skillList,
            ListInterface<Applicant> applicantList,
             ListInterface<InterviewSchedule> interviewList) {

        this.companyList = companyList;
        this.jobList = jobList;
        this.skillList = skillList;
        this.applicantList = applicantList;

        // ✅ Initialize job manager first
        this.jobMgr = new JobManager(jobList);

        // ✅ Then pass it to CompanyManager
        this.comMgr = new CompanyManager(companyList, jobMgr);

        // ✅ Finally init skill manager
        this.skillMgr = new SkillManager(skillList, jobMgr);

    }

    public void run() {
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("|               Staff Menu                  |");
            System.out.printf("| %-2s | %-37s |\n", "1", "Job Management");
            System.out.printf("| %-2s | %-37s |\n", "2", "Company Management");
            System.out.printf("| %-2s | %-37s |\n", "3", "Skill Category Management");
            System.out.printf("| %-2s | %-37s |\n", "0", "Logout");
            System.out.print("Select an option >> ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    jobMenu();
                    break;
                case 2:
                    companyMenu();
                    break;
                case 3:
                    skillCategoryMenu();
                    break;
                case 0:
                    MessageUI.returnMenuMsg();
                    running = false;
                    break;
                default:
                    MessageUI.displayInvalidChoiceMessage();
            }
        }
    }

    private void jobMenu() {
        boolean jobRunning = true;
        while (jobRunning) {
            System.out.println();
            System.out.println("|            Job Management Menu            |");
            System.out.printf("| %-2s | %-37s |\n", "1", "Add Job Posting");
            System.out.printf("| %-2s | %-37s |\n", "2", "Update Job Posting");
            System.out.printf("| %-2s | %-37s |\n", "3", "Remove Job Posting");
            System.out.printf("| %-2s | %-37s |\n", "4", "List Jobs");
            System.out.printf("| %-2s | %-37s |\n", "5", "Filter Jobs");
            System.out.printf("| %-2s | %-37s |\n", "6", "Generate Job Summary Report");
            System.out.printf("| %-2s | %-37s |\n", "0", "Back");

            System.out.print("Select an option >> ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    jobMgr.handleAddJob(comMgr, skillList);
                    break;
                case 2:
                    jobMgr.updateJob(comMgr, skillList);
                    break;
                case 3:
                    jobMgr.handleRemoveJob(comMgr);
                case 4:
                    jobMgr.listJobs();
                    break;
                case 5:
                    jobMgr.filterJobs(skillList, comMgr);
                    break;
                case 6:
                    jobMgr.generateJobReport(skillList);
                    break;
                case 0:
                    jobRunning = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
    }

    private void companyMenu() {
        boolean companyRunning = true;
        while (companyRunning) {
            System.out.println();
            System.out.println("|          Company Management Menu          |");
            System.out.printf("| %-2s | %-37s |\n", "1", "Add Company");
            System.out.printf("| %-2s | %-37s |\n", "2", "Remove Company");
            System.out.printf("| %-2s | %-37s |\n", "3", "List Companies");
            System.out.printf("| %-2s | %-37s |\n", "0", "Back");
            System.out.print("Select an option >> ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Company name: ");
                    String name = sc.nextLine();
                    System.out.print("Location: ");
                    String loc = sc.nextLine();
                    System.out.print("Industry: ");
                    String ind = sc.nextLine();
                    comMgr.addCompany(new Company(name, loc, ind));
                    break;
                case 2:
                    comMgr.listCompanies();
                    System.out.print("Enter index to remove: ");
                    int idx = sc.nextInt();
                    sc.nextLine();
                    if (comMgr.removeCompany(idx)) {
                        System.out.println("Company removed.");
                    } else {
                        System.out.println("Failed to remove company.");
                    }
                    break;
                case 3:
                    comMgr.listCompanies();
                    break;
                case 0:
                    companyRunning = false;
                    break;
                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
    }

    private void skillCategoryMenu() {
        boolean managing = true;
        while (managing) {
            System.out.println();
            System.out.println("|       Skill Category Management Menu      |");
            System.out.printf("| %-2s | %-37s |\n", "1", "Add Skill Category");
            System.out.printf("| %-2s | %-37s |\n", "2", "Remove Skill Category");
            System.out.printf("| %-2s | %-37s |\n", "3", "View Skill Categories and Skills");
            System.out.printf("| %-2s | %-37s |\n", "0", "Back");
            System.out.print("Select an option >> ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    skillMgr.addSkillFromInput(sc);
                    break;
                case 2:
                    skillMgr.removeSkillBySelection(sc);
                    break;
                case 3:
                    skillMgr.viewSkillCategoriesWithSkills();
                    break;
                case 0:
                    managing = false;
                    break;
                default:
                    System.out.println("Invalid option.");
                    break;
            }
        }
    }

}
