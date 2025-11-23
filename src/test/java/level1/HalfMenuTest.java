package level1;

import level1.models.Menu;
import level1.models.MenuBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class HalfMenuTest {

    private Menu halfMenu;


    @BeforeEach
    void test(){

        halfMenu = new MenuBuilder()
                .withMainCourse("Risotto de bolets")
                .withDessert("Cucurucho vainilla")
                .withDrink("Aigua")
                .build();


    }



    @Test
    void halfMenu(){
        assertAll("HalfMenu", ()-> {
            assertEquals("Risotto de bolets", halfMenu.getMainCourse());
            assertEquals("Cucurucho vainilla", halfMenu.getDessert());
            assertEquals("Aigua",halfMenu.getDrink());

        });

    }


}
