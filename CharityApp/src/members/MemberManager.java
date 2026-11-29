package members;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import javax.swing.JOptionPane;

/*
 * MemberManager.java
 *
 * Rev 1
 *
 * 29/11/2026
 *
 * @reference Written with GenAI help, following the class examples EmployeeUI.java and EmpGUI.java
 *            (EmployeeArrayObj), FileApp.java (WritingToFileObj), PetitionGUI.java (PetitionApp)
 *            and WordList.java (SingletonDemo, 17 Nov class)
 * @author Isabelly Berlezi, 25118935
 *
 */
// Keeps every member and volunteer in one array of objects and does add, search, delete,
// display, save and load on it. It is a singleton: the app has exactly one MemberManager,
// so every screen (even a second main page opened from Events) sees the same list.
public final class MemberManager { // final, because a singleton class cannot be inherited from
    private Person[] people; // the array of objects: it can hold Members and Volunteers, because both are Persons
    private int count;       // how many people are in the array, and the next free index

    // private, so no other class can make a second list; it creates the empty array, with room for 100 people
    private MemberManager() {
        people = new Person[100];
        count = 0;
    }

    // the one MemberManager, made inside the class itself; static, so it belongs to the class and every class shares it
    private static MemberManager INSTANCE = new MemberManager();

    // returns the one shared list; static, so it is called on the class: MemberManager.getInstance()
    public static MemberManager getInstance() {
        return INSTANCE;
    }

    // adds a person at the next free index; returns false when the array is full
    public boolean addPerson(Person p) {
        if (count == people.length) {
            return false;
        }
        people[count] = p;
        count++;
        return true;
    }

    // returns the details of the first person with this name, or "" when nobody has it
    public String search(String name) {
        for (int i = 0; i < count; i++) {
            if (name.equalsIgnoreCase(people[i].getName())) {
                return people[i].details();
            }
        }
        return "";
    }

    // deletes the first person with this name: everyone after them moves one place left,
    // so the array has no gap; returns false when nobody has the name
    public boolean delete(String name) {
        for (int i = 0; i < count; i++) {
            if (name.equalsIgnoreCase(people[i].getName())) {
                for (int j = i; j < count - 1; j++) {
                    people[j] = people[j + 1];
                }
                people[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }

    // returns a short summary, then everyone's details with a blank line between people.
    // people[i].details() runs the Member or the Volunteer version, depending on the object
    // (polymorphism); instanceof counts each kind, and the total uses the Donor interface:
    // only people who are Donors have a getDonation() to add up
    public String displayAll() {
        if (count == 0) {
            return "No members or volunteers yet";
        }
        int members = 0;
        int volunteers = 0;
        double total = 0;
        String list = "";
        for (int i = 0; i < count; i++) {
            if (people[i] instanceof Member) {
                members++;
            } else if (people[i] instanceof Volunteer) {
                volunteers++;
            }
            if (people[i] instanceof Donor) {
                total += ((Donor) people[i]).getDonation();
            }
            list += "\n" + people[i].details() + "\n";
        }
        return "People: " + count + " (members: " + members + ", volunteers: " + volunteers + ")\n"
                + "Monthly donations: €" + String.format("%.2f", total) + "\n"
                + list;
    }

    // writes the whole array to the file members.dat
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

    // reads the array back from members.dat; it replaces the current array, so loading twice
    // never doubles anyone; then counts the people in it, because empty places hold null
    public void loadFromFile() {
        File f;
        FileInputStream iStream;
        ObjectInputStream oiStream;
        try {
            f = new File("members.dat");
            iStream = new FileInputStream(f);
            oiStream = new ObjectInputStream(iStream);
            people = (Person[]) oiStream.readObject();
            oiStream.close();
            count = 0;
            for (int i = 0; i < people.length; i++) {
                if (people[i] != null) {
                    count++;
                }
            }
            JOptionPane.showMessageDialog(null, "Loaded from file");
        } catch (FileNotFoundException fnf) {
            JOptionPane.showMessageDialog(null, "No saved file yet. Press Save first.");
        } catch (ClassNotFoundException | IOException er) {
            JOptionPane.showMessageDialog(null, "Error reading from file: " + er);
        }
    }
}
