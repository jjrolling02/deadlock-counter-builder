package io.github.jjrolling02.deadlock;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        
        //add hero haze
        HashMap<Threat, Double> hazeStrengths = new HashMap<>(Map.of(Threat.GUN_BURST, 0.5, Threat.GUN_SUSTAINED, 1.0, Threat.SPIRIT_BURST, 0.2, Threat.SPIRIT_SUSTAINED, 0.2));
        Hero haze = new Hero("Haze", hazeStrengths);
        //add hero silver
        HashMap<Threat, Double> silverStrengths = new HashMap<>(Map.of(Threat.GUN_BURST, 0.8, Threat.GUN_SUSTAINED, 0.9, Threat.SPIRIT_BURST, 0.4, Threat.SPIRIT_SUSTAINED, 0.3));
        Hero silver = new Hero("Silver", silverStrengths);
        //add hero pocket
        HashMap<Threat, Double> pocketStrengths = new HashMap<>(Map.of(Threat.GUN_BURST, 0.2, Threat.GUN_SUSTAINED, 0.2, Threat.SPIRIT_BURST, 1.0, Threat.SPIRIT_SUSTAINED, 0.6));
        Hero pocket = new Hero("Pocket", pocketStrengths);

        //enemy team array for testing
        Hero[] enemyTeam = new Hero[] {haze, silver, pocket};

        //add item metal skin
        HashMap<Threat, Double> metalSkinCounteredStrengths = new HashMap<>(Map.of(Threat.GUN_BURST, 1.0, Threat.GUN_SUSTAINED, 0.8));
        Item metalSkin = new Item("Metal Skin", 3200, "Vitality", metalSkinCounteredStrengths);
        //add item bullet resilience
        HashMap<Threat, Double> bulletResilienceCounteredStrengths = new HashMap<>(Map.of(Threat.GUN_BURST, 0.6, Threat.GUN_SUSTAINED, 0.6));
        Item bulletResilience = new Item("Bullet Resilience", 3200, "Vitality", bulletResilienceCounteredStrengths);
        //add item spirit resilience
        HashMap<Threat, Double> spiritResilienceCounteredStrengths = new HashMap<>(Map.of(Threat.SPIRIT_BURST, 0.6, Threat.SPIRIT_SUSTAINED, 0.6));
        Item spiritResilience = new Item("Spirit Resilience", 3200, "Vitality", spiritResilienceCounteredStrengths);

        //item list for testing
        ArrayList<Item> itemList = new ArrayList<>(List.of(metalSkin, bulletResilience, spiritResilience));

        ArrayList<RatedItem> ratedItems = RecommendationEngine.rankItems(enemyTeam, itemList);
       
        System.out.println("Haze, Silver, and Pocket team");
        for(RatedItem item : ratedItems){
            System.out.printf("%s: %.2f%n", item.getItem().getItemName(), item.getRating());
        }
        System.out.println();

        //test only spirit team
        enemyTeam = new Hero[] {pocket};
        ratedItems = RecommendationEngine.rankItems(enemyTeam, itemList);
        System.out.println("Pocket only");
        for(RatedItem item : ratedItems){
            System.out.printf("%s: %.2f%n", item.getItem().getItemName(), item.getRating());
        }
        System.out.println();

        //test only gun team
        enemyTeam = new Hero[] {haze, silver};
        ratedItems = RecommendationEngine.rankItems(enemyTeam, itemList);
        System.out.println("Haze and Silver only");
        for(RatedItem item : ratedItems){
            System.out.printf("%s: %.2f%n", item.getItem().getItemName(), item.getRating());
        }


    }
}
