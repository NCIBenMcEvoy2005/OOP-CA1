/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package events.individualversion;

/**
 *
 * @author Ben
 */
public class Events {
    protected String name;
    protected String date;
    protected String location;
    protected int attending;
    protected String eventType;

    public Events() {
    }

    public Events(String name, String date, String location, int attendiing, String eventType) {
        this.name = name;
        this.date = date;
        this.location = location;
        this.attending = attendiing;
        this.eventType = eventType;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setAttending(int attending) {
        this.attending = attending;
    }
    
    public void setEventType(String eventType){
        this.eventType = eventType;
    }

    public String getName() {
        return name;
    }

    public String getDate() {
        return date;
    }

    public String getLocation() {
        return location;
    }

    public int getAttending() {
        return attending;
    }
    
    public String getEventType() {
        return eventType;
    }

    @Override
    public String toString() {
        return "Event Name: "+name+"\nEvent Date: "+date+"\nEvent Location: "+location+"\nAttendees: "+attending+"\nEvent Type: "+eventType+"\n";
    }
    
    
}
