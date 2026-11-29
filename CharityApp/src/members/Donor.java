package members;

/*
 * Donor.java
 *
 * Rev 1
 *
 * 29/11/2026
 *
 * @reference Written with GenAI help, following the class example Payable.java (EmployeeApp2)
 * @author Isabelly Berlezi, 25118935
 *
 */
// An interface: any class that implements Donor must have a getDonation() method.
// Member implements it; Volunteer does not, because volunteers give time instead of money.
public interface Donor {
    // returns how much the donor gives each month
    double getDonation();
}
