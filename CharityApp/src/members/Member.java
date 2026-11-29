package members;

/*
 * Member.java
 *
 * Rev 1
 *
 * 29/11/2026
 *
 * @reference Written with GenAI help, following the class examples Manager.java (EmployeeArrayObj
 *            and EmployeeApp2) and Lecturer.java (CollegeExample)
 * @author Isabelly Berlezi, 25118935
 *
 */
// A Member is a Person (inheritance) who gives a monthly donation (the Donor interface).
public class Member extends Person implements Donor {
    private double donation;

    // makes a member: super() lets Person set the name and email, then the donation is set here
    public Member(String name, String email, double donation) {
        super(name, email);
        this.donation = donation;
    }

    // returns the monthly donation; this is the method the Donor interface asks for
    @Override
    public double getDonation() {
        return donation;
    }

    // changes the monthly donation
    public void setDonation(double donation) {
        this.donation = donation;
    }

    // overrides details() from Person to add the donation (polymorphism); %.2f shows two decimals, e.g. 10.50
    @Override
    public String details() {
        return "MEMBER\n" + super.details() + "\nMonthly donation: €" + String.format("%.2f", donation);
    }
}
