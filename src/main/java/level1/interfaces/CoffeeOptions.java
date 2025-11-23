package level1.interfaces;


import level1.models.Menu;

public interface CoffeeOptions {

    //interface coffee

    DrinkOptions withDrink(String drink);
    DessertOptions withDessert(String dessert);
    Menu build();

}
