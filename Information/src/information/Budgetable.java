/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package information;

/**
 *
 * @author annam
 */

//created interfzce budgetable for FoodSupport. 
public interface Budgetable {
    double calculateBudget(int familySize);
    String getBudgetDetails(int familySize);
}
