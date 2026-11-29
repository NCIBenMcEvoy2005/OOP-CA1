package members;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/*
 * MemberManager.java
 *
 * Rev 1
 *
 * 29/11/2026
 *
 * @reference Written with GenAI help, following the Week 10 ArrayLists slides and the class examples
 *            TestApp.java (ArrayLists Demo), EmployeeUI.java and EmpGUI.java (EmployeeArrayObj),
 *            FileApp.java (WritingToFileObj), PetitionGUI.java (PetitionApp) and WordList.java
 *            (SingletonDemo, 17 Nov class)
 * @author Isabelly Berlezi, 25118935
 *
 */
// Keeps every member and volunteer in one ArrayList and does add, search, delete, display, save
// and load on it. It is a singleton: the app has exactly one MemberManager, so every screen (even
// a second main page opened from Events) sees the same list.
public final class MemberManager { // final, because a singleton class cannot be inherited from
    private ArrayList<Person> people; // the ArrayList: it can hold Members and Volunteers, because both are Persons

    // private, so no other class can make a second list; it creates the empty ArrayList
    private MemberManager() {
        people = new ArrayList<>();
    }

    // the one MemberManager, made inside the class itself; static, so it belongs to the class and every class shares it
    private static MemberManager INSTANCE = new MemberManager();

    // returns the one shared list; static, so it is called on the class: MemberManager.getInstance()
    public static MemberManager getInstance() {
        return INSTANCE;
    }

    // adds a person to the end of the list; an ArrayList grows, so it is never full
    public void addPerson(Person p) {
        people.add(p);
    }

    // returns the details of the first person with this name, or "" when nobody has it
    public String search(String name) {
        for (Person p : people) {
            if (name.equalsIgnoreCase(p.getName())) {
                return p.details();
            }
        }
        return "";
    }

    // deletes the first person with this name, using remove() inside a for loop as in the
    // ArrayLists slides; returns false when nobody has the name
    public boolean delete(String name) {
        for (int i = 0; i < people.size(); i++) {
            Person p = people.get(i);
            if (name.equalsIgnoreCase(p.getName())) {
                people.remove(p);
                return true;
            }
        }
        return false;
    }

    // returns a short summary, then everyone's details with a blank line between people.
    // p.details() runs the Member or the Volunteer version, depending on the object
    // (polymorphism); instanceof counts each kind, and the total uses the Donor interface:
    // only people who are Donors have a getDonation() to add up
    public String displayAll() {
        if (people.isEmpty()) {
            return "No members or volunteers yet";
        }
        int members = 0;
        int volunteers = 0;
        double total = 0;
        String list = "";
        for (Person p : people) {
            if (p instanceof Member) {
                members++;
            } else if (p instanceof Volunteer) {
                volunteers++;
            }
            if (p instanceof Donor) {
                total += ((Donor) p).getDonation();
            }
            list += "\n" + p.details() + "\n";
        }
        return "People: " + people.size() + " (members: " + members + ", volunteers: " + volunteers + ")\n"
                + "Monthly donations: €" + String.format("%.2f", total) + "\n"
                + list;
    }

    // writes the whole list to the file members.dat
    public void saveToFile() {
        File f;
        FileOutputStream fStream;
        ObjectOutputStream oStream;
        try {
            f = new File("members.dat");
            fStream = new FileOutputStream(f);
            oStream = new ObjectOutputStream(fStream);
            oStream.writeObject(people);
            oStream.close();
            JOptionPane.showMessageDialog(null, "Saved to file");
        } catch (IOException er) {
            JOptionPane.showMessageDialog(null, "Error writing to file: " + er);
        }
    }

    // reads the list back from members.dat; it replaces the current list, so loading twice
    // never doubles anyone
    public void loadFromFile() {
        File f;
        FileInputStream iStream;
        ObjectInputStream oiStream;
        try {
            f = new File("members.dat");
            iStream = new FileInputStream(f);
            oiStream = new ObjectInputStream(iStream);
            people = (ArrayList<Person>) oiStream.readObject();
            oiStream.close();
            JOptionPane.showMessageDialog(null, "Loaded from file");
        } catch (FileNotFoundException fnf) {
            JOptionPane.showMessageDialog(null, "No saved file yet. Press Save first.");
        } catch (ClassNotFoundException | IOException er) {
            JOptionPane.showMessageDialog(null, "Error reading from file: " + er);
        }
    }
}
