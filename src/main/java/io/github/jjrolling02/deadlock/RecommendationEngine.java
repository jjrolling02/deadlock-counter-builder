package io.github.jjrolling02.deadlock;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Map;

/* Using data about a specific character or team composition, a rating will be
provided to the given item based on this engine's calculations */

public class RecommendationEngine {
    
    public static double calculateRating(Hero hero, Item item) {

        double score = 0.0;
        //keep count of strengths countered to see if item is valid counter
        for (Map.Entry<Threat, Double> counteredStrength : item.getCounteredStrengths().entrySet()) {

            Threat key = counteredStrength.getKey();

            if (hero.getHeroStrengths().containsKey(key)) {
                score += hero.getHeroStrengths().get(key) * item.getCounteredStrengths().get(key);
            }
                
        }
        return score;
    }

    //calculate total rating of item based on full team composition
    public static double calculateTeamRating (Hero[] enemyTeam, Item item) {
        double totalRating = 0.0;
        for (Hero hero : enemyTeam) {
            totalRating += calculateRating(hero, item);
        }
        return totalRating;

    }

    //creates ratedItems and stores them in a new ratedItems list to be ranked
    public static ArrayList<RatedItem> rankItems(Hero[] enemyTeam, ArrayList<Item> items) {
        ArrayList<RatedItem> rankedItems = new ArrayList<>();

        for(Item item : items) {
            RatedItem ratedItem = new RatedItem(item, calculateTeamRating(enemyTeam, item));
            rankedItems.add(ratedItem);
        }

        //sorting list and reversing for descending
        rankedItems.sort(Comparator.comparingDouble(RatedItem::getRating).reversed());

        return rankedItems;
    }

}
