package level1.models;

import level1.interfaces.*;

public class MenuBuilder implements
        MenuBuilderStart,
        StarterOptions,
        MainCourseOptions,
        DessertOptions,
        CoffeeOptions,
        DrinkOptions {

    public MenuBuilder(){

    }
     private Menu menu = new Menu();

    @Override
    public StarterOptions withStarter(String starter){

        menu.setStarter(starter);
        return this;
    }

    @Override
    public StarterOptions isVegan(){
        if(menu.isVegan()){
            throw new IllegalStateException("You already selected Vegan option");
        }
        menu.setVegan(true);
        return this;

    }

    @Override
    public StarterOptions isGlutenFree(){
        if(menu.isGlutenFree()){
            throw new IllegalStateException(" You already selected GlutenFree option");
        }
        menu.setGlutenFree(true);
        return this;
    }

    @Override
    public MainCourseOptions withMainCourse(String mainCourse){
        menu.setMainCourse(mainCourse);
        return this;
    }

    @Override
    public MainCourseOptions withSupplement(String supplement){
        if(menu.getSupplement()!=null){
            throw new IllegalStateException("Choose only one supplement");
        }
        menu.setSupplement(supplement);
        return this;
    }

    @Override
    public DessertOptions withDessert(String dessert){
        if(menu.getCoffee()!=null){
            throw new IllegalStateException("Not possible coffee and dessert");
        }

        menu.setDessert(dessert);
        return this;
    }

    @Override
    public CoffeeOptions withCoffee(String coffee){
        if(menu.getDessert()!=null){
            throw new IllegalStateException("Not possible coffee and dessert");
        }
        menu.setCoffee(coffee);
        return this;
    }

    @Override
    public DrinkOptions withDrink(String drink){
        menu.setDrink(drink);
        return this;
    }


    @Override
    public Menu build() {
        if(menu.getMainCourse() == null && menu.getStarter() == null){
            throw new IllegalStateException("Cannot create a menu without entrant or main course");
        }

        return menu;
    }
}
