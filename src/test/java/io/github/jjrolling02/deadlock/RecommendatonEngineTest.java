package io.github.jjrolling02.deadlock;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class RecommendatonEngineTest {
    
    @Test
    void testCalculateRating() {
        //add hero haze
        HashMap<Threat, Double> hazeStrengths = new HashMap<>(Map.of(Threat.GUN_BURST, 0.5, Threat.GUN_SUSTAINED, 1.0, Threat.SPIRIT_BURST, 0.2, Threat.SPIRIT_SUSTAINED, 0.2));
        Hero haze = new Hero("Haze", hazeStrengths);

        //add item metal skin
        HashMap<Threat, Double> metalSkinCounteredStrengths = new HashMap<>(Map.of(Threat.GUN_BURST, 1.0, Threat.GUN_SUSTAINED, 0.8));
        Item metalSkin = new Item("Metal Skin", 3200, "Vitality", metalSkinCounteredStrengths);

        double rating = RecommendationEngine.calculateRating(haze, metalSkin);

        assertEquals(1.30, rating, 0.0001);
    }

    @Test
    //test hero and item with opposite strengths
    void testNoMatchingThreats() {
        Hero gunBurstHero = new Hero("gunBurster", new HashMap<>(Map.of(Threat.GUN_BURST, 1.0)));
        Item spiritBurstCounterItem = new Item ("antiSpiritBurst", 6400, "Vitality", new HashMap<>(Map.of(Threat.SPIRIT_BURST, 1.0)));

        double rating = RecommendationEngine.calculateRating(gunBurstHero, spiritBurstCounterItem);

        assertEquals(0.0, rating, 0.0001);
    }

    @Test
    void testCalculateTeamRating() {
        Hero gunBurstHero1 = new Hero("gunBurster1", new HashMap<>(Map.of(Threat.GUN_BURST, 0.8)));
        Hero gunBurstHero2 = new Hero("gunBurster2", new HashMap<>(Map.of(Threat.GUN_BURST, 0.6)));

        HashMap<Threat, Double> bulletResilienceCounteredStrengths = new HashMap<>(Map.of(Threat.GUN_BURST, 0.5));
        Item bulletResilience = new Item("Bullet Resilience", 3200, "Vitality", bulletResilienceCounteredStrengths);

        Hero[] enemyTeam = {gunBurstHero1, gunBurstHero2};

        double rating = RecommendationEngine.calculateTeamRating(enemyTeam, bulletResilience);

        assertEquals(0.70, rating, 0.0001);

    }
}
