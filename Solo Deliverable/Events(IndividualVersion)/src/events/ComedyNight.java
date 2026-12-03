/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package events;

/**
 *
 * @author Ben
 */
public class ComedyNight extends Events{
    private String lineUp;
    private Double ticketPrice;
    private boolean afterHours;

    public ComedyNight() {
    }
    
    public ComedyNight(String lineUp, Double ticketPrice, boolean afterHours, String name, String date, String location, int attendiing, String eventType) {
        super(name, date, location, attendiing, eventType);
        this.lineUp = lineUp;
        this.ticketPrice = ticketPrice;
        this.afterHours = afterHours;
    }

    public String getLineUp() {
        return lineUp;
    }

    public void setLineUp(String lineUp) {
        this.lineUp = lineUp;
    }

    public Double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(Double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public boolean isAfterHours() {
        return afterHours;
    }

    public void setAfterHours(boolean afterHours) {
        this.afterHours = afterHours;
    }
    
    @Override
    public String toString() {
        return super.toString()+"Line Up: "+lineUp+"\nTicket Price: $"+ticketPrice+"\nAfter Hours: "+afterHours;
    }
    
    
}
