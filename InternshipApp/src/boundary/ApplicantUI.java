package boundary;

import control.ApplicantManager;
import entity.Applicant;
import entity.Skill;
import adt.ListInterface;
import adt.DoublyLinkedList;
import control.JobManager;
import control.MatchingEngine;
import dao.SkillInitializer;
import entity.Job;
import java.util.Scanner;
import utility.MessageUI;

public class ApplicantUI {

    private Scanner scanner = new Scanner(System.in);
    private ApplicantManager applicantManager;
    private JobManager jobManager; // Add reference to JobManager
    private ListInterface<Skill> skillList;

    public ApplicantUI(ApplicantManager applicantManager, JobManager jobManager,  ListInterface<Skill> skillList) {
        this.applicantManager = applicantManager;
        this.jobManager = jobManager; // Initialize JobManager
        this.skillList = skillList;
    }

    public void applicantMenu() {
        int choice;
        do {
            System.out.println("\n--- Applicant Management Menu ---");
            System.out.println("1. Add Applicant");
            System.out.println("2. Edit Applicant");
            System.out.println("3. Delete Applicant");
            System.out.println("4. View All Applicants");
            System.out.println("5. Search Applicant");
            System.out.println("6. Sort Applicant");
            System.out.println("7. View Applicant Skill Report");
            System.out.println("8. Show applied job");
            System.out.println("9. Generate Applicant Match Report");
            System.out.println("0. Back to Main Menu");
            while (true) {
                System.out.print("Enter choice: ");
                try {
                    choice = Integer.parseInt(scanner.nextLine());
                    if (choice >= 0 && choice <= 9) {
                        break;
                    }
                    System.out.println("Please enter a number between 0 and 8.");
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Enter a number.");
                }
            }

            switch (choice) {
                case 1:
                    addApplicant();
                    break;
                case 2:
                    editApplicant();
                    break;
                case 3:
                    deleteApplicant();
                    break;
                case 4:
                    viewAllApplicants();
                    break;
                case 5:
                    searchApplicants();
                    break;
                case 6:
                    sortApplicants();
                    break;
                case 7:
                    viewApplicantSkillReport();
                    break;
                case 8:
                    showEligibleJobsByApplicantName();
                    break;
                case 9:
                    generateApplicantMatchReport(applicantManager, jobManager);
                    break;
                case 0:
                    MessageUI.returnMenuMsg();
                    break;
                default:
                    MessageUI.displayInvalidChoiceMessage();
            }
        } while (choice != 0);
    }

    private void showEligibleJobsByApplicantName() {

        System.out.print("\nEnter Applicant Name: ");
        String applicantName = scanner.nextLine();

        // Assuming jobManager is initialized correctly
        ListInterface<Job> jobList = jobManager.getAllJobs();  // Fetch job list from JobManager

        applicantManager.showEligibleJobsByApplicantName(applicantName, jobList); // Pass jobList here
    }

    public static void generateApplicantMatchReport(ApplicantManager applicantManager, JobManager jobManager) {
        Scanner scanner = new Scanner(System.in);
        ListInterface<Applicant> applicants = applicantManager.getAllApplicants();
        ListInterface<Job> allJobs = jobManager.getAllJobs();

        System.out.println("\n===================== Applicant Job Match Report =====================");
        System.out.printf("%-5s | %-25s | %-15s\n", "No.", "Applicant Name", "Matched Jobs");
        System.out.println("---------------------------------------------------------------------");

        for (int i = 1; i <= applicants.getNumberOfEntries(); i++) {
            Applicant applicant = applicants.getEntry(i);
            MatchingEngine engine = new MatchingEngine(allJobs);
            engine.matchApplicantToJobs(applicant);
            int matchCount = engine.getMatchedJobs().getNumberOfEntries();

            System.out.printf("%-5d | %-25s | %-15d\n", i, applicant.getName(), matchCount);
        }

        System.out.println("=====================================================================");
        System.out.print("\nEnter applicant number to view matched jobs (0 to cancel): ");
        int choice = scanner.nextInt();

        if (choice > 0 && choice <= applicants.getNumberOfEntries()) {
            Applicant selected = applicants.getEntry(choice);
            showMatchedJobsForApplicant(selected, jobManager);
        } else {
            System.out.println("No applicant selected.");
        }
    }

    public static void showMatchedJobsForApplicant(Applicant applicant, JobManager jobManager) {
        MatchingEngine engine = new MatchingEngine(jobManager.getAllJobs());
        engine.matchApplicantToJobs(applicant);
        ListInterface<Job> matched = engine.getMatchedJobs();

        System.out.println("\n====================== Matched Jobs Report =======================");
        System.out.printf("Applicant: %-30s | CGPA: %.2f\n", applicant.getName(), applicant.getCgpa());
        System.out.println("------------------------------------------------------------------");

        if (matched.getNumberOfEntries() == 0) {
            System.out.println("No jobs found for this applicant.");
            return;
        }

        System.out.printf("%-5s | %-30s | %-20s\n", "No.", "Job Title", "Company");
        System.out.println("------------------------------------------------------------------");

        for (int i = 1; i <= matched.getNumberOfEntries(); i++) {
            Job job = matched.getEntry(i);
            String companyName = (job.getCompany() != null) ? job.getCompany().getName() : "Unknown";
            System.out.printf("%-5d | %-30s | %-20s\n", i, job.getTitle(), companyName);
        }

        System.out.println("==================================================================");
    }

    private void viewAllApplicants() {
        ListInterface<Applicant> applicantList = applicantManager.getAllApplicants();
        System.out.println("\n-----------------------------------------");
        System.out.println("List of Applicants");
        System.out.println("-----------------------------------------");
        if (applicantList.isEmpty()) {
            System.out.println("No applicants found.");
        } else {
            int count = 1;
            for (Applicant app : applicantList) {
                System.out.println("Applicant #" + count++);
                System.out.println("-----------------------------------------");
                System.out.printf("ID            : %s%n", app.getApplicantID());
                System.out.printf("Name          : %s%n", app.getName());
                System.out.printf("Email         : %s%n", app.getEmail());
                System.out.printf("Phone         : %s%n", app.getPhone());
                System.out.printf("Field of Study: %s%n", app.getFieldOfStudy());
                System.out.printf("University    : %s%n", app.getUniversity());
                System.out.printf("CGPA          : %.2f%n", app.getCgpa());

                System.out.println("\nSkills:");
                ListInterface<Skill> skills = app.getSkills();
                if (skills != null && !skills.isEmpty()) {
                    for (Skill s : skills) {
                        System.out.printf(" [%s] %s (%s) - %s | %s%n",
                                s.getSkillID(), s.getSkillTitle(), s.getSkillCategory(),
                                s.getDescription(), s.getProficiencyLevel());
                    }
                } else {
                    System.out.println("No skills listed.");
                }
                System.out.println("\nPreferred Job Locations:");
                ListInterface<String> locations = app.getPreferredLocations();
                if (locations != null && !locations.isEmpty()) {
                    for (String loc : locations) {
                        System.out.println("  " + loc);
                    }
                } else {
                    System.out.println("No locations specified.");
                }
                System.out.println("-----------------------------------------\n");
            }
        }
        System.out.println("-----------------------------------------");
    }

    private void addApplicant() {
        System.out.println("\nAdd New Applicant");
        System.out.print("ID: ");
        String id = scanner.nextLine();
        while (id.trim().isEmpty()) {
            System.out.print("ID cannot be empty. Enter again: ");
            id = scanner.nextLine();
        }
        System.out.print("Name: ");
        String name = scanner.nextLine();
        while (name.trim().isEmpty()) {
            System.out.print("Name cannot be empty. Enter again: ");
            name = scanner.nextLine();
        }
        System.out.print("Email: ");
        String email = scanner.nextLine();
        while (!email.matches("^[\\w-.]+@[\\w-]+\\.[a-zA-Z]{2,}$")) {
            System.out.print("Invalid email. Enter again: ");
            email = scanner.nextLine();
        }
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        System.out.print("Field of Study: ");
        String field = scanner.nextLine();
        while (field.trim().isEmpty()) {
            System.out.print("Field of Study cannot be empty. Enter again: ");
            field = scanner.nextLine();
        }
        System.out.print("CGPA: ");
        double cgpa = 0.0;
        while (true) {
            try {
                cgpa = Double.parseDouble(scanner.nextLine());
                if (cgpa >= 0.0 && cgpa <= 4.0) {
                    break;
                }
                System.out.print("CGPA must be between 0.0 and 4.0. Enter again: ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid CGPA. Enter a number: ");
            }
        }
        String university = "TARUMT";

        ListInterface<Skill> selectedSkills = new DoublyLinkedList<>();
        boolean addMoreSkills = true;
        while (addMoreSkills) {
            System.out.println("\nAvailable Skill Categories:");
            ListInterface<String> categories = new DoublyLinkedList<>();
            for (int i = 1; i <= skillList.getNumberOfEntries(); i++) {
                String cat = skillList.getEntry(i).getSkillCategory();
                if (!categories.contains(cat)) {
                    categories.add(cat);
                }
            }

            for (int i = 1; i <= categories.getNumberOfEntries(); i++) {
                System.out.println(i + ". " + categories.getEntry(i));
            }

            System.out.print("Select category #: ");
            int catIndex = Integer.parseInt(scanner.nextLine());
            if (catIndex >= 1 && catIndex <= categories.getNumberOfEntries()) {
                String selectedCategory = categories.getEntry(catIndex);
                ListInterface<Skill> filteredSkills = new DoublyLinkedList<>();

                for (int i = 1; i <= skillList.getNumberOfEntries(); i++) {
                    Skill s = skillList.getEntry(i);
                    if (s.getSkillCategory().equalsIgnoreCase(selectedCategory)) {
                        filteredSkills.add(s);
                    }
                }

                System.out.println("Skills in category [" + selectedCategory + "]:");
                for (int i = 1; i <= filteredSkills.getNumberOfEntries(); i++) {
                    Skill s = filteredSkills.getEntry(i);
                    System.out.println(i + ". " + s.getSkillTitle() + " (" + s.getProficiencyLevel() + ")");
                }

                System.out.print("Enter skill indices to add (comma-separated): ");
                String[] indices = scanner.nextLine().split(",");
                for (String idxStr : indices) {
                    try {
                        int idx = Integer.parseInt(idxStr.trim());
                        if (idx >= 1 && idx <= filteredSkills.getNumberOfEntries()) {
                            selectedSkills.add(filteredSkills.getEntry(idx));
                        }
                    } catch (NumberFormatException ignored) {
                    }
                }
            }

            System.out.print("Add more skills? (y/n): ");
            addMoreSkills = scanner.nextLine().equalsIgnoreCase("y");
        }

        ListInterface<String> locations = new DoublyLinkedList<>();
        System.out.println("Enter preferred job locations:");
        boolean addMoreLocations = true;
        while (addMoreLocations) {
            System.out.print("Location: ");
            String loc = scanner.nextLine();
            while (loc.trim().isEmpty()) {
                System.out.print("Location cannot be empty. Enter again: ");
                loc = scanner.nextLine();
            }
            locations.add(loc);
            System.out.print("Add another location? (yes/no): ");
            addMoreLocations = scanner.nextLine().equalsIgnoreCase("y");
        }

        Applicant applicant = new Applicant(id, name, email, phone, field, cgpa, university, selectedSkills, locations);
        applicantManager.addApplicant(applicant);
    }

    private void editApplicant() {
        System.out.println("\nEdit Applicant");
        System.out.print("Enter Applicant ID: ");
        String id = scanner.nextLine();
        Applicant existing = applicantManager.getApplicantByID(id);

        if (existing != null) {
            System.out.print("New Name (leave blank to keep): ");
            String name = scanner.nextLine();
            System.out.print("New Email (leave blank to keep): ");
            String email = scanner.nextLine();
            System.out.print("New Phone (leave blank to keep): ");
            String phone = scanner.nextLine();
            System.out.print("New Field of Study (leave blank to keep): ");
            String field = scanner.nextLine();
            System.out.print("New CGPA (leave blank to keep): ");
            String cgpaStr = scanner.nextLine();
            String university = "TARUMT";

            name = name.isEmpty() ? existing.getName() : name;
            email = email.isEmpty() ? existing.getEmail() : email;
            phone = phone.isEmpty() ? existing.getPhone() : phone;
            field = field.isEmpty() ? existing.getFieldOfStudy() : field;
            double cgpa = cgpaStr.isEmpty() ? existing.getCgpa() : Double.parseDouble(cgpaStr);
            university = university.isEmpty() ? existing.getUniversity() : university;

            // Modify Skills
            ListInterface<Skill> updatedSkills = new DoublyLinkedList<>();
            System.out.print("Do you want to edit skills? (yes/no): ");
            if (scanner.nextLine().equalsIgnoreCase("yes")) {
                boolean keepGoing = true;
                while (keepGoing) {
                    System.out.println("\nSkill Categories:");
                    ListInterface<String> categories = new DoublyLinkedList<>();
                    for (int i = 1; i <= skillList.getNumberOfEntries(); i++) {
                        String cat = skillList.getEntry(i).getSkillCategory();
                        if (!categories.contains(cat)) {
                            categories.add(cat);
                        }
                    }

                    for (int i = 1; i <= categories.getNumberOfEntries(); i++) {
                        System.out.println(i + ". " + categories.getEntry(i));
                    }

                    System.out.print("Choose category #: ");
                    int catIdx = Integer.parseInt(scanner.nextLine());
                    if (catIdx >= 1 && catIdx <= categories.getNumberOfEntries()) {
                        String selectedCategory = categories.getEntry(catIdx);
                        ListInterface<Skill> filtered = new DoublyLinkedList<>();
                        for (int i = 1; i <= skillList.getNumberOfEntries(); i++) {
                            Skill s = skillList.getEntry(i);
                            if (s.getSkillCategory().equalsIgnoreCase(selectedCategory)) {
                                filtered.add(s);
                            }
                        }

                        for (int i = 1; i <= filtered.getNumberOfEntries(); i++) {
                            Skill s = filtered.getEntry(i);
                            System.out.println(i + ". " + s.getSkillTitle());
                        }

                        System.out.print("Enter skill numbers (comma-separated): ");
                        String[] nums = scanner.nextLine().split(",");
                        for (String s : nums) {
                            try {
                                int num = Integer.parseInt(s.trim());
                                if (num >= 1 && num <= filtered.getNumberOfEntries()) {
                                    updatedSkills.add(filtered.getEntry(num));
                                }
                            } catch (NumberFormatException ignored) {
                            }
                        }
                    }

                    System.out.print("Add more skills? (y/n): ");
                    keepGoing = scanner.nextLine().equalsIgnoreCase("y");
                }
            } else {
                updatedSkills = existing.getSkills(); // retain original
            }

            // Modify Locations
            ListInterface<String> updatedLocs = new DoublyLinkedList<>();
            System.out.print("Do you want to edit preferred locations? (y/n): ");
            if (scanner.nextLine().equalsIgnoreCase("y")) {
                boolean keepGoing = true;
                while (keepGoing) {
                    System.out.print("Enter location: ");
                    updatedLocs.add(scanner.nextLine());
                    System.out.print("Add more locations? (y/n): ");
                    keepGoing = scanner.nextLine().equalsIgnoreCase("y");
                }
            } else {
                updatedLocs = existing.getPreferredLocations(); // retain original
            }

            Applicant updated = new Applicant(id, name, email, phone, field, cgpa, university, updatedSkills, updatedLocs);
            applicantManager.editApplicant(id, updated);
        } else {
            System.out.println("Applicant not found.");
        }
    }

    private void deleteApplicant() {
        System.out.print("\nEnter Applicant ID to delete: ");
        String id = scanner.nextLine();
        boolean success = applicantManager.deleteApplicant(id);
        if (!success) {
            System.out.println("Applicant not found.");
        }
    }

    private void viewApplicantSkillReport() {
        ListInterface<Applicant> applicantList = applicantManager.getAllApplicants();
        ListInterface<String> skillNames = new DoublyLinkedList<>();
        ListInterface<Integer> skillCounts = new DoublyLinkedList<>();

        int totalApplicants = applicantList.getNumberOfEntries();

        for (int i = 1; i <= totalApplicants; i++) {
            ListInterface<Skill> skills = applicantList.getEntry(i).getSkills();

            for (int j = 1; j <= skills.getNumberOfEntries(); j++) {
                String skillName = skills.getEntry(j).getSkillTitle();
                boolean found = false;

                for (int k = 1; k <= skillNames.getNumberOfEntries(); k++) {
                    if (skillNames.getEntry(k).equalsIgnoreCase(skillName)) {
                        skillCounts.replace(k, skillCounts.getEntry(k) + 1);
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    skillNames.add(skillName);
                    skillCounts.add(1);
                }
            }
        }

        int totalSkills = skillNames.getNumberOfEntries();

        System.out.println("\n? Applicant Skill Summary:");
        System.out.println("-------------------------------------------------------------");
        System.out.printf("| %-3s | %-30s | %-7s | %-10s |\n", "No", "Skill Name", "# Apps", "% of Apps");
        System.out.println("-------------------------------------------------------------");

        if (totalApplicants == 0 || totalSkills == 0) {
            System.out.println("| No data available to display.                            |");
        } else {
            for (int i = 1; i <= totalSkills; i++) {
                String skill = skillNames.getEntry(i);
                int count = skillCounts.getEntry(i);
                double percentage = ((double) count / totalApplicants) * 100;
                System.out.printf("| %-3d | %-30s | %-7d | %8.2f%% |\n", i, skill, count, percentage);
            }
        }

        System.out.println("-------------------------------------------------------------");
        System.out.printf("Total Applicants: %d\n", totalApplicants);
        System.out.printf("Total Unique Skills: %d\n", totalSkills);
    }

    private void searchApplicants() {
        System.out.println("\nSearch Applicants");
        System.out.println("1. By Name");
        System.out.println("2. By Field of Study");
        System.out.println("0. Back to Menu");

        int option = -1;
        while (true) {
            System.out.print("Enter option: ");
            try {
                option = Integer.parseInt(scanner.nextLine());
                if (option >= 0 && option <= 2) {
                    break;
                }
                System.out.println("Invalid option. Please enter 0, 1, or 2.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number.");
            }
        }

        if (option == 0) {
            return; // Exit back to menu
        }

        String keyword = "";
        while (true) {
            System.out.print("Enter keyword: ");
            keyword = scanner.nextLine().trim().toLowerCase();
            if (!keyword.isEmpty()) {
                break;
            }
            System.out.println("Keyword cannot be empty.");
        }

        ListInterface<Applicant> results = null;
        if (option == 1) {
            results = applicantManager.searchByName(keyword);
        } else if (option == 2) {
            results = applicantManager.searchByField(keyword);
        }

        if (results != null && !results.isEmpty()) {
            for (Applicant app : results) {
                System.out.println(app);
            }
        } else {
            System.out.println("No matching applicants found.");
        }
    }

    private void sortApplicants() {
        System.out.println("\n↕️ Sort Applicants");
        System.out.println("1. By Name");
        System.out.println("2. By CGPA");
        System.out.println("0. Back to Menu");

        int option = -1;
        while (true) {
            System.out.print("Enter option: ");
            try {
                option = Integer.parseInt(scanner.nextLine());
                if (option >= 0 && option <= 2) {
                    break;
                }
                System.out.println("Invalid option. Please enter 0, 1, or 2.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number.");
            }
        }

        if (option == 0) {
            return; // Exit to menu
        }

        switch (option) {
            case 1:
                applicantManager.sortByName();
                break;
            case 2:
                applicantManager.sortByCgpa();
                break;
        }

        System.out.println("\nSorted List:");
        ListInterface<Applicant> list = applicantManager.getAllApplicants();
        for (Applicant app : list) {
            System.out.println(app);
        }
    }

}
