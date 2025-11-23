package level1;

import level1.models.Menu;
import level1.models.MenuBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ExecutiveMenuTest {

    private Menu fullMenu;


    @BeforeEach
    void test(){

            fullMenu = new MenuBuilder()
                    .withStarter("Amanida Tomaquet")
                    .isVegan()
                    .isGlutenFree()
                    .withMainCourse("Filet de Vedella")
                    .withSupplement("Guarnicio")
                    .withDessert("Mousse")
                    .withDrink("Vi negre")
                    .build();


    }

    @Test
    void executiveMenuTest(){

            assertAll("ExecutiveMenu", ()-> {
                assertEquals("Amanida Tomaquet", fullMenu.getStarter());
                assertTrue(fullMenu.isVegan());
                assertTrue(fullMenu.isGlutenFree());
                assertEquals("Filet de Vedella", fullMenu.getMainCourse());
                assertEquals("Guarnicio", fullMenu.getSupplement());
                assertEquals("Mousse", fullMenu.getDessert());
                assertEquals("Vi negre",fullMenu.getDrink());

            });
    }

    @Test
    void ifIsVeganSelected_whenIsVeganIsSelectedAgain_thenOptionIsAlreadySelectedException(){


        assertThrows(IllegalStateException.class, ()->{
            new MenuBuilder()
                    .withStarter("Sopa de verduras")
                    .isVegan()
                    .isVegan()
                    .withMainCourse("Coca de la abuela")
                    .withDrink("Aigua sense gas")
                    .build();
        });

    }


    @Test
    void ifIsGlutenFreeSelected_whenGlutenFreeIsSelectedAgain_thenOptionIsAlreadySelectedException(){


        assertThrows(IllegalStateException.class, ()->{
            new MenuBuilder()
                    .withStarter("Sopa de verduras")
                    .isVegan()
                    .isGlutenFree()
                    .isGlutenFree()
                    .withMainCourse("Coca de la abuela")
                    .withDrink("Aigua sense gas")
                    .build();
        });

    }

    @Test
    void IfSupplementSelected_whenIsSelectedAgain_thenExceptionIsThrown(){

        assertThrows(IllegalStateException.class, ()-> {
            new MenuBuilder()
                    .withMainCourse("Filet de Ventresca")
                    .withSupplement("Ali.oli")
                    .withSupplement("Ketchup")
                    .withDrink("Vi Rossat")
                    .build();
        });
    }




    @Test
    void coffeeAndDessertTogether_notPossible_thenThrowException(){

        assertThrows(IllegalStateException.class, ()-> {
                new MenuBuilder()
                        .withStarter("Amanida")
                        .withMainCourse("Pachuflas")
                        .withCoffee("Macciato")
                        .withDessert("Tarta de queso")
                        .withDrink("Aigua")
                        .build();

                });

    }

    @Test
    void withoutStarterOrMainCourse_throwException(){

        assertThrows(IllegalStateException.class, ()-> {
            new MenuBuilder()
                    .withCoffee("Expreso")
                    .build();
        });
    }





}

