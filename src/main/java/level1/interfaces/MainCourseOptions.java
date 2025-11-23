package level1.interfaces;


public interface MainCourseOptions {

    // interface to Main Course config
    MainCourseOptions withSupplement(String supplement);
    DessertOptions withDessert(String dessert);
    CoffeeOptions withCoffee(String coffee);
    DrinkOptions withDrink(String drink);


}
