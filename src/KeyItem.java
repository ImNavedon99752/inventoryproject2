public class KeyItem extends Item {

    private String keyId;   // Unique property — must match Chest.requiresKey

    public KeyItem(String name, String description, double weight, String keyId) {
        super(name, description, weight, false, "KeyItem");
        this.keyId = keyId;
    }

    @Override
    public void use() {
        System.out.println("  '" + name + "' is a key item and can't be used directly.");
        System.out.println("  Use 'unlock' to try it on a locked chest.");
    }

    public boolean tryUnlock(Chest chest) {
        return chest.openWithKey(this);
    }

    @Override
    public void displayStats() {
        super.displayStats();
        System.out.println("  🗝  Key ID : " + keyId);
    }

    public String getKeyId() { return keyId; }
}