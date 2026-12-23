import java.util.*;

public class Main {
    public static void main(String[] args) {
        
        //add hero haze
        HashSet<String> hazeStrengths = new HashSet<>(Set.of("Gun Damage", "Sustained Damage", "Assassin"));
        Hero haze = new Hero("Haze", hazeStrengths);
        //add hero silver
        HashSet<String> silverStrengths = new HashSet<>(Set.of("Gun Damage", "Sustained Damage", "Frontliner", "Tank"));
        Hero silver = new Hero("Silver", silverStrengths);
        //add pocket
        HashSet<String> pocketStrengths = new HashSet<>(Set.of("Spirit Damage", "Burst Damage", "Disrupter"));
        Hero pocket = new Hero("Pocket", pocketStrengths);

        //enemy team array for testing
        Hero[] enemyTeam = new Hero[] {haze, silver, pocket};


        //print test data out
        System.out.println(haze.getHeroName());
        for (String strength : haze.getHeroStrengths()) {
            System.out.println(strength);
        }
        System.out.println("");

        //add item metal skin
        HashSet<String> metalSkinCounteredStrengths = new HashSet<>(Set.of("Gun Damage", "Sustained Damage"));
        Item metalSkin = new Item("Metal Skin", 3200, "Vitality", metalSkinCounteredStrengths);
        //add item bullet resilience
        HashSet<String> bulletResilienceCounteredStrengths = new HashSet<>(Set.of("Gun Damage"));
        Item bulletResilience = new Item("Bullet Resilience", 3200, "Vitality", bulletResilienceCounteredStrengths);
        //add item bullet resilience
        HashSet<String> spiritResilienceCounteredStrengths = new HashSet<>(Set.of("Spirit Damage"));
        Item spiritResilience = new Item("Spirit Resilience", 3200, "Vitality", spiritResilienceCounteredStrengths);

        //item list for testing
        ArrayList<Item> itemList = new ArrayList<>(List.of(metalSkin, bulletResilience, spiritResilience));

        int rating = RecommendationEngine.calculateRating(haze, metalSkin);
        System.out.println("Metal Skin has a rating of " + rating + " for Haze");
        System.out.println("");

        rating = RecommendationEngine.calculateTeamRating(enemyTeam, metalSkin);
        System.out.println("Metal Skin has a rating of " + rating + " for the enemy team");
        System.out.println("");

        ArrayList<RatedItem> ratedItems = RecommendationEngine.rankItems(enemyTeam, itemList);
       
        for(RatedItem item : ratedItems){
            System.out.println(item.getItem().getItemName() + ": " + item.getRating());
        }


    }
}
