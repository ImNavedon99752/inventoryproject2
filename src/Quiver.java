public class Quiver extends Bag {

    private double maxWeight;

    public Quiver() {
        super("Quiver", 30);
        this.maxWeight = 15.0;
    }

    @Override
    public void describe() {
        System.out.println("A leather quiver worn across the back — designed for arrows and bolts.");
    }

    public double currentWeight() {
        double total = 0;
        for (Item item : contents) {
            total += item.getWeight();
        }
        return total;
    }

    @Override
    public boolean addItem(Item item) {
        if (!(item instanceof Projectile)) {
            System.out.println("  The quiver only holds projectiles — can't add '" + item.getName() + "'.");
            return false;
        }
        if (currentWeight() + item.getWeight() > maxWeight) {
            System.out.printf("  Quiver weight limit reached (%.1f kg).%n", maxWeight);
            return false;
        }
        return super.addItem(item);
    }

    public double getMaxWeight()     { return maxWeight; }
    public double getCurrentWeight() { return currentWeight(); }
}