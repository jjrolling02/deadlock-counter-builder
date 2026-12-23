/* Hero object stores all necessary information of deadlock character  like name
and their strengths */

import java.util.HashSet;

public class Hero {
    
    private String name;
    private HashSet<String> strengths;

    //constructor
    public Hero( String name, HashSet<String> strengths) {
        this.name = name;
        this.strengths = strengths;
    }

    //returns hero's name
    public String getHeroName() {
        return name;
    }

    //returns heros strengths in array
    public HashSet<String> getHeroStrengths() {
        return strengths;
    }
 
}
