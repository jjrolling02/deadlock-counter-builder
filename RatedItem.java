public class RatedItem {
    
    private Item item;
    private int rating;

    public RatedItem (Item item, int rating) { 
        this.item = item;
        this.rating = rating;
    }

    public Item getItem() {
        return item;
    }

    public int getRating() {
        return rating;
    }
}
