public class Projectile extends Item {

    private int quantity;

    public Projectile(String name, String description, double weight, int quantity) {
        super(name, description, weight, true, "Projectile");
        this.quantity = quantity;
    }

    @Override
    public void use() {
        if (quantity <= 0) {
            System.out.println("  You have no " + name + "s left!");
            return;
        }
        quantity--;
        System.out.println("  You fire a " + name + "! (" + quantity + " remaining)");

        if (quantity == 0) {
            System.out.println("  You've run out of " + name + "s.");
            if (ownerBag != null) {
                String bagName = ownerBag.getName();
                ownerBag.getContents().remove(this);
                ownerBag = null;
                System.out.println("  ('" + name + "' removed from " + bagName + ")");
            }
        }
    }

    @Override
    public void displayStats() {
        super.displayStats();
        System.out.println("  ➶  Quantity : " + quantity);
    }

    public int getQuantity() { return quantity; }
}