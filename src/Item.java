public abstract class Item {
    protected String  name;
    protected String  description;
    protected double  weight;
    protected boolean usable;
    protected String  itemType;
    protected Bag ownerBag;

    public Item(String name, String description, double weight,
                boolean usable, String itemType) {
        this.name        = name;
        this.description = description;
        this.weight      = weight;
        this.usable      = usable;
        this.itemType    = itemType;
        this.ownerBag    = null;
    }
    public abstract void use();
    public void displayStats() {
        System.out.println();
        System.out.println("  ┌─ " + name + " [" + itemType + "] ─┐");
        System.out.println("  │  " + description);
        System.out.printf ("  │  Weight : %.1f kg%n", weight);
        System.out.println("  │  Usable : " + (usable ? "Yes" : "No"));
        System.out.println("  └────────────────────────────────────────");
    }
    public void drop() {
        if (ownerBag != null) {
            ownerBag.removeItem(this.name);
            ownerBag = null;
        } else {
            System.out.println("  '" + name + "' isn't in any bag.");
        }
    }
    public void inspect() {
        System.out.println("\n  You examine the " + name + " closely...");
        displayStats();
    }

    // ── getters ────────────────────────────────────────────────────────────
    public String  getName()     { return name; }
    public String  getItemType() { return itemType; }
    public double  getWeight()   { return weight; }
    public boolean isUsable()    { return usable; }
    public Bag     getOwnerBag() { return ownerBag; }
    public void    setOwnerBag(Bag bag) { this.ownerBag = bag; }
}
