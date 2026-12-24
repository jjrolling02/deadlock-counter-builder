package io.github.jjrolling02.deadlock;
import java.util.*;

/* Item class stores information needed to give proper reccomendation i.e
name, price, category, countered strengths */

public class Item {
    
    private String name;
    private int cost;
    private String category;
    private HashMap<Threat, Double> counteredStrengths;

    //constructor
    public Item(String name, int cost, String category, HashMap<Threat, Double> counteredStrengths) {
        this.name = name;
        this.cost = cost;
        this.category = category;
        this.counteredStrengths = counteredStrengths;
    }

    public String getItemName() {
        return name;
    }

    public int getItemCost() {
        return cost;
    }

    public String getItemCategory() {
        return category;
    }
    
    public HashMap<Threat, Double> getCounteredStrengths() {
        return counteredStrengths;
    }
}

