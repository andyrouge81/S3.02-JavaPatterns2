package level1;

import level1.models.Menu;
import level1.models.MenuBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class KidsMenuTest {

    private Menu kidsMenu;


    @BeforeEach
    void test(){

        kidsMenu = new MenuBuilder()
                .withMainCourse("Fillet empanat")
                .withDessert("Bola de xocolate")
                .withDrink("Cola-cola")
                .build();


    }

    @Test
    void kidsMenuTest(){

        assertAll("KidsMenu", ()-> {
            assertEquals("Fillet empanat", kidsMenu.getMainCourse());
            assertEquals("Bola de xocolate", kidsMenu.getDessert());
            assertEquals("Cola-cola",kidsMenu.getDrink());

        });
    }


}
