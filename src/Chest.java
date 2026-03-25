public class Chest extends Bag {

    private String requiresKey;

    public Chest(String name) {
        super(name, 50);
        this.requiresKey = null;
    }

    @Override
    public void describe() {
        System.out.println("A heavy wooden chest reinforced with iron bands. "
                + (requiresKey != null ? "[LOCKED]" : "[UNLOCKED]"));
    }

    public void lockChest(String keyId) {
        this.requiresKey = keyId;
        this.isOpen = false;
        System.out.println("  Chest locked. Requires key: '" + keyId + "'.");
    }

    public boolean openWithKey(KeyItem keyItem) {
        if (requiresKey == null) {
            super.open();
            return true;
        }
        if (keyItem.getKeyId().equals(requiresKey)) {
            requiresKey = null;
            isOpen = true;
            System.out.println("  '" + keyItem.getName() + "' fits the lock — chest opened!");
            return true;
        }
        System.out.println("  '" + keyItem.getName() + "' does not fit this chest.");
        return false;
    }

    @Override
    public void open() {
        if (requiresKey != null) {
            System.out.println("  The chest is locked. You need key '" + requiresKey + "'.");
        } else {
            super.open();
        }
    }

    public String getRequiresKey() { return requiresKey; }
}