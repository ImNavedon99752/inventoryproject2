public class Consumable extends Item {

    private int    effectValue;
    private String effectType;

    public Consumable(String name, String description, double weight,
                      int effectValue, String effectType) {
        super(name, description, weight, true, "Consumable");
        this.effectValue = effectValue;
        this.effectType  = effectType;
    }
    @Override
    public void use() {
        System.out.println("  You consume the " + name + ".");
        System.out.println("  +" + effectValue + " " + effectType + " restored!");

        if (ownerBag != null) {
            String bagName = ownerBag.getName();
            ownerBag.getContents().remove(this);
            ownerBag = null;
            System.out.println("  ('" + name + "' consumed and removed from " + bagName + ")");
        } else {
            System.out.println("  ('" + name + "' consumed.)");
        }
    }

    @Override
    public void displayStats() {
        super.displayStats();
        System.out.println("  ✦  Effect : +" + effectValue + " " + effectType);
    }

    public int    getEffectValue() { return effectValue; }
    public String getEffectType()  { return effectType; }
}