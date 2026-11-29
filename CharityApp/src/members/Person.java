package members;

import java.io.Serializable;

/*
 * Person.java
 *
 * Rev 1
 *
 * 29/11/2026
 *
 * @reference Written with GenAI help, following the class examples Person.java (CollegeExample),
 *            Employee.java (EmployeeArrayObj) and Employee.java (WritingToFileObj)
 * @author Isabelly Berlezi, 25118935
 *
 */
// Person is abstract because every supporter is either a Member or a Volunteer, never just a Person.
// It implements Serializable so the whole array of people can be written to a file.
public abstract class Person implements Serializable {
    // protected, so the child classes Member and Volunteer can use them
    protected String name;
    protected String email;

    // makes a person with a name and an email
    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // get and set methods for the name and the email
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // returns the details every person has, one per line; Member and Volunteer override it to add their own
    public String details() {
        return "Name: " + name + "\nEmail: " + email;
    }
}
