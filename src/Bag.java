import java.util.ArrayList;

public abstract class Bag {
    protected String name;
    protected int capacity;
    protected ArrayList<Item> contents;
    protected boolean isOpen;

    public Bag(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
        this.contents = new ArrayList<>();
        this.isOpen = false;
    }

    public abstract void describe();
    public void open() {
        if (isOpen) {
            System.out.println(name + " is already open.");
        } else {
            isOpen = true;
            System.out.println("You open the " + name + ".");
        }
    }
    public void close() {
        if (!isOpen) {
            System.out.println(name + " is already closed.");
        } else {
            isOpen = false;
            System.out.println("You close the " + name + ".");
        }
    }
    public boolean addItem(Item item) {
        if (!isOpen) {
            System.out.println("Open the " + name + " first!");
            return false;
        }
        if (contents.size() >= capacity) {
            System.out.println(name + " is full! (capacity: " + capacity + ")");
            return false;
        }
        contents.add(item);
        item.setOwnerBag(this);
        System.out.println("  → '" + item.getName() + "' added to " + name + ".");
        return true;
    }
    public Item removeItem(String itemName) {
        if (!isOpen) {
            System.out.println("Open the " + name + " first!");
            return null;
        }
        for (Item item : contents) {
            if (item.getName().equalsIgnoreCase(itemName)) {
                contents.remove(item);
                item.setOwnerBag(null);
                System.out.println("  → '" + item.getName() + "' removed from " + name + ".");
                return item;
            }
        }
        System.out.println("  '" + itemName + "' not found in " + name + ".");
        return null;
    }
    public Item search(String itemName) {
        for (Item item : contents) {
            if (item.getName().equalsIgnoreCase(itemName)) {
                System.out.println("  Found '" + item.getName() + "' in " + name + ":");
                item.displayStats();
                return item;
            }
        }
        System.out.println("  '" + itemName + "' not found in " + name + ".");
        return null;
    }
    public void empty() {
        if (!isOpen) {
            System.out.println("Open the " + name + " first!");
            return;
        }
        int count = contents.size();
        for (Item item : contents) {
            item.setOwnerBag(null);
        }
        contents.clear();
        System.out.println("  " + name + " emptied. (" + count + " item(s) removed)");
    }
    public void listContents() {
        System.out.println("\n── " + name + " [" + contents.size() + "/" + capacity + "] ──");
        if (contents.isEmpty()) {
            System.out.println("  (empty)");
        } else {
            int i = 1;
            for (Item item : contents) {
                System.out.printf("  %d. %-20s [%-12s]  %.1f kg%n",
                        i++, item.getName(), item.getItemType(), item.getWeight());
            }
        }
    }
    public String            getName()     { return name; }
    public int               getCapacity() { return capacity; }
    public ArrayList<Item>   getContents() { return contents; }
    public boolean           isOpen()      { return isOpen; }
}
