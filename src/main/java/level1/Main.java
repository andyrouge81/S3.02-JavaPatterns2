package level1;

import level1.models.Menu;
import level1.models.MenuBuilder;

public class Main {
    public static void main(String[] args) {


        Menu executiveMenu = new MenuBuilder()
                .withStarter("Amanida Mediterranea")
                .isVegan()
                .isGlutenFree()
                .withMainCourse("Filet de Vedella")
                .withSupplement("Guarnicio extra")
                .withDessert("sdfa")
                .withDrink("Vi Negre")
                .build();

        System.out.println(executiveMenu);


        Menu kidsMenu = new MenuBuilder()
                .withMainCourse("Macarrons amb tomaquet")
                .withDrink("Suc de taronja")
                .build();

        System.out.println(kidsMenu);


        Menu halfMenu = new MenuBuilder()
                .withMainCourse("Risotto o bolets")
                .withDessert("Cucurucho vainilla")
                .withDrink("Aigua")
                .build();


        System.out.println(halfMenu);


        Menu largeMenu = new MenuBuilder()

                .withStarter("Amanida verda")
                .withMainCourse("Dorada")
                .withSupplement("Sopa ceba")
                .withDessert("Tiramisú")
                .withDrink("Vi blanc")
                .build();

        System.out.println(largeMenu);


        Menu midleMenu = new MenuBuilder()
                .withMainCourse("Carne")
                .withCoffee("dfa")
                .withDrink("Gyn tonic")
                .build();
        System.out.println(midleMenu);

        Menu shortMenu = new MenuBuilder()
                .withDessert("sdfa")
                .withDrink("cola-coka")
                .build();

        System.out.println(shortMenu);




    }
}
