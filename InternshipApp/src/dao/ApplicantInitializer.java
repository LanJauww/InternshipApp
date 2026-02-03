package dao;

import adt.DoublyLinkedList;
import adt.ListInterface;
import entity.Applicant;
import entity.Skill;

public class ApplicantInitializer {

    public ListInterface<Applicant> initializeApplicants() {
        ListInterface<Applicant> applicants = new DoublyLinkedList<>();

        // Applicant 1: Computer Science
        ListInterface<Skill> skills1 = new DoublyLinkedList<>();
        skills1.add(new Skill("S001", "Java Programming", "Software", "Proficient in Java SE", "Advanced"));
        skills1.add(new Skill("S002", "Data Structures", "Computer Science", "Knowledge of LinkedLists, Trees", "Intermediate"));

        ListInterface<String> locations1 = new DoublyLinkedList<>();
        locations1.add("Kuala Lumpur");
        locations1.add("Cyberjaya");

        applicants.add(new Applicant("A001", "Alice Tan", "alice@example.com", "0123456789", "Computer Science", 3.75, "TARUMT", skills1, locations1));

        // Applicant 2: Accounting
        ListInterface<Skill> skills2 = new DoublyLinkedList<>();
        skills2.add(new Skill("S003", "Accounting", "Finance", "Familiar with bookkeeping", "Intermediate"));
        skills2.add(new Skill("S004", "Excel", "Productivity", "Advanced spreadsheet usage", "Advanced"));

        ListInterface<String> locations2 = new DoublyLinkedList<>();
        locations2.add("Penang");

        applicants.add(new Applicant("A002", "Bob Lim", "bob@example.com", "0138887777", "Accounting", 3.40, "TARUMT", skills2, locations2));

        // Applicant 3: AI/ML
        ListInterface<Skill> skills3 = new DoublyLinkedList<>();
        skills3.add(new Skill("S005", "Python", "Programming", "Used for scripting and data analysis", "Advanced"));
        skills3.add(new Skill("S006", "Machine Learning", "AI", "Knowledge in supervised models", "Intermediate"));

        ListInterface<String> locations3 = new DoublyLinkedList<>();
        locations3.add("Johor Bahru");
        locations3.add("Kuala Lumpur");

        applicants.add(new Applicant("A003", "Chong Wei", "chong@example.com", "0149998888", "Artificial Intelligence", 3.90, "TARUMT", skills3, locations3));

        // Applicant 4: Marketing
        ListInterface<Skill> skills4 = new DoublyLinkedList<>();
        skills4.add(new Skill("S007", "Digital Marketing", "Marketing", "Social media campaigns and SEO", "Advanced"));
        skills4.add(new Skill("S008", "Graphic Design", "Design", "Uses Canva and Photoshop", "Intermediate"));

        ListInterface<String> locations4 = new DoublyLinkedList<>();
        locations4.add("Shah Alam");
        locations4.add("Petaling Jaya");

        applicants.add(new Applicant("A004", "Devi Menon", "devi.menon@example.com", "0168881122", "Marketing", 3.68, "TARUMT", skills4, locations4));

        // Applicant 5: Mechanical Engineering
        ListInterface<Skill> skills5 = new DoublyLinkedList<>();
        skills5.add(new Skill("S009", "SolidWorks", "Engineering", "CAD modeling and design", "Advanced"));
        skills5.add(new Skill("S010", "Thermodynamics", "Engineering", "Understanding of heat transfer", "Intermediate"));

        ListInterface<String> locations5 = new DoublyLinkedList<>();
        locations5.add("Seremban");

        applicants.add(new Applicant("A005", "Ethan Chong", "ethan.c@example.com", "0177776666", "Mechanical Engineering", 3.55, "TARUMT", skills5, locations5));

        // Applicant 6: Biomedical
        ListInterface<Skill> skills6 = new DoublyLinkedList<>();
        skills6.add(new Skill("S011", "Research Analysis", "Biomedical", "Lab work and data interpretation", "Advanced"));

        ListInterface<String> locations6 = new DoublyLinkedList<>();
        locations6.add("Kuantan");

        applicants.add(new Applicant("A006", "Farah Izzati", "farah.izzati@example.com", "0182221111", "Biomedical Sciences", 3.88, "TARUMT", skills6, locations6));

        // Applicant 7: Business Administration
        ListInterface<Skill> skills7 = new DoublyLinkedList<>();
        skills7.add(new Skill("S012", "Project Management", "Business", "Handles scheduling and team leadership", "Intermediate"));
        skills7.add(new Skill("S013", "Public Speaking", "Communication", "Experienced in presentations", "Advanced"));

        ListInterface<String> locations7 = new DoublyLinkedList<>();
        locations7.add("Kota Kinabalu");

        applicants.add(new Applicant("A007", "Goh Jun Wei", "goh.jw@example.com", "0113456789", "Business Administration", 3.60, "TARUMT", skills7, locations7));

        // Applicant 8: Information Security
        ListInterface<Skill> skills8 = new DoublyLinkedList<>();
        skills8.add(new Skill("S014", "Cybersecurity", "IT", "Understands network and software security principles", "Advanced"));
        skills8.add(new Skill("S015", "System Design", "IT", "Architecture level system thinking", "Intermediate"));

        ListInterface<String> locations8 = new DoublyLinkedList<>();
        locations8.add("Cyberjaya");
        locations8.add("Shah Alam");

        applicants.add(new Applicant("A008", "Hannah Wong", "hannah.w@example.com", "0191122334", "Cybersecurity", 3.60, "TARUMT", skills8, locations8));

        // Applicant 9: Finance & Risk
        ListInterface<Skill> skills9 = new DoublyLinkedList<>();
        skills9.add(new Skill("S016", "Financial Analysis", "Finance", "Able to assess and model financial risks", "Advanced"));
        skills9.add(new Skill("S017", "Risk Management", "Finance", "Understands credit and operational risk", "Intermediate"));

        ListInterface<String> locations9 = new DoublyLinkedList<>();
        locations9.add("Penang");
        locations9.add("Shah Alam");

        applicants.add(new Applicant("A009", "Imran Zakaria", "imran.z@example.com", "0107766554", "Finance", 3.45, "TARUMT", skills9, locations9));

        // Applicant 10: UI/UX + Web Development
        ListInterface<Skill> skills10 = new DoublyLinkedList<>();
        skills10.add(new Skill("S018", "UI/UX Design", "Design", "Experienced with user flows and Figma", "Advanced"));
        skills10.add(new Skill("S019", "Web Development", "Software", "Frontend and backend experience", "Intermediate"));

        ListInterface<String> locations10 = new DoublyLinkedList<>();
        locations10.add("Petaling Jaya");
        locations10.add("Cyberjaya");

        applicants.add(new Applicant("A010", "Jessica Lee", "jessica.lee@example.com", "0129988776", "Software Design", 3.72, "TARUMT", skills10, locations10));

        // Applicant 11: Backend & Cloud
        ListInterface<Skill> skills11 = new DoublyLinkedList<>();
        skills11.add(new Skill("S020", "Java Programming", "Software", "Experienced in Spring Boot", "Advanced"));
        skills11.add(new Skill("S021", "Cloud Computing", "IT", "Knowledge of AWS and Azure", "Intermediate"));

        ListInterface<String> locations11 = new DoublyLinkedList<>();
        locations11.add("Cyberjaya");
        locations11.add("Kuala Lumpur");

        applicants.add(new Applicant("A011", "Kevin Low", "kevin.low@example.com", "0111112222", "Computer Science", 3.58, "TARUMT", skills11, locations11));

        // Applicant 12: Finance & Analysis
        ListInterface<Skill> skills12 = new DoublyLinkedList<>();
        skills12.add(new Skill("S022", "Accounting", "Finance", "Bookkeeping, financial statements", "Intermediate"));
        skills12.add(new Skill("S023", "Financial Analysis", "Finance", "Strong Excel modeling", "Advanced"));

        ListInterface<String> locations12 = new DoublyLinkedList<>();
        locations12.add("Kuala Lumpur");
        locations12.add("Petaling Jaya");

        applicants.add(new Applicant("A012", "Liyana Amir", "liyana.amir@example.com", "0132223344", "Accounting", 3.41, "TARUMT", skills12, locations12));

        // Applicant 13: Network & Support
        ListInterface<Skill> skills13 = new DoublyLinkedList<>();
        skills13.add(new Skill("S024", "Networking", "IT", "CCNA certified, understands routing & switching", "Advanced"));
        skills13.add(new Skill("S025", "Technical Support", "IT", "Helpdesk troubleshooting", "Intermediate"));

        ListInterface<String> locations13 = new DoublyLinkedList<>();
        locations13.add("Kuala Lumpur");

        applicants.add(new Applicant("A013", "Muhammad Hafiz", "hafiz.m@example.com", "0174445566", "Information Technology", 3.35, "TARUMT", skills13, locations13));

        // Applicant 14: Marketing & Business
        ListInterface<Skill> skills14 = new DoublyLinkedList<>();
        skills14.add(new Skill("S026", "Strategic Planning", "Business", "Develops marketing strategies", "Advanced"));
        skills14.add(new Skill("S027", "Project Management", "Business", "Leads cross-functional teams", "Intermediate"));

        ListInterface<String> locations14 = new DoublyLinkedList<>();
        locations14.add("Shah Alam");
        locations14.add("Petaling Jaya");

        applicants.add(new Applicant("A014", "Nurul Sabrina", "sabrina.n@example.com", "0189996677", "Marketing", 3.60, "TARUMT", skills14, locations14));

        // Applicant 15: Full Stack Dev
        ListInterface<Skill> skills15 = new DoublyLinkedList<>();
        skills15.add(new Skill("S028", "Java Programming", "Software", "Strong with REST APIs", "Advanced"));
        skills15.add(new Skill("S029", "Web Development", "Software", "HTML/CSS/JS/React", "Intermediate"));

        ListInterface<String> locations15 = new DoublyLinkedList<>();
        locations15.add("Petaling Jaya");

        applicants.add(new Applicant("A015", "Tan Wei Jie", "weijie.tan@example.com", "0161234567", "Software Engineering", 3.67, "TARUMT", skills15, locations15));

        // Applicant 16: Retail Ops
        ListInterface<Skill> skills16 = new DoublyLinkedList<>();
        skills16.add(new Skill("S030", "Retail Operations", "Retail", "Manages sales floor, staff scheduling", "Advanced"));
        skills16.add(new Skill("S031", "Inventory Management", "Retail", "Tracks stock levels", "Intermediate"));

        ListInterface<String> locations16 = new DoublyLinkedList<>();
        locations16.add("Shah Alam");
        locations16.add("Kuala Lumpur");

        applicants.add(new Applicant("A016", "Melissa Tan", "mel.tan@example.com", "0112223344", "Retail Management", 3.30, "TARUMT", skills16, locations16));

        // Applicant 17: DevOps
        ListInterface<Skill> skills17 = new DoublyLinkedList<>();
        skills17.add(new Skill("S032", "DevOps", "IT", "CI/CD, Docker, Jenkins", "Advanced"));
        skills17.add(new Skill("S033", "Cloud Computing", "IT", "AWS deployment", "Intermediate"));

        ListInterface<String> locations17 = new DoublyLinkedList<>();
        locations17.add("Kuala Lumpur");

        applicants.add(new Applicant("A017", "Ravi Shankar", "ravi.shankar@example.com", "0123334445", "Computer Science", 3.42, "TARUMT", skills17, locations17));

        // Applicant 18: Data Engineer
        ListInterface<Skill> skills18 = new DoublyLinkedList<>();
        skills18.add(new Skill("S034", "Database Management", "Data", "SQL, NoSQL expertise", "Advanced"));
        skills18.add(new Skill("S035", "Data Analytics", "Data", "ETL pipelines and dashboards", "Intermediate"));

        ListInterface<String> locations18 = new DoublyLinkedList<>();
        locations18.add("Cyberjaya");

        applicants.add(new Applicant("A018", "Chen Jia Hao", "jiahao.chen@example.com", "0139992211", "Data Engineering", 3.70, "TARUMT", skills18, locations18));

        // Applicant 19: Machine Learning
        ListInterface<Skill> skills19 = new DoublyLinkedList<>();
        skills19.add(new Skill("S036", "Machine Learning", "AI", "TensorFlow, regression models", "Advanced"));
        skills19.add(new Skill("S037", "Python", "Programming", "Data preprocessing", "Advanced"));

        ListInterface<String> locations19 = new DoublyLinkedList<>();
        locations19.add("Kuala Lumpur");

        applicants.add(new Applicant("A019", "Zhi Ling", "z.ling@example.com", "0148887766", "AI", 3.85, "TARUMT", skills19, locations19));

        // Applicant 20: Instructional Design
        ListInterface<Skill> skills20 = new DoublyLinkedList<>();
        skills20.add(new Skill("S038", "Instructional Design", "Education", "Creates engaging content", "Advanced"));
        skills20.add(new Skill("S039", "Leadership", "Business", "Team guidance & initiative", "Intermediate"));

        ListInterface<String> locations20 = new DoublyLinkedList<>();
        locations20.add("Shah Alam");

        applicants.add(new Applicant("A020", "Elaine Koo", "elaine.koo@example.com", "0171112233", "Education", 3.56, "TARUMT", skills20, locations20));

        // Applicant 21: Communication
        ListInterface<Skill> skills21 = new DoublyLinkedList<>();
        skills21.add(new Skill("S040", "Communication", "Soft Skills", "Strong interpersonal communication", "Advanced"));
        skills21.add(new Skill("S041", "Counseling", "Education", "Guidance and student support", "Intermediate"));

        ListInterface<String> locations21 = new DoublyLinkedList<>();
        locations21.add("Johor Bahru");

        applicants.add(new Applicant("A021", "Hariz Daniel", "hariz.d@example.com", "0109998877", "Psychology", 3.33, "TARUMT", skills21, locations21));

        // Applicant 22: UX/UI
        ListInterface<Skill> skills22 = new DoublyLinkedList<>();
        skills22.add(new Skill("S042", "UI/UX Design", "Design", "Wireframes, Figma, user flow", "Advanced"));
        skills22.add(new Skill("S043", "Creativity", "Design", "Visual ideation and prototyping", "Intermediate"));

        ListInterface<String> locations22 = new DoublyLinkedList<>();
        locations22.add("Petaling Jaya");

        applicants.add(new Applicant("A022", "Amanda Yeo", "amanda.yeo@example.com", "0185678901", "Digital Design", 3.62, "TARUMT", skills22, locations22));

        // Applicant 23: Cybersecurity
        ListInterface<Skill> skills23 = new DoublyLinkedList<>();
        skills23.add(new Skill("S044", "Cybersecurity", "IT", "Threat modeling & prevention", "Advanced"));
        skills23.add(new Skill("S045", "Documentation", "IT", "Report writing and SOPs", "Intermediate"));

        ListInterface<String> locations23 = new DoublyLinkedList<>();
        locations23.add("Cyberjaya");
        locations23.add("Petaling Jaya");

        applicants.add(new Applicant("A023", "Anand Krishnan", "anand.k@example.com", "0199988776", "Cybersecurity", 3.68, "TARUMT", skills23, locations23));

        // Applicant 24: Education Tech
        ListInterface<Skill> skills24 = new DoublyLinkedList<>();
        skills24.add(new Skill("S046", "Technology Integration", "Education", "EdTech tools & LMS", "Advanced"));
        skills24.add(new Skill("S047", "Multimedia Design", "Education", "Interactive e-learning content", "Intermediate"));

        ListInterface<String> locations24 = new DoublyLinkedList<>();
        locations24.add("Penang");

        applicants.add(new Applicant("A024", "Chloe Liew", "chloe.liew@example.com", "0114455667", "Educational Technology", 3.59, "TARUMT", skills24, locations24));

        // Applicant 25: Software QA
        ListInterface<Skill> skills25 = new DoublyLinkedList<>();
        skills25.add(new Skill("S048", "Testing", "Software", "Manual and automated test cases", "Advanced"));
        skills25.add(new Skill("S049", "Documentation", "Software", "Bug reports and test plans", "Intermediate"));

        ListInterface<String> locations25 = new DoublyLinkedList<>();
        locations25.add("Petaling Jaya");

        applicants.add(new Applicant("A025", "Firdaus Hakim", "firdaus.h@example.com", "0127788990", "Software Testing", 3.47, "TARUMT", skills25, locations25));

        // Applicant 26: Java Developer
        ListInterface<Skill> skills26 = new DoublyLinkedList<>();
        skills26.add(new Skill("S050", "Java Programming", "Software", "REST APIs and multithreading", "Advanced"));
        skills26.add(new Skill("S051", "System Design", "Software", "Microservices architecture", "Intermediate"));

        ListInterface<String> locations26 = new DoublyLinkedList<>();
        locations26.add("Kuala Lumpur");

        applicants.add(new Applicant("A026", "Lim Siew Yi", "siewyi.lim@example.com", "0134446677", "Software Engineering", 3.76, "TARUMT", skills26, locations26));

        // Applicant 27: Financial Advisor
        ListInterface<Skill> skills27 = new DoublyLinkedList<>();
        skills27.add(new Skill("S052", "Investment Strategy", "Finance", "Portfolio balancing", "Advanced"));
        skills27.add(new Skill("S053", "Risk Management", "Finance", "Predictive models", "Intermediate"));

        ListInterface<String> locations27 = new DoublyLinkedList<>();
        locations27.add("Penang");
        locations27.add("Cyberjaya");

        applicants.add(new Applicant("A027", "Tan Jia Qi", "jiaqi.tan@example.com", "0129988776", "Finance", 3.66, "TARUMT", skills27, locations27));

        // Applicant 28: DevOps
        ListInterface<Skill> skills28 = new DoublyLinkedList<>();
        skills28.add(new Skill("S054", "DevOps", "IT", "CI/CD pipelines, Jenkins", "Advanced"));
        skills28.add(new Skill("S055", "Database Management", "IT", "RDBMS and NoSQL", "Intermediate"));

        ListInterface<String> locations28 = new DoublyLinkedList<>();
        locations28.add("Cyberjaya");

        applicants.add(new Applicant("A028", "Arvind Raj", "arvind.raj@example.com", "0187654321", "Computer Systems", 3.53, "TARUMT", skills28, locations28));

        // Applicant 29: UX Research
        ListInterface<Skill> skills29 = new DoublyLinkedList<>();
        skills29.add(new Skill("S056", "UI/UX Design", "Design", "Wireframing and usability testing", "Advanced"));
        skills29.add(new Skill("S057", "Communication", "Soft Skills", "Focus group facilitation", "Intermediate"));

        ListInterface<String> locations29 = new DoublyLinkedList<>();
        locations29.add("Petaling Jaya");

        applicants.add(new Applicant("A029", "Wong Mei Ling", "mei.wong@example.com", "0178899001", "UX Design", 3.70, "TARUMT", skills29, locations29));

        // Applicant 30: Network Admin
        ListInterface<Skill> skills30 = new DoublyLinkedList<>();
        skills30.add(new Skill("S058", "Networking", "IT", "LAN/WAN protocols", "Advanced"));
        skills30.add(new Skill("S059", "Cybersecurity", "IT", "Basic firewall configuration", "Intermediate"));

        ListInterface<String> locations30 = new DoublyLinkedList<>();
        locations30.add("Kuala Lumpur");

        applicants.add(new Applicant("A030", "Zulkarnain Ahmad", "zul.a@example.com", "0162345678", "Networking", 3.48, "TARUMT", skills30, locations30));

        // Applicant 31: Marketing Analyst
        ListInterface<Skill> skills31 = new DoublyLinkedList<>();
        skills31.add(new Skill("S060", "Market Analysis", "Marketing", "Survey interpretation", "Advanced"));
        skills31.add(new Skill("S061", "Strategic Planning", "Business", "Campaign forecasting", "Intermediate"));

        ListInterface<String> locations31 = new DoublyLinkedList<>();
        locations31.add("Penang");
        locations31.add("Shah Alam");

        applicants.add(new Applicant("A031", "Shalini Nair", "shalini.nair@example.com", "0117654321", "Marketing", 3.60, "TARUMT", skills31, locations31));

        // Applicant 32: Customer Experience
        ListInterface<Skill> skills32 = new DoublyLinkedList<>();
        skills32.add(new Skill("S062", "Customer Service", "Retail", "Conflict resolution", "Advanced"));
        skills32.add(new Skill("S063", "Retail Operations", "Retail", "POS and staff coordination", "Intermediate"));

        ListInterface<String> locations32 = new DoublyLinkedList<>();
        locations32.add("Johor Bahru");

        applicants.add(new Applicant("A032", "Lee Boon Kiat", "boon.lee@example.com", "0123344556", "Retail Management", 3.22, "TARUMT", skills32, locations32));

        // Applicant 33: Education Strategist
        ListInterface<Skill> skills33 = new DoublyLinkedList<>();
        skills33.add(new Skill("S064", "Instructional Design", "Education", "Curriculum builder", "Advanced"));
        skills33.add(new Skill("S065", "Strategic Planning", "Education", "Academic program mapping", "Intermediate"));

        ListInterface<String> locations33 = new DoublyLinkedList<>();
        locations33.add("Shah Alam");

        applicants.add(new Applicant("A033", "Nor Aina", "nor.aina@example.com", "0197778889", "Education", 3.65, "TARUMT", skills33, locations33));

        // Applicant 34: Software Tester
        ListInterface<Skill> skills34 = new DoublyLinkedList<>();
        skills34.add(new Skill("S066", "Testing", "Software", "Selenium, unit testing", "Advanced"));
        skills34.add(new Skill("S067", "Documentation", "Software", "Bug tracking", "Intermediate"));

        ListInterface<String> locations34 = new DoublyLinkedList<>();
        locations34.add("Petaling Jaya");

        applicants.add(new Applicant("A034", "Fatin Kamila", "fatin.k@example.com", "0105566778", "Software Testing", 3.40, "TARUMT", skills34, locations34));

        // Applicant 35: Mobile Developer
        ListInterface<Skill> skills35 = new DoublyLinkedList<>();
        skills35.add(new Skill("S068", "Java Programming", "Software", "Android SDK", "Advanced"));
        skills35.add(new Skill("S069", "UI/UX Design", "Mobile", "Mobile-friendly interfaces", "Intermediate"));

        ListInterface<String> locations35 = new DoublyLinkedList<>();
        locations35.add("Cyberjaya");

        applicants.add(new Applicant("A035", "Yap Wei Xuan", "wei.yap@example.com", "0171122443", "Mobile Computing", 3.63, "TARUMT", skills35, locations35));

        // Applicant 36: Technical Writer
        ListInterface<Skill> skills36 = new DoublyLinkedList<>();
        skills36.add(new Skill("S070", "Documentation", "Writing", "Technical SOPs and manuals", "Advanced"));
        skills36.add(new Skill("S071", "Communication", "Writing", "Clear technical explanations", "Intermediate"));

        ListInterface<String> locations36 = new DoublyLinkedList<>();
        locations36.add("Kuala Lumpur");

        applicants.add(new Applicant("A036", "Rachel Goh", "rachel.goh@example.com", "0134442211", "Technical Writing", 3.49, "TARUMT", skills36, locations36));

        // Applicant 37: eLearning Developer
        ListInterface<Skill> skills37 = new DoublyLinkedList<>();
        skills37.add(new Skill("S072", "Multimedia Design", "Education", "eLearning content development", "Advanced"));
        skills37.add(new Skill("S073", "Technology Integration", "EdTech", "Moodle, Google Classroom", "Intermediate"));

        ListInterface<String> locations37 = new DoublyLinkedList<>();
        locations37.add("Cyberjaya");
        locations37.add("Penang");

        applicants.add(new Applicant("A037", "Jonathan Tan", "jon.tan@example.com", "0189876543", "Educational Technology", 3.52, "TARUMT", skills37, locations37));

        // Applicant 38: Full Stack Dev
        ListInterface<Skill> skills38 = new DoublyLinkedList<>();
        skills38.add(new Skill("S074", "Web Development", "Software", "React & Node.js", "Advanced"));
        skills38.add(new Skill("S075", "Database Management", "Software", "PostgreSQL", "Intermediate"));

        ListInterface<String> locations38 = new DoublyLinkedList<>();
        locations38.add("Petaling Jaya");

        applicants.add(new Applicant("A038", "Darren Chua", "darren.c@example.com", "0121234567", "Software Engineering", 3.74, "TARUMT", skills38, locations38));

        // Applicant 39: HR & Payroll
        ListInterface<Skill> skills39 = new DoublyLinkedList<>();
        skills39.add(new Skill("S076", "HR Software", "Business", "Payroll and employee tracking", "Advanced"));
        skills39.add(new Skill("S077", "Documentation", "HR", "HR reporting", "Intermediate"));

        ListInterface<String> locations39 = new DoublyLinkedList<>();
        locations39.add("Petaling Jaya");

        applicants.add(new Applicant("A039", "Meera Singh", "meera.singh@example.com", "0192233445", "Human Resources", 3.51, "TARUMT", skills39, locations39));

        // Applicant 40: AI Research Assistant
        ListInterface<Skill> skills40 = new DoublyLinkedList<>();
        skills40.add(new Skill("S078", "Machine Learning", "AI", "NLP, image recognition", "Advanced"));
        skills40.add(new Skill("S079", "Python", "AI", "Pandas, NumPy", "Advanced"));

        ListInterface<String> locations40 = new DoublyLinkedList<>();
        locations40.add("Kuala Lumpur");

        applicants.add(new Applicant("A040", "Teoh Sheng", "teoh.s@example.com", "0172211334", "AI", 3.88, "TARUMT", skills40, locations40));

        // Applicant 41: Store Ops
        ListInterface<Skill> skills41 = new DoublyLinkedList<>();
        skills41.add(new Skill("S080", "Retail Operations", "Retail", "POS, scheduling", "Advanced"));
        skills41.add(new Skill("S081", "Compliance", "Retail", "Safety and regulation", "Intermediate"));

        ListInterface<String> locations41 = new DoublyLinkedList<>();
        locations41.add("Penang");

        applicants.add(new Applicant("A041", "Omar Farid", "omar.farid@example.com", "0123344112", "Retail Management", 3.29, "TARUMT", skills41, locations41));

        // Applicant 42: Web Dev
        ListInterface<Skill> skills42 = new DoublyLinkedList<>();
        skills42.add(new Skill("S082", "Web Development", "Software", "Responsive UI, backend APIs", "Advanced"));
        skills42.add(new Skill("S083", "UI/UX Design", "Design", "User journey creation", "Intermediate"));

        ListInterface<String> locations42 = new DoublyLinkedList<>();
        locations42.add("Kuala Lumpur");

        applicants.add(new Applicant("A042", "Phoebe Goh", "phoebe.g@example.com", "0191234567", "Computer Science", 3.74, "TARUMT", skills42, locations42));

        // Applicant 43: Education & Comms
        ListInterface<Skill> skills43 = new DoublyLinkedList<>();
        skills43.add(new Skill("S084", "Communication", "Soft Skills", "Mentorship and advising", "Advanced"));
        skills43.add(new Skill("S085", "Strategic Planning", "Education", "Curriculum vision", "Intermediate"));

        ListInterface<String> locations43 = new DoublyLinkedList<>();
        locations43.add("Shah Alam");

        applicants.add(new Applicant("A043", "Qistina Mazlan", "qistina.maz@example.com", "0138889991", "Education", 3.61, "TARUMT", skills43, locations43));

        // Applicant 44: Business Ops
        ListInterface<Skill> skills44 = new DoublyLinkedList<>();
        skills44.add(new Skill("S086", "Project Management", "Business", "Scope planning", "Advanced"));
        skills44.add(new Skill("S087", "Leadership", "Business", "Team building", "Intermediate"));

        ListInterface<String> locations44 = new DoublyLinkedList<>();
        locations44.add("Petaling Jaya");

        applicants.add(new Applicant("A044", "Rachel Ong", "rachel.ong@example.com", "0117766554", "Business Administration", 3.50, "TARUMT", skills44, locations44));

        // Applicant 45: Support & Infrastructure
        ListInterface<Skill> skills45 = new DoublyLinkedList<>();
        skills45.add(new Skill("S088", "Technical Support", "IT", "Diagnostics & user training", "Advanced"));
        skills45.add(new Skill("S089", "Networking", "IT", "Basic routing", "Intermediate"));

        ListInterface<String> locations45 = new DoublyLinkedList<>();
        locations45.add("Cyberjaya");

        applicants.add(new Applicant("A045", "Samuel Chong", "samuel.chong@example.com", "0184455662", "Information Technology", 3.52, "TARUMT", skills45, locations45));

        // Applicant 46: Software Dev (Java)
        ListInterface<Skill> skills46 = new DoublyLinkedList<>();
        skills46.add(new Skill("S090", "Java Programming", "Software", "RESTful services & multithreading", "Advanced"));
        skills46.add(new Skill("S091", "Systems Analysis", "Software", "Requirements documentation", "Intermediate"));
        
        ListInterface<String> locations46 = new DoublyLinkedList<>();
        locations46.add("Kuala Lumpur");
        
        applicants.add(new Applicant("A046", "Irfan Nasir", "irfan.n@example.com", "0133344555", "Computer Science", 3.67, "TARUMT", skills46, locations46));

        // Applicant 47: AI/ML
        ListInterface<Skill> skills47 = new DoublyLinkedList<>();
        skills47.add(new Skill("S092", "Machine Learning", "AI", "Deep learning & NLP", "Advanced"));
        skills47.add(new Skill("S093", "Python", "Programming", "ML libraries usage", "Intermediate"));
        
        ListInterface<String> locations47 = new DoublyLinkedList<>();
        locations47.add("Kuala Lumpur");
        
        applicants.add(new Applicant("A047", "Lydia Chan", "lydia.chan@example.com", "0112233445", "Artificial Intelligence", 3.78, "TARUMT", skills47, locations47));

        // Applicant 48: DevOps & Testing
        ListInterface<Skill> skills48 = new DoublyLinkedList<>();
        skills48.add(new Skill("S094", "DevOps", "IT", "Terraform, Jenkins", "Advanced"));
        skills48.add(new Skill("S095", "Testing", "Software", "CI testing strategy", "Intermediate"));
        
        ListInterface<String> locations48 = new DoublyLinkedList<>();
        locations48.add("Petaling Jaya");
        
        applicants.add(new Applicant("A048", "Michael Tew", "michael.tew@example.com", "0145566778", "Software Engineering", 3.59, "TARUMT", skills48, locations48));

        // Applicant 49: Finance & Investment
        ListInterface<Skill> skills49 = new DoublyLinkedList<>();
        skills49.add(new Skill("S096", "Investment Strategy", "Finance", "Portfolio mgmt & risk hedging", "Advanced"));
        skills49.add(new Skill("S097", "Financial Analysis", "Finance", "Equity & bond analysis", "Intermediate"));
        
        ListInterface<String> locations49 = new DoublyLinkedList<>();
        locations49.add("Penang");
        
        applicants.add(new Applicant("A049", "Neelam Rai", "neelam.rai@example.com", "0123344668", "Finance", 3.61, "TARUMT", skills49, locations49));

        // Applicant 50: UX/UI Designer
        ListInterface<Skill> skills50 = new DoublyLinkedList<>();
        skills50.add(new Skill("S098", "UI/UX Design", "Design", "Adobe XD, user journey design", "Advanced"));
        skills50.add(new Skill("S099", "Creativity", "Design", "Wireframing", "Intermediate"));
        
        ListInterface<String> locations50 = new DoublyLinkedList<>();
        locations50.add("Cyberjaya");
        
        applicants.add(new Applicant("A050", "Vivian Yong", "vivian.y@example.com", "0185544777", "Design", 3.54, "TARUMT", skills50, locations50));

        // Applicant 51: Accounting & Audit
        ListInterface<Skill> skills51 = new DoublyLinkedList<>();
        skills51.add(new Skill("S100", "Accounting", "Finance", "Management accounting", "Advanced"));
        skills51.add(new Skill("S101", "Audit", "Finance", "Audit sampling & compliance", "Intermediate"));
        
        ListInterface<String> locations51 = new DoublyLinkedList<>();
        locations51.add("Shah Alam");
        
        applicants.add(new Applicant("A051", "Yap Jun Hao", "junhao.yap@example.com", "0129988771", "Accounting", 3.50, "TARUMT", skills51, locations51));

        // Applicant 52: IT & Networking
        ListInterface<Skill> skills52 = new DoublyLinkedList<>();
        skills52.add(new Skill("S102", "Networking", "IT", "Troubleshooting, router configs", "Advanced"));
        skills52.add(new Skill("S103", "Technical Support", "IT", "Remote diagnostics", "Intermediate"));
        
        ListInterface<String> locations52 = new DoublyLinkedList<>();
        locations52.add("Kuala Lumpur");
        
        applicants.add(new Applicant("A052", "Aqil Bahar", "aqil.b@example.com", "0113344557", "Information Technology", 3.45, "TARUMT", skills52, locations52));

        // Applicant 53: Communications & Strategy
        ListInterface<Skill> skills53 = new DoublyLinkedList<>();
        skills53.add(new Skill("S104", "Strategic Planning", "Business", "Corporate visioning", "Advanced"));
        skills53.add(new Skill("S105", "Communication", "Soft Skills", "Team coordination", "Intermediate"));
        
        ListInterface<String> locations53 = new DoublyLinkedList<>();
        locations53.add("Petaling Jaya");
        
        applicants.add(new Applicant("A053", "Shalini Pillai", "shalini.p@example.com", "0125566771", "Business Administration", 3.63, "TARUMT", skills53, locations53));

        // Applicant 54: Retail Leadership
        ListInterface<Skill> skills54 = new DoublyLinkedList<>();
        skills54.add(new Skill("S106", "Retail Operations", "Retail", "Team management, SOP adherence", "Advanced"));
        skills54.add(new Skill("S107", "Inventory Management", "Retail", "Realtime tracking", "Intermediate"));
        
        ListInterface<String> locations54 = new DoublyLinkedList<>();
        locations54.add("Penang");
        
        applicants.add(new Applicant("A054", "Tan Mei Yee", "meiyee.tan@example.com", "0186677889", "Retail", 3.36, "TARUMT", skills54, locations54));

        // Applicant 55: Data-Driven Education
        ListInterface<Skill> skills55 = new DoublyLinkedList<>();
        skills55.add(new Skill("S108", "Instructional Design", "Education", "Curriculum modeling", "Advanced"));
        skills55.add(new Skill("S109", "Data Analytics", "Education", "Performance tracking", "Intermediate"));
        
        ListInterface<String> locations55 = new DoublyLinkedList<>();
        locations55.add("Shah Alam");
        
        applicants.add(new Applicant("A055", "Usman Haq", "usman.haq@example.com", "0114455668", "Educational Tech", 3.52, "TARUMT", skills55, locations55));

        return applicants;
    }

}
