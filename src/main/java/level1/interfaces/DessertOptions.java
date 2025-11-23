package level1.interfaces;


import level1.models.Menu;

public interface DessertOptions {

    //interface desserts

    DrinkOptions withDrink(String drink);
    CoffeeOptions withCoffee(String coffee);
    Menu build();


}
