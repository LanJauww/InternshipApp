package control;

import adt.ListInterface;
import entity.Job;
import entity.Skill;
import entity.Company;
import adt.DoublyLinkedList;

import java.util.Scanner;

public class JobManager {

    private final Scanner sc = new Scanner(System.in);
    private ListInterface<Job> jobList = new DoublyLinkedList<>();

    public JobManager(ListInterface<Job> jobList) {
        this.jobList = jobList;
    }

    public ListInterface<Job> getAllJobs() {
        return jobList;
    }

    public void postJob(Job job) {
        jobList.add(job);
    }

    public boolean updateJob(int position, Job updated) {
        return jobList.replace(position, updated);
    }

    public boolean removeJob(int position) {
        return jobList.remove(position) != null;
    }

    public void listJobs() {
        if (jobList.isEmpty()) {
            System.out.println("No jobs posted.");
            return;
        }
        for (int i = 1; i <= jobList.getNumberOfEntries(); i++) {
            System.out.println(i + ". " + jobList.getEntry(i));
        }
    }

    public void handleAddJob(CompanyManager comMgr, ListInterface<Skill> allSkills) {
        if (comMgr.totalCompanies() == 0) {
            System.out.println("️ No companies available. Add a company first.");
            return;
        }

        comMgr.listCompanies();
        System.out.print("Select company index: ");
        int index = sc.nextInt();
        sc.nextLine();
        Company company = comMgr.getCompany(index);

        if (company == null) {
            System.out.println(" Invalid company selection.");
            return;
        }

        // Delegate to original logic
        addJob(company, allSkills);
    }

    public void addJob(Company company, ListInterface<Skill> allSkills) {
        System.out.print("Enter Job Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Location: ");
        String location = sc.nextLine();

        double salary = -1;
        while (salary < 0) {
            System.out.print("Enter Salary (positive number): ");
            if (sc.hasNextDouble()) {
                salary = sc.nextDouble();
                if (salary < 0) {
                    System.out.println(" Salary must be positive.");
                }
            } else {
                System.out.println(" Invalid input.");
                sc.next(); // clear invalid input
            }
        }

        int exp = -1;
        while (exp < 0) {
            System.out.print("Enter Required Experience (Years): ");
            if (sc.hasNextInt()) {
                exp = sc.nextInt();
            } else {
                System.out.println(" Invalid number.");
                sc.next();
            }
        }

        double cgpa = -1;
        while (cgpa < 0 || cgpa > 4.0) {
            System.out.print("Required CGPA (0.00 - 4.00): ");
            if (sc.hasNextDouble()) {
                cgpa = sc.nextDouble();
            } else {
                System.out.println(" Invalid number.");
                sc.next();
            }
        }

        int internYears = -1;
        while (internYears < 0) {
            System.out.print("Internship Period (Years): ");
            if (sc.hasNextInt()) {
                internYears = sc.nextInt();
            } else {
                System.out.println(" Invalid number.");
                sc.next();
            }
        }
        sc.nextLine(); // clear line

        String interviewDuration = "";
        while (!interviewDuration.matches(".*\\bminutes\\b$")) {
            System.out.print("Interview Duration (e.g. 30 minutes): ");
            interviewDuration = sc.nextLine().toLowerCase();
            if (!interviewDuration.matches(".*\\bminutes\\b$")) {
                System.out.println(" Only duration in minutes is accepted (e.g. 30 minutes)");
            }
        }

        System.out.print("Interview Date & Time (e.g. 2025-05-10 09:00 AM (Monday)): ");
        String interviewDateTime = sc.nextLine();
        Job job = new Job(title, company, location, salary, exp, cgpa, internYears, interviewDuration, interviewDateTime);

        // 📂 Category input validation
        System.out.println(" Available Skill Categories:");
        ListInterface<String> categories = new DoublyLinkedList<>();
        for (int i = 1; i <= allSkills.getNumberOfEntries(); i++) {
            String category = allSkills.getEntry(i).getSkillCategory();
            if (!categories.contains(category)) {
                categories.add(category);
            }
        }

        for (int i = 1; i <= categories.getNumberOfEntries(); i++) {
            System.out.println(i + ". " + categories.getEntry(i));
        }

        int catIdx = -1;
        while (catIdx < 1 || catIdx > categories.getNumberOfEntries()) {
            System.out.print("Select a Skill Category #: ");
            if (sc.hasNextInt()) {
                catIdx = sc.nextInt();
            } else {
                System.out.println(" Invalid number.");
                sc.next();
            }
        }
        sc.nextLine();

        String selectedCat = categories.getEntry(catIdx);
        System.out.println(" Skills in category [" + selectedCat + "]:");

        ListInterface<Skill> matchingSkills = new DoublyLinkedList<>();
        for (int i = 1; i <= allSkills.getNumberOfEntries(); i++) {
            Skill s = allSkills.getEntry(i);
            if (s.getSkillCategory().equalsIgnoreCase(selectedCat)) {
                matchingSkills.add(s);
            }
        }

        for (int i = 1; i <= matchingSkills.getNumberOfEntries(); i++) {
            System.out.println(i + ". " + matchingSkills.getEntry(i).getSkillTitle());
        }

        System.out.print("Enter required skill numbers (comma-separated, e.g. 1,3): ");
        String[] selected = sc.nextLine().split(",");
        for (String s : selected) {
            try {
                int skillNum = Integer.parseInt(s.trim());
                if (skillNum >= 1 && skillNum <= matchingSkills.getNumberOfEntries()) {
                    job.addSkill(matchingSkills.getEntry(skillNum).getSkillTitle());
                } else {
                    System.out.println("️ Out of range: " + skillNum);
                }
            } catch (NumberFormatException e) {
                System.out.println("️ Invalid number: " + s);
            }
        }

        jobList.add(job);
        System.out.println(" Job added to " + company.getName());
    }

    public void updateJob(CompanyManager comMgr, ListInterface<Skill> allSkills) {
        if (comMgr.totalCompanies() == 0) {
            System.out.println("️ No companies available.");
            return;
        }

        comMgr.listCompanies();
        System.out.print("Select a company index: ");
        int companyIndex = sc.nextInt();
        sc.nextLine();
        Company company = comMgr.getCompany(companyIndex);

        if (company == null) {
            System.out.println(" Invalid company selection.");
            return;
        }

        // Filter and show jobs for selected company
        ListInterface<Job> companyJobs = new DoublyLinkedList<>();
        for (int i = 1; i <= jobList.getNumberOfEntries(); i++) {
            Job job = jobList.getEntry(i);
            if (job.getCompany().equals(company)) {
                companyJobs.add(job);
                System.out.println(companyJobs.getNumberOfEntries() + ". " + job); // Local numbering
            }
        }

        if (companyJobs.isEmpty()) {
            System.out.println("️ This company has no job postings.");
            return;
        }

        System.out.print("Select job index to update: ");
        int selectedIndex = sc.nextInt();
        sc.nextLine();
        if (selectedIndex < 1 || selectedIndex > companyJobs.getNumberOfEntries()) {
            System.out.println("Invalid job index.");
            return;
        }

        // Find job's global index
        Job selectedJob = companyJobs.getEntry(selectedIndex);
        int globalIndex = findJobIndex(selectedJob); // 👇 Helper

        if (globalIndex == -1) {
            System.out.println(" Unable to locate job in main list.");
            return;
        }

        // Proceed with update as before...
        // You already wrote this part perfectly! Just replace jobIndex with globalIndex ✅
        System.out.print("New Title: ");
        String t = sc.nextLine();
        System.out.print("New Location: ");
        String l = sc.nextLine();
        System.out.print("New Salary: ");
        double s = sc.nextDouble();
        System.out.print("New Experience: ");
        int e = sc.nextInt();
        sc.nextLine();

        System.out.print("Required CGPA (e.g. 3.00): ");
        double cgpa = sc.nextDouble();
        sc.nextLine();

        System.out.print("Internship Period (Years): ");
        int internYears = sc.nextInt();
        sc.nextLine();

        System.out.print("Interview Duration (e.g. 30 minutes): ");
        String interviewDuration = sc.nextLine();

        System.out.print("Interview Date & Time (e.g. 2025-05-10 09:00 AM (Monday)): ");
        String interviewDateTime = sc.nextLine();

        Job updatedJob = new Job(t, company, l, s, e, cgpa, internYears, interviewDuration, interviewDateTime);

        // Skill update section
        ListInterface<String> categories = new DoublyLinkedList<>();
        for (int i = 1; i <= allSkills.getNumberOfEntries(); i++) {
            String category = allSkills.getEntry(i).getSkillCategory();
            if (!categories.contains(category)) {
                categories.add(category);
            }
        }

        System.out.println("Available Skill Categories:");
        for (int i = 1; i <= categories.getNumberOfEntries(); i++) {
            System.out.println(i + ". " + categories.getEntry(i));
        }

        System.out.print("Select a Skill Category #: ");
        int catIdx = sc.nextInt();
        sc.nextLine();
        if (catIdx >= 1 && catIdx <= categories.getNumberOfEntries()) {
            String selectedCat = categories.getEntry(catIdx);

            ListInterface<Skill> matchingSkills = new DoublyLinkedList<>();
            for (int i = 1; i <= allSkills.getNumberOfEntries(); i++) {
                Skill skill = allSkills.getEntry(i);
                if (skill.getSkillCategory().equalsIgnoreCase(selectedCat)) {
                    matchingSkills.add(skill);
                }
            }

            for (int i = 1; i <= matchingSkills.getNumberOfEntries(); i++) {
                System.out.println(i + ". " + matchingSkills.getEntry(i).getSkillTitle());
            }

            System.out.print("Enter required skill numbers (comma-separated): ");
            String[] selected = sc.nextLine().split(",");
            for (String input : selected) {
                try {
                    int idx = Integer.parseInt(input.trim());
                    if (idx >= 1 && idx <= matchingSkills.getNumberOfEntries()) {
                        updatedJob.addSkill(matchingSkills.getEntry(idx).getSkillTitle());
                    }
                } catch (NumberFormatException ex) {
                    System.out.println(" Invalid number: " + input);
                }
            }
        }

        boolean success = updateJob(globalIndex, updatedJob);
        System.out.println(success ? " Job successfully updated." : " Failed to update job.");
    }

    public void handleRemoveJob(CompanyManager comMgr) {
        if (comMgr.totalCompanies() == 0) {
            System.out.println("️ No companies available.");
            return;
        }

        comMgr.listCompanies();
        System.out.print("Select a company index: ");
        int companyIndex = sc.nextInt();
        sc.nextLine();
        Company company = comMgr.getCompany(companyIndex);

        if (company == null) {
            System.out.println(" Invalid company selection.");
            return;
        }

        ListInterface<Job> companyJobs = new DoublyLinkedList<>();
        for (int i = 1; i <= jobList.getNumberOfEntries(); i++) {
            Job job = jobList.getEntry(i);
            if (job.getCompany().equals(company)) {
                companyJobs.add(job);
                System.out.println(companyJobs.getNumberOfEntries() + ". " + job);
            }
        }

        if (companyJobs.isEmpty()) {
            System.out.println("⚠️ No jobs to remove.");
            return;
        }

        System.out.print("Select job # to remove: ");
        int selectedIndex = sc.nextInt();
        sc.nextLine();
        if (selectedIndex < 1 || selectedIndex > companyJobs.getNumberOfEntries()) {
            System.out.println(" Invalid job selection.");
            return;
        }

        Job jobToRemove = companyJobs.getEntry(selectedIndex);
        int globalIndex = findJobIndex(jobToRemove);

        if (globalIndex == -1) {
            System.out.println(" Could not locate job in master list.");
            return;
        }

        if (removeJob(globalIndex)) {
            System.out.println(" Job removed.");
        } else {
            System.out.println(" Failed to remove job.");
        }
    }

    private int findJobIndex(Job job) {
        for (int i = 1; i <= jobList.getNumberOfEntries(); i++) {
            if (jobList.getEntry(i).equals(job)) {
                return i;
            }
        }
        return -1;
    }

    public void removeJob() {
        if (jobList.isEmpty()) {
            System.out.println("⚠️ No jobs available.");
            return;
        }

        listJobs();

        System.out.print("Enter job # to remove: ");
        int jobIndex = sc.nextInt();
        sc.nextLine();
        if (jobIndex < 1 || jobIndex > jobList.getNumberOfEntries()) {
            System.out.println(" Invalid job index.");
            return;
        }

        if (removeJob(jobIndex)) {
            System.out.println(" Job removed.");
        } else {
            System.out.println(" Failed to remove job.");
        }
    }

    public void filterJobs(ListInterface<Skill> skillList, CompanyManager comMgr) {
        System.out.println("\n-- Job Filter Options --");
        System.out.println("1. By Location");
        System.out.println("2. By Salary Range");
        System.out.println("3. By Experience Required");
        System.out.println("4. By Required CGPA");
        System.out.println("5. By Internship Period");
        System.out.println("6. By Required Skill");
        System.out.println("7. By Title");
        System.out.println("8. By Company");
        System.out.print("Select filter type: ");
        int opt = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        switch (opt) {
            case 1:
                System.out.print("Location: ");
                String loc = sc.nextLine().toLowerCase();
                found = searchJob(job -> job.getLocation().toLowerCase().contains(loc));
                break;
            case 2:
                System.out.print("Min Salary: ");
                double minSal = sc.nextDouble();
                System.out.print("Max Salary: ");
                double maxSal = sc.nextDouble();
                sc.nextLine();
                found = searchJob(job -> job.getSalary() >= minSal && job.getSalary() <= maxSal);
                break;
            case 3:
                System.out.print("Minimum Years of Experience: ");
                int minExp = sc.nextInt();
                sc.nextLine();
                found = searchJob(job -> job.getExperienceRequired() >= minExp);
                break;
            case 4:
                System.out.println("1. Exact CGPA");
                System.out.println("2. Range");
                System.out.print("Choose: ");
                int cgpaOpt = sc.nextInt();
                sc.nextLine();
                if (cgpaOpt == 1) {
                    System.out.print("Enter CGPA: ");
                    double cg = sc.nextDouble();
                    sc.nextLine();
                    found = searchJob(job -> job.getRequiredCgpa() == cg);
                } else {
                    System.out.print("Min CGPA: ");
                    double minCg = sc.nextDouble();
                    System.out.print("Max CGPA: ");
                    double maxCg = sc.nextDouble();
                    sc.nextLine();
                    found = searchJob(job -> job.getRequiredCgpa() >= minCg && job.getRequiredCgpa() <= maxCg);
                }
                break;
            case 5:
                System.out.println("1. Exact Internship Period");
                System.out.println("2. Range");
                System.out.print("Choose: ");
                int intOpt = sc.nextInt();
                sc.nextLine();
                if (intOpt == 1) {
                    System.out.print("Enter Period (years): ");
                    int p = sc.nextInt();
                    sc.nextLine();
                    found = searchJob(job -> job.getInternshipPeriodYears() == p);
                } else {
                    System.out.print("Min Period: ");
                    int minP = sc.nextInt();
                    System.out.print("Max Period: ");
                    int maxP = sc.nextInt();
                    sc.nextLine();
                    found = searchJob(job -> job.getInternshipPeriodYears() >= minP && job.getInternshipPeriodYears() <= maxP);
                }
                break;
            case 6:
                // Skill Filter
                ListInterface<String> skillCategories = new DoublyLinkedList<>();
                for (int i = 1; i <= skillList.getNumberOfEntries(); i++) {
                    String category = skillList.getEntry(i).getSkillCategory();
                    if (!skillCategories.contains(category)) {
                        skillCategories.add(category);
                    }
                }

                for (int i = 1; i <= skillCategories.getNumberOfEntries(); i++) {
                    System.out.println(i + ". " + skillCategories.getEntry(i));
                }

                System.out.print("Choose category index: ");
                int catChoice = sc.nextInt();
                sc.nextLine();
                String chosenCategory = skillCategories.getEntry(catChoice);

                ListInterface<Skill> matchingSkills = new DoublyLinkedList<>();
                for (int i = 1; i <= skillList.getNumberOfEntries(); i++) {
                    Skill skill = skillList.getEntry(i);
                    if (skill.getSkillCategory().equalsIgnoreCase(chosenCategory)) {
                        matchingSkills.add(skill);
                    }
                }

                for (int i = 1; i <= matchingSkills.getNumberOfEntries(); i++) {
                    System.out.println(i + ". " + matchingSkills.getEntry(i).getSkillTitle());
                }

                System.out.print("Choose required skill index: ");
                int skillChoice = sc.nextInt();
                sc.nextLine();
                String skillTitle = matchingSkills.getEntry(skillChoice).getSkillTitle();

                found = searchJob(job -> {
                    for (int i = 1; i <= job.getRequiredSkills().getNumberOfEntries(); i++) {
                        if (job.getRequiredSkills().getEntry(i).equalsIgnoreCase(skillTitle)) {
                            return true;
                        }
                    }
                    return false;
                });
                break;
            case 7:
                System.out.print("Enter job title: ");
                String Title = sc.nextLine().toLowerCase();
                found = searchJob(job -> job.getTitle().toLowerCase().contains(Title));
                break;
            case 8:
                comMgr.listCompanies();
                System.out.print("Select company index: ");
                int index = sc.nextInt();
                sc.nextLine();

                if (index < 1 || index > comMgr.totalCompanies()) {
                    System.out.println("Invalid company index.");
                    break;
                }

                Company selectedCompany = comMgr.getCompany(index);
                found = searchJob(job -> job.getCompany().getName().equalsIgnoreCase(selectedCompany.getName()));
                break;
            default:
                System.out.println("Invalid option.");
                return;
        }

        if (!found) {
            System.out.println("No jobs matched your filter criteria.");
        }
    }

    private interface JobFilter {

        boolean match(Job job);
    }

    private boolean searchJob(JobFilter filter) {
        boolean found = false;
        for (int i = 1; i <= jobList.getNumberOfEntries(); i++) {
            Job job = jobList.getEntry(i);
            if (filter.match(job)) {
                System.out.println(job);
                found = true;
            }
        }
        return found;
    }

    public void generateJobReport(ListInterface<Skill> skillList) {
        System.out.println("\n Job Summary Report Options:");
        System.out.println("1. Based on Skill");
        System.out.println("2. Based on Company");
        System.out.print("Choose option: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            // Report by Skill
            ListInterface<String> skillNames = new DoublyLinkedList<>();
            ListInterface<Integer> skillCounts = new DoublyLinkedList<>();
            int totalJobs = jobList.getNumberOfEntries();

            for (int i = 1; i <= totalJobs; i++) {
                Job job = jobList.getEntry(i);
                ListInterface<String> skills = job.getRequiredSkills();

                for (int j = 1; j <= skills.getNumberOfEntries(); j++) {
                    String skill = skills.getEntry(j);
                    int index = findIndex(skillNames, skill);
                    if (index == -1) {
                        skillNames.add(skill);
                        skillCounts.add(1);
                    } else {
                        skillCounts.replace(index, skillCounts.getEntry(index) + 1);
                    }
                }
            }

            System.out.println("\nSkill-Based Job Summary:");
            System.out.println("No | Skill Name               | # Jobs | % of Jobs");
            System.out.println("---------------------------------------------------");

            for (int i = 1; i <= skillNames.getNumberOfEntries(); i++) {
                String skill = skillNames.getEntry(i);
                int count = skillCounts.getEntry(i);
                double percent = totalJobs > 0 ? (count * 100.0) / totalJobs : 0;
                System.out.printf("%-3d| %-24s | %-6d | %.2f%%\n", i, skill, count, percent);
            }

        } else if (choice == 2) {
            // Report by Company
            ListInterface<String> companyNames = new DoublyLinkedList<>();
            ListInterface<Integer> jobCounts = new DoublyLinkedList<>();
            int totalJobs = jobList.getNumberOfEntries();

            for (int i = 1; i <= totalJobs; i++) {
                Job job = jobList.getEntry(i);
                String companyName = job.getCompany().getName();
                int index = findIndex(companyNames, companyName);

                if (index == -1) {
                    companyNames.add(companyName);
                    jobCounts.add(1);
                } else {
                    jobCounts.replace(index, jobCounts.getEntry(index) + 1);
                }
            }

            System.out.println("\n Company-Based Job Summary:");
            System.out.println("No | Company Name             |  Jobs | % of Jobs");
            System.out.println("---------------------------------------------------");

            for (int i = 1; i <= companyNames.getNumberOfEntries(); i++) {
                String name = companyNames.getEntry(i);
                int count = jobCounts.getEntry(i);
                double percent = totalJobs > 0 ? (count * 100.0) / totalJobs : 0;
                System.out.printf("%-3d| %-24s | %-6d | %.2f%%\n", i, name, count, percent);
            }

        } else {
            System.out.println(" Invalid selection.");
        }
    }

    // Utility method to find index in ListInterface
    private int findIndex(ListInterface<String> list, String value) {
        for (int i = 1; i <= list.getNumberOfEntries(); i++) {
            if (list.getEntry(i).equalsIgnoreCase(value)) {
                return i;
            }
        }
        return -1;
    }

    public void removeJobsByCompany(Company company) {
        for (int i = jobList.getNumberOfEntries(); i >= 1; i--) {
            Job job = jobList.getEntry(i);
            if (job.getCompany().equals(company)) {
                jobList.remove(i);
            }
        }

    }

    public void removeJobsBySkill(String skillTitle) {
        for (int i = jobList.getNumberOfEntries(); i >= 1; i--) {
            Job job = jobList.getEntry(i);
            ListInterface<String> skills = job.getRequiredSkills();
            for (int j = 1; j <= skills.getNumberOfEntries(); j++) {
                if (skills.getEntry(j).equalsIgnoreCase(skillTitle)) {
                    jobList.remove(i);
                    break; // move to next job
                }
            }
        }
    }
}
