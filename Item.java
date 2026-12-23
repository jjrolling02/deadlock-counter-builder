import java.util.*;

/* Item class stores information needed to give proper reccomendation i.e
name, price, category, countered strengths */

public class Item {
    
    private String name;
    private int cost;
    private String category;
    private HashSet<String> counteredStrengths;

    //constructor
    public Item(String name, int cost, String category, HashSet<String> counteredStrengths) {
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
    
    public HashSet<String> getCounteredStrengths() {
        return counteredStrengths;
    }
}

