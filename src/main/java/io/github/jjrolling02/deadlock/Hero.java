package io.github.jjrolling02.deadlock;
/* Hero object stores all necessary information of deadlock character  like name
and their strengths */

import java.util.HashMap;

public class Hero {
    
    private String name;
    private HashMap<Threat, Double> strengths;

    //constructor
    public Hero(String name, HashMap<Threat, Double> strengths) {
        this.name = name;
        this.strengths = strengths;
    }

    //returns hero's name
    public String getHeroName() {
        return name;
    }

    //returns heros strengths in hashmap
    public HashMap<Threat, Double> getHeroStrengths() {
        return strengths;
    }
 
}
