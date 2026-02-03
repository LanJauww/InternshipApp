package utility;

public class MenuUI {

    private static final String LINE = "+-------------------------------------------+";

    public static void printMainMenu() {
        System.out.println();
        System.out.println(LINE);
        System.out.println("|      PulsR Job & HR Portal - Main Menu    |");
        System.out.println(LINE);
        System.out.printf("| %-2s | %-37s |\n", "1", "Applicant");
        System.out.printf("| %-2s | %-37s |\n", "2", "Staff");
        System.out.printf("| %-2s | %-37s |\n", "3", "View Matching Report");
        System.out.printf("| %-2s | %-37s |\n", "4", "Show Interview");
        System.out.printf("| %-2s | %-37s |\n", "0", "Quit");
        System.out.println(LINE);
        System.out.print("Select an option >> ");
    }

    public static void printStaffMenu() {
        System.out.println();
        System.out.println(LINE);
        System.out.println("|               Staff Menu                  |");
        System.out.println(LINE);
        System.out.printf("| %-2s | %-37s |\n", "1", "Job Management");
        System.out.printf("| %-2s | %-37s |\n", "2", "Company Management");
        System.out.printf("| %-2s | %-37s |\n", "3", "Skill Category Management");
        System.out.printf("| %-2s | %-37s |\n", "0", "Logout");
        System.out.println(LINE);
        System.out.print("Select an option >> ");
    }

    public static void printJobMenu() {
        System.out.println();
        System.out.println(LINE);
        System.out.println("|            Job Management Menu            |");
        System.out.println(LINE);
        System.out.printf("| %-2s | %-37s |\n", "1", "Add Job Posting");
        System.out.printf("| %-2s | %-37s |\n", "2", "Update Job Posting");
        System.out.printf("| %-2s | %-37s |\n", "3", "Remove Job Posting");
        System.out.printf("| %-2s | %-37s |\n", "4", "List Jobs");
        System.out.printf("| %-2s | %-37s |\n", "5", "Filter Jobs");
        System.out.printf("| %-2s | %-37s |\n", "6", "Generate Job Summary Report");
        System.out.printf("| %-2s | %-37s |\n", "0", "Back");
        System.out.println(LINE);
        System.out.print("Select an option >> ");
    }

    public static void printCompanyMenu() {
        System.out.println();
        System.out.println(LINE);
        System.out.println("|          Company Management Menu          |");
        System.out.println(LINE);
        System.out.printf("| %-2s | %-37s |\n", "1", "Add Company");
        System.out.printf("| %-2s | %-37s |\n", "2", "Remove Company");
        System.out.printf("| %-2s | %-37s |\n", "3", "List Companies");
        System.out.printf("| %-2s | %-37s |\n", "0", "Back");
        System.out.println(LINE);
        System.out.print("Select an option >> ");
    }

    public static void printSkillMenu() {
        System.out.println();
        System.out.println(LINE);
        System.out.println("|       Skill Category Management Menu      |");
        System.out.println(LINE);
        System.out.printf("| %-2s | %-37s |\n", "1", "Add Skill Category");
        System.out.printf("| %-2s | %-37s |\n", "2", "Remove Skill Category");
        System.out.printf("| %-2s | %-37s |\n", "3", "View Skill Categories and Skills");
        System.out.printf("| %-2s | %-37s |\n", "0", "Back");
        System.out.println(LINE);
        System.out.print("Select an option >> ");
    }
}
