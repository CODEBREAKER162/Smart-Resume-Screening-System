//==================== SMART RESUME SCREENING SYSTEM ====================

//-------------------- Parent Class --------------------

class Applicant {

    private String name;
    private int age;
    private double cgpa;
    private boolean javaSkill;
    private boolean pythonSkill;
    private boolean sqlSkill;
    private boolean dsaSkill;

    Applicant(String name,
              int age,
              double cgpa,
              boolean javaSkill,
              boolean pythonSkill,
              boolean sqlSkill,
              boolean dsaSkill) {

        this.name = name;
        setAge(age);
        this.cgpa = cgpa;
        this.javaSkill = javaSkill;
        this.pythonSkill = pythonSkill;
        this.sqlSkill = sqlSkill;
        this.dsaSkill = dsaSkill;
    }

    public void setAge(int age) {

        if(age >= 18 && age <= 35) {
            this.age = age;
        }
        else {
            System.out.println("Invalid Age for " + name);
        }
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getCgpa() {
        return cgpa;
    }

    public boolean hasJava() {
        return javaSkill;
    }

    public boolean hasPython() {
        return pythonSkill;
    }

    public boolean hasSQL() {
        return sqlSkill;
    }

    public boolean hasDSA() {
        return dsaSkill;
    }

    public void displayDetails() {

        System.out.println("-----------------------------------------");
        System.out.println("Applicant Name : " + name);
        System.out.println("Age            : " + age);
        System.out.println("CGPA           : " + cgpa);
        System.out.println("Java           : " + javaSkill);
        System.out.println("Python         : " + pythonSkill);
        System.out.println("SQL            : " + sqlSkill);
        System.out.println("DSA            : " + dsaSkill);
    }

    // Polymorphism
    public int calculateScore() {

        int score = 0;

        if(cgpa >= 8.0)
            score += 30;

        if(javaSkill)
            score += 20;

        if(pythonSkill)
            score += 15;

        if(sqlSkill)
            score += 15;

        if(dsaSkill)
            score += 20;

        return score;
    }
}

//-------------------- Fresher --------------------

class FresherApplicant extends Applicant {

    private int projects;

    FresherApplicant(String name,
                     int age,
                     double cgpa,
                     boolean javaSkill,
                     boolean pythonSkill,
                     boolean sqlSkill,
                     boolean dsaSkill,
                     int projects) {

        super(name,
              age,
              cgpa,
              javaSkill,
              pythonSkill,
              sqlSkill,
              dsaSkill);

        this.projects = projects;
    }

    @Override
    public int calculateScore() {

        int score = super.calculateScore();

        if(projects >= 3)
            score += 20;
        else if(projects >= 1)
            score += 10;

        return score;
    }

    @Override
    public void displayDetails() {

        super.displayDetails();
        System.out.println("Projects       : " + projects);
        System.out.println("Type           : Fresher");
    }
}
//-------------------- Experienced Applicant --------------------

class ExperiencedApplicant extends Applicant {

    private int experience;

    ExperiencedApplicant(String name,
                         int age,
                         double cgpa,
                         boolean javaSkill,
                         boolean pythonSkill,
                         boolean sqlSkill,
                         boolean dsaSkill,
                         int experience) {

        super(name,
              age,
              cgpa,
              javaSkill,
              pythonSkill,
              sqlSkill,
              dsaSkill);

        this.experience = experience;
    }

    @Override
    public int calculateScore() {

        int score = super.calculateScore();

        if(experience >= 5)
            score += 30;
        else if(experience >= 2)
            score += 20;
        else
            score += 10;

        return score;
    }

    @Override
    public void displayDetails() {

        super.displayDetails();
        System.out.println("Experience     : " + experience + " Years");
        System.out.println("Type           : Experienced");
    }
}

//-------------------- Resume Selector --------------------

class ResumeSelector {

    public void select(Applicant applicant) {

        applicant.displayDetails();

        int score = applicant.calculateScore();

        System.out.println("Eligibility Score : " + score);

        if(score >= 100) {
            System.out.println("Result : SELECTED");
        }
        else if(score >= 80) {
            System.out.println("Result : WAITING LIST");
        }
        else {
            System.out.println("Result : REJECTED");
        }

        System.out.println("-----------------------------------------");
        System.out.println();
    }
}

//-------------------- Main Class --------------------

public class proj2 {

    public static void main(String[] args) {

        ResumeSelector hr = new ResumeSelector();

        Applicant a1 = new FresherApplicant(
                "Charith",
                19,
                9.2,
                true,
                true,
                true,
                true,
                4);

        Applicant a2 = new FresherApplicant(
                "Rahul",
                21,
                7.8,
                true,
                false,
                true,
                false,
                2);

        Applicant a3 = new ExperiencedApplicant(
                "Anjali",
                27,
                8.5,
                true,
                true,
                true,
                true,
                6);

        Applicant a4 = new ExperiencedApplicant(
                "Kiran",
                24,
                7.5,
                false,
                true,
                false,
                true,
                1);

        System.out.println("========== SMART RESUME SCREENING SYSTEM ==========\n");

        hr.select(a1);
        hr.select(a2);
        hr.select(a3);
        hr.select(a4);
    }
}