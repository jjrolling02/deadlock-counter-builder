import java.util.ArrayList;
import java.util.Comparator;

/* Using data about a specific character or team composition, a rating will be
provided to the given item based on this engine's calculations */

public class RecommendationEngine {
    
    public static int calculateRating(Hero hero, Item item){

        //keep count of strengths countered to see if item is valid counter
        int numCountered = 0;
        for (String strength : item.getCounteredStrengths()) {
            if (hero.getHeroStrengths().contains(strength))
                numCountered++;
        }
        return numCountered;
    }

    //calculate total rating of item based on full team composition
    public static int calculateTeamRating (Hero[] enemyTeam, Item item) {
        int totalRating = 0;
        for (Hero hero : enemyTeam){
            totalRating += calculateRating(hero, item);
        }
        return totalRating;

    }

    //creates ratedItems and stores them in a new ratedItems list to be ranked
    public static ArrayList<RatedItem> rankItems(Hero[] enemyTeam, ArrayList<Item> items) {
        ArrayList<RatedItem> rankedItems = new ArrayList<>();

        for(Item item : items){
            RatedItem ratedItem = new RatedItem(item, calculateTeamRating(enemyTeam, item));
            rankedItems.add(ratedItem);
        }

        //sorting list and reversing for descending
        rankedItems.sort(Comparator.comparingInt(RatedItem::getRating).reversed());

        return rankedItems;
    }

}
