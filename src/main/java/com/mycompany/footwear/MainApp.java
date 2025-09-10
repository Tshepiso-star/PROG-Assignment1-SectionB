package com.mycompany.footwear;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            int choice;
            
            do {
                System.out.println("\n=== Footwear Store Management ===");
                System.out.println("1. Add Footwear");
                System.out.println("2. Search Footwear");
                System.out.println("3. Update Footwear");
                System.out.println("4. Delete Footwear");
                System.out.println("5. Display Report");
                System.out.println("6. Exit");
                System.out.print("Choose an option: ");
                choice = input.nextInt();
                input.nextLine();
                
                switch (choice) {
                    case 1 -> FootwearManager.addFootwear();
                    case 2 -> {
                        System.out.print("Enter ID to search: ");
                        String id = input.nextLine();
                        Footwear f = FootwearManager.searchFootwear(id);
                        System.out.println(f != null ? f : "Footwear not found.");
                    }
                    case 3 -> FootwearManager.updateFootwear();
                    case 4 -> FootwearManager.deleteFootwear();
                    case 5 -> FootwearManager.displayReport();
                    case 6 -> System.out.println("Exiting...");
                    default -> System.out.println("Invalid choice, try again.");
                }
            } while (choice != 6);
        }
    }
}
