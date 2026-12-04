/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package information;

/**
 *
 * @author annam
 */
public class FoodSupport extends Programme implements Budgetable{
    //data members
    private int areaSupported;
    private int weeklyMeals;
    private String location;
    
    //constructors 
    public FoodSupport() {
    }

    public FoodSupport(int areaSupported, int weeklyMeals, String location, int programmeID, String charityName, String description, int founded, String email, String phone) {
        super(programmeID, charityName, description, founded, email, phone);
        this.areaSupported = areaSupported;
        this.weeklyMeals = weeklyMeals;
        this.location = location;
    }
    
    //set methods
    
    //get methods
    
    //my other methods
    public String getFoodDetails(){
        return "Locations supported: " +areaSupported+ "\n Meals distributed weekly: " +weeklyMeals+ "\nOur centres: " +location;
    }
    
    //my overrides from budgetable interface. calcs weekly budget for a family.
    @Override
    public String getBudgetDetails(int familySize){
        double amt = calculateBudget(familySize);
        return "For a family of " +familySize+ " Your estimated budget would be: €" +amt;
    }
    
    @Override
    public double calculateBudget(int familySize){
        int householdAmt = Math.max(2,familySize);
        //reminder to fix import for math
        return householdAmt*20; //baseline. searched up on google whats the realistic amt a family on a budget would spend weekly
    }
    
    
}
