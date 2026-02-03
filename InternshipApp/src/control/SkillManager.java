package control;

import adt.*;
import entity.Skill;
import java.util.Scanner;

public class SkillManager {
    private ListInterface<Skill> skillList = new DoublyLinkedList<>();

    private JobManager jobManager;

    public SkillManager(ListInterface<Skill> skillList, JobManager jobManager) {
        this.skillList = skillList;
        this.jobManager = jobManager;
    }
    public void addSkillFromInput(Scanner sc) {
        String newID = generateSkillID();

        System.out.println("\n--- Add New Skill ---");
        System.out.print("Enter Skill Title: ");
        String title = sc.nextLine();

        // Get all unique categories
        ListInterface<String> categories = new DoublyLinkedList<>();
        for (int i = 1; i <= skillList.getNumberOfEntries(); i++) {
            String cat = skillList.getEntry(i).getSkillCategory();
            if (!categories.contains(cat)) {
                categories.add(cat);
            }
        }

        // Display and select category
        System.out.println("Select Skill Category:");
        for (int i = 1; i <= categories.getNumberOfEntries(); i++) {
            System.out.println(i + ". " + categories.getEntry(i));
        }
        System.out.print("Enter category number: ");
        int catIndex = Integer.parseInt(sc.nextLine());
        String selectedCategory = categories.getEntry(catIndex);

        // Auto-fill without asking for input
        String defaultDesc = "No description available.";
        String defaultLevel = "Intermediate";

        Skill newSkill = new Skill(newID, title, selectedCategory, defaultDesc, defaultLevel);
        skillList.add(newSkill);

        System.out.println("Skill added: " + newSkill);
    }

    private String generateSkillID() {
        int maxID = 0;
        for (int i = 1; i <= skillList.getNumberOfEntries(); i++) {
            String currentID = skillList.getEntry(i).getSkillID().substring(1); // skip 'S'
            int idNum = Integer.parseInt(currentID);
            if (idNum > maxID) maxID = idNum;
        }
        return String.format("S%03d", maxID + 1);
    }

    public ListInterface<Skill> getAllSkills() {
        return skillList;
    }
    public void removeSkillBySelection(Scanner sc) {
        if (skillList.isEmpty()) {
            System.out.println("️ No skills available to remove.");
            return;
        }

        System.out.println(" Available Skill Categories:");
        ListInterface<String> categories = new DoublyLinkedList<>();
        for (int i = 1; i <= skillList.getNumberOfEntries(); i++) {
            String category = skillList.getEntry(i).getSkillCategory();
            if (!categories.contains(category)) {
                categories.add(category);
            }
        }

        for (int i = 1; i <= categories.getNumberOfEntries(); i++) {
            System.out.println(i + ". " + categories.getEntry(i));
        }

        System.out.print("Select a Skill Category #: ");
        int catIndex = Integer.parseInt(sc.nextLine());
        if (catIndex < 1 || catIndex > categories.getNumberOfEntries()) {
            System.out.println(" Invalid category selection.");
            return;
        }

        String selectedCategory = categories.getEntry(catIndex);

        // Display skills in selected category
        ListInterface<Skill> skillsInCategory = new DoublyLinkedList<>();
        for (int i = 1; i <= skillList.getNumberOfEntries(); i++) {
            Skill s = skillList.getEntry(i);
            if (s.getSkillCategory().equalsIgnoreCase(selectedCategory)) {
                skillsInCategory.add(s);
            }
        }

        if (skillsInCategory.isEmpty()) {
            System.out.println("️ No skills in this category.");
            return;
        }

        System.out.println("\n Skills in [" + selectedCategory + "]:");
        for (int i = 1; i <= skillsInCategory.getNumberOfEntries(); i++) {
            Skill s = skillsInCategory.getEntry(i);
            System.out.println(i + ". " + s.getSkillTitle() + " (" + s.getProficiencyLevel() + ")");
        }

        System.out.print("Enter skill index to remove: ");
        int skillIndex = Integer.parseInt(sc.nextLine());
        if (skillIndex < 1 || skillIndex > skillsInCategory.getNumberOfEntries()) {
            System.out.println(" Invalid skill selection.");
            return;
        }

        Skill toRemove = skillsInCategory.getEntry(skillIndex);

        // Locate and remove from main list
        for (int i = 1; i <= skillList.getNumberOfEntries(); i++) {
            if (skillList.getEntry(i).getSkillID().equals(toRemove.getSkillID())) {
                skillList.remove(i);
                System.out.println("Skill [" + toRemove.getSkillTitle() + "] removed.");
                jobManager.removeJobsBySkill(toRemove.getSkillTitle());
                System.out.println("️Jobs requiring [" + toRemove.getSkillTitle() + "] have also been removed.");
                return;
            }
        }

        System.out.println("Skill not found in list.");
    }
    public void viewSkillCategoriesWithSkills() {
        System.out.println("\n-- Skill Categories --");
        ListInterface<String> seenCats = new DoublyLinkedList<>();
        for (int i = 1; i <= skillList.getNumberOfEntries(); i++) {
            Skill s = skillList.getEntry(i);
            if (!seenCats.contains(s.getSkillCategory())) {
                seenCats.add(s.getSkillCategory());
                System.out.println("\nCategory: " + s.getSkillCategory());
                for (int j = 1; j <= skillList.getNumberOfEntries(); j++) {
                    Skill inner = skillList.getEntry(j);
                    if (inner.getSkillCategory().equals(s.getSkillCategory())) {
                        System.out.println(" - " + inner.getSkillTitle() + " (" + inner.getProficiencyLevel() + ")");
                    }
                }
            }
        }
    }
}
