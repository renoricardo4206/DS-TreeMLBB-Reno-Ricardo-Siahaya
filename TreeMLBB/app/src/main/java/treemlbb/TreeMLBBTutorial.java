package treemlbb;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TreeMLBBTutorial {

    static class ItemNode {
        String name;
        String note;
        List<ItemNode> children;

        ItemNode(String name, String note) {
            this.name = name;
            this.note = note;
            this.children = new ArrayList<>();
        }

        void addChild(ItemNode child) {
            children.add(child);
        }
    }

    static void printTree(ItemNode node, int level) {
        if (node == null) return;
        String indent = "  ".repeat(level);
        System.out.println(indent + "- " + node.name + " -> " + node.note);
        for (ItemNode child : node.children) {
            printTree(child, level + 1);
        }
    }

    static void printAllBuildPaths(ItemNode node, List<String> path) {
        if (node == null) return;
        path.add(node.name);
        if (node.children.isEmpty()) {
            System.out.println(String.join(" -> ", path));
        } else {
            for (ItemNode child : node.children) {
                printAllBuildPaths(child, path);
            }
        }
        path.remove(path.size() - 1);
    }

    static int countNodes(ItemNode node) {
        if (node == null) return 0;
        int total = 1;
        for (ItemNode child : node.children) {
            total += countNodes(child);
        }
        return total;
    }

    static int countLeaves(ItemNode node) {
        if (node == null) return 0;
        if (node.children.isEmpty()) return 1;
        int total = 0;
        for (ItemNode child : node.children) {
            total += countLeaves(child);
        }
        return total;
    }

    static int height(ItemNode node) {
        if (node == null) return 0;
        if (node.children.isEmpty()) return 1;
        int maxChildHeight = 0;
        for (ItemNode child : node.children) {
            maxChildHeight = Math.max(maxChildHeight, height(child));
        }
        return 1 + maxChildHeight;
    }

    static boolean findPath(ItemNode node, String target, List<String> path) {
        if (node == null) return false;
        path.add(node.name);
        if (node.name.equalsIgnoreCase(target)) return true;
        for (ItemNode child : node.children) {
            if (findPath(child, target, path)) return true;
        }
        path.remove(path.size() - 1);
        return false;
    }

    static int countItemOccurrences(ItemNode node, String target) {
        if (node == null) return 0;
        int count = node.name.equalsIgnoreCase(target) ? 1 : 0;
        for (ItemNode child : node.children) {
            count += countItemOccurrences(child, target);
        }
        return count;
    }

    static void printPathsEndingWith(ItemNode node, String target, List<String> path) {
        if (node == null) return;
        path.add(node.name);
        if (node.name.equalsIgnoreCase(target)) {
            System.out.println(String.join(" -> ", path));
        }
        for (ItemNode child : node.children) {
            printPathsEndingWith(child, target, path);
        }
        path.remove(path.size() - 1);
    }

    public static void main(String[] args) {

        ItemNode root = new ItemNode("Start Build", "Root of MLBB Defense Item Tree");

        // TIER 1
        ItemNode vitalityCrystal = new ItemNode("Vitality Crystal", "Tier 1: Base HP +250");
        ItemNode leatherJerkin = new ItemNode("Leather Jerkin", "Tier 1: Base Physical Def +18");
        ItemNode heroRing = new ItemNode("Hero's Ring", "Tier 1: Base Utility +150 HP");
        ItemNode expertGloves = new ItemNode("Expert Gloves", "Tier 1: +5 CD Reduction");
        ItemNode healingNecklace = new ItemNode("Healing Necklace", "Tier 1: +6 HP Regen");

        root.addChild(vitalityCrystal);
        root.addChild(leatherJerkin);
        root.addChild(heroRing);
        root.addChild(expertGloves);
        root.addChild(healingNecklace);

        // TASK 1: Menambah 1 cabang baru dengan 1 item fiktif
        ItemNode mythicalShard = new ItemNode("Mythical Shard", "Tier 1: Item tambahan untuk Task 1");
        root.addChild(mythicalShard);

        // TIER 2
        ItemNode aresBelt = new ItemNode("Ares Belt", "Tier 2: +700 HP");
        vitalityCrystal.addChild(aresBelt);

        ItemNode moltenEssence = new ItemNode("Molten Essence", "Tier 2: +700 HP, Burning effect");
        vitalityCrystal.addChild(moltenEssence);

        ItemNode silenceRobe = new ItemNode("Silence Robe", "Tier 2: +30 Magic Def");
        vitalityCrystal.addChild(silenceRobe);

        ItemNode blackIceShield = new ItemNode("Black Ice Shield", "Tier 2: +30 Physical Def, +10% CD Reduction");
        leatherJerkin.addChild(blackIceShield);

        ItemNode dreadnaughtArmor = new ItemNode("Dreadnaught Armor", "Tier 2: +30 Physical Def");
        leatherJerkin.addChild(dreadnaughtArmor);

        ItemNode steelLegplates = new ItemNode("Steel Legplates", "Tier 2: +22 Physical Def, +200 HP");
        leatherJerkin.addChild(steelLegplates);

        // TIER 3
        ItemNode fleetingTime = new ItemNode("Fleeting Time", "Tier 3: +500 HP, +15% CD Reduction");
        heroRing.addChild(fleetingTime);
        heroRing.addChild(new ItemNode("Hero's Ring", "Component for Fleeting Time"));
        expertGloves.addChild(new ItemNode("Fleeting Time", "Tier 3"));

        ItemNode radiantArmor = new ItemNode("Radiant Armor", "Tier 3: +850 HP, +44 Magic Def");
        silenceRobe.addChild(radiantArmor);
        healingNecklace.addChild(new ItemNode("Radiant Armor", "Tier 3"));

        ItemNode chasticePauldron = new ItemNode("Chastice Pauldron", "Tier 3: +500 HP, +10% CD Reduction");
        steelLegplates.addChild(chasticePauldron);
        aresBelt.addChild(chasticePauldron);

        ItemNode bruteForce = new ItemNode("Brute Force Breastplate", "Tier 3: +600 HP, +30 Physical Def");
        aresBelt.addChild(bruteForce);
        heroRing.addChild(new ItemNode("Brute Force Breastplate", "Tier 3"));
        leatherJerkin.addChild(new ItemNode("Brute Force Breastplate", "Tier 3"));

        ItemNode immortality = new ItemNode("Immortality", "Tier 3: +800 HP, Revive effect");
        aresBelt.addChild(immortality);
        vitalityCrystal.addChild(new ItemNode("Immortality", "Tier 3"));
        leatherJerkin.addChild(new ItemNode("Immortality", "Tier 3"));

        ItemNode dominanceIce = new ItemNode("Dominance Ice", "Tier 3: +600 HP, +50 Physical Def, -30% Heal");
        blackIceShield.addChild(dominanceIce);
        leatherJerkin.addChild(new ItemNode("Dominance Ice", "Tier 3"));

        ItemNode athenaShield = new ItemNode("Athena's Shield", "Tier 3: +900 HP, +52 Magic Def");
        silenceRobe.addChild(athenaShield);
        vitalityCrystal.addChild(new ItemNode("Athena's Shield", "Tier 3"));

        ItemNode oracle = new ItemNode("Oracle", "Tier 3: +850 HP, +36 Magic Def, +30% Shield/Heal");
        heroRing.addChild(oracle);
        heroRing.addChild(new ItemNode("Hero's Ring", "Component for Oracle"));
        vitalityCrystal.addChild(new ItemNode("Oracle", "Tier 3"));

        ItemNode antiqueCuirass = new ItemNode("Antique Cuirass", "Tier 3: +770 HP, +50 Physical Def");
        dreadnaughtArmor.addChild(antiqueCuirass);
        aresBelt.addChild(new ItemNode("Antique Cuirass", "Tier 3"));

        ItemNode guardianHelmet = new ItemNode("Guardian Helmet", "Tier 3: +1550 HP, +20 HP Regen");
        aresBelt.addChild(guardianHelmet);
        aresBelt.addChild(new ItemNode("Ares Belt", "Component for Guardian Helmet"));
        aresBelt.addChild(new ItemNode("Ares Belt", "Component for Guardian Helmet"));

        ItemNode cursedHelmet = new ItemNode("Cursed Helmet", "Tier 3: +1200 HP, +25 Physical Def");
        moltenEssence.addChild(cursedHelmet);
        aresBelt.addChild(new ItemNode("Cursed Helmet", "Tier 3"));

        ItemNode thunderBelt = new ItemNode("Thunder Belt", "Tier 3: +770 HP, +25 Physical Def");
        aresBelt.addChild(thunderBelt);
        leatherJerkin.addChild(new ItemNode("Thunder Belt", "Tier 3"));

        ItemNode queenWings = new ItemNode("Queen's Wings", "Tier 3: +600 HP, +10% CD Reduction");
        aresBelt.addChild(queenWings);
        heroRing.addChild(new ItemNode("Queen's Wings", "Tier 3"));
        expertGloves.addChild(new ItemNode("Queen's Wings", "Tier 3"));

        ItemNode bladeArmor = new ItemNode("Blade Armor", "Tier 3: +70 Physical Def, Basic Attack reflect");
        steelLegplates.addChild(bladeArmor);
        leatherJerkin.addChild(new ItemNode("Leather Jerkin", "Component for Blade Armor"));
        leatherJerkin.addChild(new ItemNode("Leather Jerkin", "Component for Blade Armor"));

        // TASK 5: Menambah 1 level (Tier 4) dengan 1 item fiktif
        bladeArmor.addChild(new ItemNode("Awakened Blade Armor", "Tier 4: Item fiktif untuk Task 5"));

        // OUTPUT
        System.out.println("=".repeat(60));
        System.out.println("=== MLBB DEFENSE ITEM TREE ===");
        System.out.println("=".repeat(60));
        printTree(root, 0);

        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== TREE STATISTICS ===");
        System.out.println("=".repeat(60));
        System.out.println("Total Nodes: " + countNodes(root));
        System.out.println("Total Leaves: " + countLeaves(root));
        System.out.println("Tree Height: " + height(root));

        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== TASK 2: COUNT ITEM OCCURRENCES ===");
        System.out.println("=".repeat(60));
        String targetItem = "Immortality";
        int occurrences = countItemOccurrences(root, targetItem);
        System.out.println("Item '" + targetItem + "' muncul sebanyak: " + occurrences + " kali");

        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== TASK 3: ALL PATHS ENDING WITH 'IMMORTALITY' ===");
        System.out.println("=".repeat(60));
        List<String> pathList = new ArrayList<>();
        printPathsEndingWith(root, "Immortality", pathList);

        System.out.println("\n" + "=".repeat(60));
        System.out.println("=== TASK 4: USER INPUT (SCANNER) ===");
        System.out.println("=".repeat(60));
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan nama item yang ingin dicari: ");
        String userInput = scanner.nextLine();

        List<String> userPath = new ArrayList<>();
        if (findPath(root, userInput, userPath)) {
            System.out.println("Jalur ke '" + userInput + "': " + String.join(" -> ", userPath));
        } else {
            System.out.println("Error: Item '" + userInput + "' tidak ditemukan dalam tree.");
        }

        scanner.close();
    }
}