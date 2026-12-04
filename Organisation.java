/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package information;

import java.io.Serializable;

/**
 *
 * @author annam
 */
public class Organisation implements Serializable{
    //data members
    protected String charityName;
    protected String description;
    protected int founded;
    protected String email;
    protected String phone;
    
    //constructors 

    public Organisation() {
    }

    public Organisation(String charityName, String description, int founded, String email, String phone) {
        this.charityName = charityName;
        this.description = description;
        this.founded = founded;
        this.email = email;
        this.phone = phone;
    }
    
    //set methods

    public void setCharityName(String charityName) {
        this.charityName = charityName;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setFounded(int founded) {
        this.founded = founded;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    //get methods

    public String getCharityName() {
        return charityName;
    }

    public String getDescription() {
        return description;
    }

    public int getFounded() {
        return founded;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }
    
    public String getOrgDetails(){
        return "Charity: " + charityName+ "\nOur Mission " +description+ "\nYear Founded: " +founded+ "\nEmail: " +email+ "\nPhone No: " +phone;
    }
    
}
