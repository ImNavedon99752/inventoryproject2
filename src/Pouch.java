public class Pouch extends Bag {

    private boolean locked;   // Unique property

    public Pouch() {
        super("Pouch", 5);
        this.locked = false;
    }

    @Override
    public void describe() {
        System.out.println("A small leather pouch that clips to your belt.");
    }

    public void lock()   { locked = true;  System.out.println("Pouch locked."); }
    public void unlock() { locked = false; System.out.println("Pouch unlocked."); }

    @Override
    public void open() {
        if (locked) {
            System.out.println("The pouch is locked — unlock it first.");
        } else {
            super.open();   // Delegate to Bag.open()
        }
    }

    public boolean isLocked() { return locked; }
}