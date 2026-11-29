package members;

/*
 * Volunteer.java
 *
 * Rev 1
 *
 * 29/11/2026
 *
 * @reference Written with GenAI help, following the class examples Manager.java (EmployeeArrayObj)
 *            and Lecturer.java (CollegeExample)
 * @author Isabelly Berlezi, 25118935
 *
 */
// A Volunteer is a Person (inheritance) who gives their time and skills instead of money.
public class Volunteer extends Person {
    private String skills;

    // makes a volunteer: super() lets Person set the name and email, then the skills are set here
    public Volunteer(String name, String email, String skills) {
        super(name, email);
        this.skills = skills;
    }

    // get and set methods for the skills
    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    // overrides details() from Person to add the skills (polymorphism)
    @Override
    public String details() {
        return "Volunteer - " + super.details() + ", skills: " + skills;
    }
}
