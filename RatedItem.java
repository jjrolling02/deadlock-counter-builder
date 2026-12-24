public class RatedItem {
    
    private Item item;
    private double rating;

    public RatedItem (Item item, double rating) { 
        this.item = item;
        this.rating = rating;
    }

    public Item getItem() {
        return item;
    }

    public double getRating() {
        return rating;
    }
}
