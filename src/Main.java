import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class Main {


    private static Map<String, Item> buildDemoItems() {
        Map<String, Item> items = new HashMap<>();

        items.put("iron sword",     new Weapon    ("Iron Sword",    "A standard iron longsword.",      3.5, 25));
        items.put("battle axe",     new Weapon    ("Battle Axe",    "Heavy axe — slow but powerful.",  5.0, 40));
        items.put("health potion",  new Consumable("Health Potion", "Restores 50 HP.",                 0.5, 50,  "HP"));
        items.put("elixir",         new Consumable("Elixir",        "Restores 100 HP and 50 MP.",      0.7, 100, "HP"));
        items.put("arrow",          new Projectile("Arrow",         "A standard wooden arrow.",        0.1, 20));
        items.put("crossbow bolt",  new Projectile("Crossbow Bolt", "Steel-tipped bolt.",              0.15,15));
        items.put("rusty key",      new KeyItem   ("Rusty Key",     "Old key — what does it open?",    0.2, "chest_001"));
        items.put("crystal key",    new KeyItem   ("Crystal Key",   "Shimmers with inner light.",      0.3, "chest_002"));

        return items;
    }

    private static void printHelp() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════════╗");
        System.out.println("  ║              AVAILABLE COMMANDS              ║");
        System.out.println("  ╠══════════════════════════════════════════════╣");
        System.out.println("  ║  BAG COMMANDS                                ║");
        System.out.println("  ║   open       — open your active bag          ║");
        System.out.println("  ║   close      — close your active bag         ║");
        System.out.println("  ║   list       — list bag contents             ║");
        System.out.println("  ║   empty      — remove all items from bag     ║");
        System.out.println("  ║   switch     — switch active bag             ║");
        System.out.println("  ╠══════════════════════════════════════════════╣");
        System.out.println("  ║  ITEM COMMANDS                               ║");
        System.out.println("  ║   add <name>    — add a demo item to bag     ║");
        System.out.println("  ║   remove <name> — remove item from bag       ║");
        System.out.println("  ║   search <name> — search for item in bag     ║");
        System.out.println("  ║   use <name>    — use an item                ║");
        System.out.println("  ║   drop <name>   — drop an item               ║");
        System.out.println("  ║   inspect <name>— inspect an item            ║");
        System.out.println("  ╠══════════════════════════════════════════════╣");
        System.out.println("  ║  CHEST COMMANDS                              ║");
        System.out.println("  ║   unlock     — try key on locked chest       ║");
        System.out.println("  ╠══════════════════════════════════════════════╣");
        System.out.println("  ║   help       — show this menu                ║");
        System.out.println("  ║   quit       — exit                          ║");
        System.out.println("  ╚══════════════════════════════════════════════╝");
    }

    public static void main(String[] args) {

        System.out.println("\n" + "═".repeat(50));
        System.out.println("       INVENTORY SYSTEM  —  Adventure Mode");
        System.out.println("═".repeat(50));

        Backpack backpack = new Backpack();
        Pouch    pouch    = new Pouch();
        Quiver   quiver   = new Quiver();
        Chest    chest    = new Chest("Treasure Chest");
        chest.lockChest("chest_001");

        Map<String, Bag> bags = new HashMap<>();
        bags.put("backpack", backpack);
        bags.put("pouch",    pouch);
        bags.put("quiver",   quiver);
        bags.put("chest",    chest);

        Bag activeBag = backpack;

        Map<String, Item> demoItems = buildDemoItems();

        System.out.println("\nYou start with a " + activeBag.getName() + ".");
        System.out.println("Type 'help' for a list of commands.\n");
        System.out.println("Demo items you can add:");
        for (String key : demoItems.keySet()) {
            Item it = demoItems.get(key);
            System.out.println("  • " + it.getName() + "  [" + it.getItemType() + "]");
        }

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("\n> ");

            if (!scanner.hasNextLine()) break;
            String raw = scanner.nextLine().trim();
            if (raw.isEmpty()) continue;

            String[] parts   = raw.split(" ", 2);
            String   command = parts[0].toLowerCase();
            String   arg     = (parts.length > 1) ? parts[1].toLowerCase() : "";

            switch (command) {

                case "open":
                    activeBag.open();
                    break;

                case "close":
                    activeBag.close();
                    break;

                case "list":
                    activeBag.listContents();
                    break;

                case "empty":
                    activeBag.empty();
                    break;

                case "switch":
                    System.out.println("  Bags available: " + bags.keySet());
                    System.out.print("  Switch to: ");
                    String choice = scanner.nextLine().trim().toLowerCase();
                    if (bags.containsKey(choice)) {
                        activeBag = bags.get(choice);
                        System.out.println("  Active bag is now: " + activeBag.getName());
                        activeBag.describe();
                    } else {
                        System.out.println("  Unknown bag.");
                    }
                    break;

                case "add":
                    if (arg.isEmpty()) {
                        System.out.println("  Usage: add <item name>");
                        System.out.println("  Available: " + demoItems.keySet());
                    } else if (demoItems.containsKey(arg)) {
                        Item item = demoItems.get(arg);
                        activeBag.addItem(item);
                    } else {
                        System.out.println("  No demo item named '" + arg + "'.");
                        System.out.println("  Available: " + demoItems.keySet());
                    }
                    break;

                case "remove":
                    if (arg.isEmpty()) {
                        System.out.println("  Usage: remove <item name>");
                    } else {
                        activeBag.removeItem(arg);
                    }
                    break;

                case "search":
                    if (arg.isEmpty()) {
                        System.out.println("  Usage: search <item name>");
                    } else {
                        activeBag.search(arg);
                    }
                    break;

                case "use":
                    if (arg.isEmpty()) {
                        System.out.println("  Usage: use <item name>");
                    } else {
                        Item found = null;
                        for (Item i : activeBag.getContents()) {
                            if (i.getName().equalsIgnoreCase(arg)) { found = i; break; }
                        }
                        if (found != null) {
                            if (found.isUsable()) {
                                found.use();
                            } else {
                                found.use();
                            }
                        } else {
                            System.out.println("  '" + arg + "' not found in " + activeBag.getName() + ".");
                        }
                    }
                    break;

                case "drop":
                    if (arg.isEmpty()) {
                        System.out.println("  Usage: drop <item name>");
                    } else {
                        Item toDrop = null;
                        for (Item i : activeBag.getContents()) {
                            if (i.getName().equalsIgnoreCase(arg)) { toDrop = i; break; }
                        }
                        if (toDrop != null) {
                            toDrop.drop();
                        } else {
                            System.out.println("  '" + arg + "' not found.");
                        }
                    }
                    break;

                case "inspect":
                    if (arg.isEmpty()) {
                        System.out.println("  Usage: inspect <item name>");
                    } else {
                        Item toInspect = null;
                        for (Item i : activeBag.getContents()) {
                            if (i.getName().equalsIgnoreCase(arg)) { toInspect = i; break; }
                        }
                        if (toInspect != null) {
                            toInspect.inspect();
                        } else {
                            System.out.println("  '" + arg + "' not found.");
                        }
                    }
                    break;

                case "unlock":
                    KeyItem foundKey = null;
                    for (Bag b : bags.values()) {
                        for (Item i : b.getContents()) {
                            if (i instanceof KeyItem) { foundKey = (KeyItem) i; break; }
                        }
                        if (foundKey != null) break;
                    }
                    if (foundKey != null) {
                        System.out.println("  Trying '" + foundKey.getName() + "' on the " + chest.getName() + "...");
                        foundKey.tryUnlock(chest);
                    } else {
                        System.out.println("  You don't have any keys in your bags.");
                    }
                    break;



                case "help":
                    printHelp();
                    break;

                case "quit":
                case "exit":
                case "q":
                    System.out.println("\nFarewell, adventurer!");
                    scanner.close();
                    return;

                default:
                    System.out.println("  Unknown command: '" + command + "'. Type 'help' for options.");
                    break;
            }
        }

        scanner.close();
    }
}