package entity;

import java.io.Serializable;


public class Skill implements Serializable {
    private String skillID;
    private String skillTitle;
    private String skillCategory;
    private String description;
    private String proficiencyLevel;

    public Skill(String skillID, String skillTitle, String skillCategory, String description, String proficiencyLevel) {
        this.skillID = skillID;
        this.skillTitle = skillTitle;
        this.skillCategory = skillCategory;
        this.description = description;
        this.proficiencyLevel = proficiencyLevel;
    }

    public String getSkillID() {
        return skillID;
    }

    public void setSkillID(String skillID) {
        this.skillID = skillID;
    }

    public String getSkillTitle() {
        return skillTitle;
    }

    public void setSkillTitle(String skillTitle) {
        this.skillTitle = skillTitle;
    }

    public String getSkillCategory() {
        return skillCategory;
    }

    public void setSkillCategory(String skillCategory) {
        this.skillCategory = skillCategory;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getProficiencyLevel() {
        return proficiencyLevel;
    }

    public void setProficiencyLevel(String proficiencyLevel) {
        this.proficiencyLevel = proficiencyLevel;
    }

    @Override
    public String toString() {
        return String.format("Skill ID: %s | Title: %s | Category: %s | Level: %s | Description: %s",
                skillID, skillTitle, skillCategory, proficiencyLevel, description);
    }
}
