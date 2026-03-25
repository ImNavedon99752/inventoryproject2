public class Weapon extends Item {

    private int damageValue;

    public Weapon(String name, String description, double weight, int damageValue) {
        super(name, description, weight, true, "Weapon");
        this.damageValue = damageValue;
    }

    @Override
    public void use() {
        System.out.println("  You swing the " + name + "! It deals " + damageValue + " damage!");
    }

    @Override
    public void displayStats() {
        super.displayStats();
        System.out.println("  ⚔  Damage : " + damageValue);
    }

    public int getDamageValue() { return damageValue; }
}