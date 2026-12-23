import java.util.*;

public class Main {
    public static void main(String[] args) {
        
        HashSet<String> strengths = new HashSet<>(Set.of("Gun Damage", "Sustained Damage", "Assassin"));

        Hero haze = new Hero("Haze", strengths);

        //print test data out
        System.out.println(haze.getHeroName());
        for (String strength : haze.getHeroStrengths()) {
            System.out.println(strength);
        }

        HashSet<String> counteredStrengths = new HashSet<>(Set.of("Gun Damage", "Sustained Damage"));
        Item metalSkin = new Item("Metal Skin", 3200, "Vitality", counteredStrengths);

        //keep count of strengths countered to see if item is valid counter
        int numCountered = 0;
        for (String strength : metalSkin.getCounteredStrengths()) {
            if (haze.getHeroStrengths().contains(strength))
                numCountered++;
        }

        if (numCountered > 0)
            System.out.println(haze.getHeroName() + " is countered by " + metalSkin.getItemName());

    }
}
