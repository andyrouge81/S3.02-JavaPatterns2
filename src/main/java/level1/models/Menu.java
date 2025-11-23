package level1.models;

import java.util.ArrayList;
import java.util.List;

public class Menu {

    private String starter;
    private String mainCourse;
    private String supplement;
    private String dessert;
    private String drink;
    private String coffee;
    private boolean isVegan;
    private boolean isGlutenFree;

    public Menu(){

    }

    public String getCoffee() {
        return coffee;
    }

    public String getStarter() {
        return starter;
    }

    public String getMainCourse() {
        return mainCourse;
    }

    public String getSupplement() {
        return supplement;
    }

    public String getDessert() {
        return dessert;
    }

    public String getDrink() {
        return drink;
    }

    public boolean isVegan() {
        return isVegan;
    }

    public boolean isGlutenFree() {
        return isGlutenFree;
    }

    public void setStarter(String starter) {
        this.starter = starter;
    }

    public void setMainCourse(String mainCourse) {
        this.mainCourse = mainCourse;
    }

    public void setSupplement(String supplement) {
        this.supplement = supplement;
    }

    public void setDessert(String dessert) {
        this.dessert = dessert;
    }

    public void setDrink(String drink) {
        this.drink = drink;
    }

    public void setCoffee(String coffee) {
        this.coffee = coffee;
    }

    public void setVegan(boolean vegan) {
        isVegan = vegan;
    }

    public void setGlutenFree(boolean glutenFree) {
        isGlutenFree = glutenFree;
    }

    @Override
    public String toString() {
        return "****Menu**** " + "\n"+
                "- Starter: " + starter + "\n" +
                "  - Vegan : " + isVegan+ "\n"+
                "  - Gluten Free: "+ isGlutenFree+ "\n"+
                "- Main Course: " + mainCourse + "\n" +
                "- With Supplement: " + supplement + "\n" +
                "- Dessert: " + dessert + "\n" +
                "- Coffee: " +coffee+ "\n"+
                "- Drink: " + drink + "\n";
    }
}
