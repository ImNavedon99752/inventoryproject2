public class Backpack extends Bag {

    private Item sidePocket;   // Unique property — one quick-access slot

    public Backpack() {
        super("Backpack", 20);
        this.sidePocket = null;
    }

    @Override
    public void describe() {
        System.out.println("A sturdy backpack with padded straps and a handy side pocket.");
    }

    /** Stash one item into the quick-access side pocket. */
    public void stashInPocket(Item item) {
        if (sidePocket != null) {
            System.out.println("Side pocket already holds '" + sidePocket.getName() + "'.");
        } else {
            sidePocket = item;
            System.out.println("  '" + item.getName() + "' stashed in the side pocket.");
        }
    }

    /** Retrieve the item from the side pocket. */
    public Item grabFromPocket() {
        if (sidePocket == null) {
            System.out.println("Side pocket is empty.");
            return null;
        }
        Item item = sidePocket;
        sidePocket = null;
        System.out.println("  Grabbed '" + item.getName() + "' from the side pocket.");
        return item;
    }

    public Item getSidePocket() { return sidePocket; }
}