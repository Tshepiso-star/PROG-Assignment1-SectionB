package com.mycompany.footwear;

import java.util.ArrayList;
import java.util.Scanner;

public class FootwearManager {
    private static final ArrayList<Footwear> inventory = new ArrayList<>();
    private static final Scanner input = new Scanner(System.in);

    // Add footwear to inventory
    public static void addFootwear() {
        System.out.println("Select type: 1. Sneakers  2. Boots");
        int type = input.nextInt();
        input.nextLine();

        System.out.print("Enter ID: ");
        String id = input.nextLine();

        System.out.print("Enter Brand: ");
        String brand = input.nextLine();

        System.out.print("Enter Price: ");
        double price = input.nextDouble();

        System.out.print("Enter Stock: ");
        int stock = input.nextInt();
        input.nextLine();

        if (type == 1) {
            System.out.print("Enter Style: ");
            String style = input.nextLine();
            inventory.add(new Sneakers(id, brand, price, stock, style));
        } else {
            System.out.print("Is Waterproof (true/false): ");
            boolean waterproof = input.nextBoolean();
            inventory.add(new Boots(id, brand, price, stock, waterproof));
        }

        System.out.println("Footwear added successfully!");
    }

    // Search footwear by ID
    public static Footwear searchFootwear(String id) {
        for (Footwear f : inventory) {
            if (f.getId().equalsIgnoreCase(id)) {
                return f;
            }
        }
        return null;
    }

    // Update footwear
    public static void updateFootwear() {
        System.out.print("Enter ID of footwear to update: ");
        String id = input.nextLine();

        Footwear f = searchFootwear(id);
        if (f != null) {
            System.out.print("Enter new price: ");
            f.setPrice(input.nextDouble());

            System.out.print("Enter new stock: ");
            f.setStock(input.nextInt());
            input.nextLine();

            System.out.println("Updated successfully!");
        } else {
            System.out.println("Footwear not found.");
        }
    }

    // Delete footwear
    public static void deleteFootwear() {
        System.out.print("Enter ID of footwear to delete: ");
        String id = input.nextLine();

        Footwear f = searchFootwear(id);
        if (f != null) {
            inventory.remove(f);
            System.out.println("Deleted successfully!");
        } else {
            System.out.println("Footwear not found.");
        }
    }

    // Display report
    public static void displayReport() {
        if (inventory.isEmpty()) {
            System.out.println("No footwear available.");
        } else {
            System.out.println("Footwear Report:");
            for (Footwear f : inventory) {
                System.out.println(f);
            }
        }
    }

    public static ArrayList<Footwear> getInventory() {
        return inventory;
    }
}

