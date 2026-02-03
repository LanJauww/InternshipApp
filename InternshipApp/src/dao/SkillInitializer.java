package dao;

import adt.*;
import entity.Skill;

public class SkillInitializer {

    // Method to return a collection of hard-coded Skill entities
    public ListInterface<Skill> initializeSkills() {
        ListInterface<Skill> skillList = new DoublyLinkedList<>();
        
        // IT & Programming
        skillList.add(new Skill("S001", "Java Programming", 
                "Programming", "Object-oriented programming in Java", "Advanced"));
        skillList.add(new Skill("S002", "Database Management", 
                "Programming", "Managing and querying relational databases", "Intermediate"));
        skillList.add(new Skill("S003", "Cybersecurity", 
                "Security", "Protecting digital assets from unauthorized access", "Intermediate"));
        skillList.add(new Skill("S004", "Cloud Computing", 
                "Technology", "Building and deploying cloud-native apps", "Beginner"));

        // Design
        skillList.add(new Skill("S005", "UI/UX Design", 
                "Design", "Creating user-friendly and visually appealing interfaces", "Intermediate"));
        skillList.add(new Skill("S006", "Graphic Design", 
                "Design", "Designing visual content using Adobe tools", "Advanced"));

        // Finance
        skillList.add(new Skill("S007", "Financial Analysis", 
                "Finance", "Analyzing financial data to assist decision-making", "Advanced"));
        skillList.add(new Skill("S008", "Accounting Principles", 
                "Finance", "Understanding and applying financial accounting standards", "Intermediate"));
        skillList.add(new Skill("S009", "Investment Planning", 
                "Finance", "Developing long-term financial strategies", "Intermediate"));

        // Medical & Healthcare
        skillList.add(new Skill("S010", "First Aid", 
                "Medical", "Basic emergency medical assistance", "Intermediate"));
        skillList.add(new Skill("S011", "Medical Terminology", 
                "Medical", "Understanding terms used in medical settings", "Advanced"));
        skillList.add(new Skill("S012", "Patient Care", 
                "Medical", "Providing empathetic and effective care to patients", "Advanced"));

        // Engineering
        skillList.add(new Skill("S013", "AutoCAD", 
                "Engineering", "Designing blueprints and models using CAD software", "Intermediate"));
        skillList.add(new Skill("S014", "Electrical Circuit Design", 
                "Engineering", "Designing and analyzing electrical systems", "Advanced"));

        // Business & Management
        skillList.add(new Skill("S015", "Project Management", 
                "Management", "Leading teams and delivering projects successfully", "Advanced"));
        skillList.add(new Skill("S016", "Strategic Planning", 
                "Management", "Defining company strategy and vision", "Intermediate"));

        // Analytics & Data
        skillList.add(new Skill("S017", "Data Analysis", 
                "Analytics", "Using tools like Excel and Python to interpret data", "Intermediate"));
        skillList.add(new Skill("S018", "Business Intelligence", 
                "Analytics", "Leveraging dashboards and KPIs for insight", "Intermediate"));

        return skillList;
    }


}
