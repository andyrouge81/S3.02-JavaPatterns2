package level1.interfaces;

public interface StarterOptions {

    // interface entrant config

    StarterOptions isVegan();
    StarterOptions isGlutenFree();
    MainCourseOptions withMainCourse(String mainCourse);


}
