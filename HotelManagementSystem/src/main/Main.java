package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import main.model.Room;
import main.model.User;
import main.service.FileManager;
import main.service.HotelSystem;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            HotelSystem system = new HotelSystem();

            boolean running = true;
            while (running) {
                System.out.println("Welcome to Hotel Inventory System");
                System.out.println("1. Admin Dashboard");
                System.out.println("2. User Interface");
                System.out.println("3. Exit");
                System.out.print("Select an option: ");
                int option;
                try {
                    option = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number.");
                    continue;
                }

                switch (option) {
                    case 1 -> {
                        // Admin login
                        System.out.print("Admin Username: ");
                        String username = scanner.nextLine();
                        System.out.print("Admin Password: ");
                        String password = scanner.nextLine();

                        User admin = system.login(username, password);
                        if (admin != null && admin.getRole().equalsIgnoreCase("admin")) {
                            boolean adminExit = false;
                            while (!adminExit) {
                                System.out.println("\n--------- Welcome to Admin Dashboard ---------");
                                System.out.println("1. Add Product");
                                System.out.println("2. Add Room");
                                System.out.println("3. Delete Product");
                                System.out.println("4. Delete Room");
                                System.out.println("5. Update Product");
                                System.out.println("6. Update Room");
                                System.out.println("7. Exit");
                                System.out.print("Enter your choice: ");
                                int adminChoice;
                                try {
                                    adminChoice = Integer.parseInt(scanner.nextLine());
                                } catch (NumberFormatException e) {
                                    System.out.println("Invalid input. Please enter a number.");
                                    continue;
                                }

                                switch (adminChoice) {
                                    case 1 -> {
                                        boolean productMenu = true;
                                        while (productMenu) {
                                            System.out.println("\n----- Welcome to Add Product Page -----");
                                            System.out.println("1. Add Food");
                                            System.out.println("2. Add Soft Drink");
                                            System.out.println("3. Add Alcohol Drink");
                                            System.out.println("4. Back to Admin Dashboard");
                                            System.out.print("Enter your choice: ");
                                            String prodChoiceInput = scanner.nextLine();
                                            int prodChoice;
                                            try {
                                                prodChoice = Integer.parseInt(prodChoiceInput);
                                            } catch (NumberFormatException e) {
                                                System.out.println("Invalid input. Please enter a number.");
                                                continue;
                                            }

                                            switch (prodChoice) {
                                                case 1 -> {
                                                    System.out.print("Enter food name: ");
                                                    String product = scanner.nextLine();
                                                    System.out.print("Enter quantity: ");
                                                    int quantity = scanner.nextInt();
                                                    System.out.print("Enter price: ");
                                                    double price = scanner.nextDouble();
                                                    scanner.nextLine();

                                                    system.addfood(product, quantity, price);
                                                }
                                                case 2 -> {
                                                    System.out.print("Enter soft drink name: ");
                                                    String softdrink = scanner.nextLine();
                                                    System.out.print("Enter quantity of soft drink: ");
                                                    int quantity = scanner.nextInt();
                                                    System.out.print("Enter price of your soft drink: ");
                                                    double price = scanner.nextDouble();
                                                    scanner.nextLine();

                                                    system.addsoftdrink(softdrink, quantity, price);
                                                }
                                                case 3 -> {
                                                    System.out.print("Enter alcohol drink name: ");
                                                    String alcohol = scanner.nextLine();
                                                    System.out.print("Enter quantity of alcohol drink: ");
                                                    int quantity = scanner.nextInt();
                                                    System.out.print("Enter price of your alcohol drink: ");
                                                    double price = scanner.nextDouble();
                                                    scanner.nextLine();

                                                    system.addalcohol(alcohol, quantity, price);
                                                }
                                                case 4 -> productMenu = false;
                                                default -> System.out.println("Invalid option. Try again.");
                                            }
                                            if (prodChoice >= 1 && prodChoice <= 3) {
                                                System.out.print("Do you want to add another product? (yes/no): ");
                                                String again = scanner.nextLine();
                                                if (!again.equalsIgnoreCase("yes")) productMenu = false;
                                            }
                                        }
                                    }
                                    case 2 -> {
                                        boolean addingRooms = true;
                                        while (addingRooms) {
                                            System.out.print("Enter room number: ");
                                            int roomNumber = scanner.nextInt();
                                            scanner.nextLine();

                                            List<String[]> existingRooms = FileManager.readFile("src/resources/rooms.txt");
                                            boolean roomExists = false;
                                            for (String[] r : existingRooms) {
                                                if (r.length > 0 && !r[0].isEmpty()) {
                                                    if (r[0].equals(String.valueOf(roomNumber))) {
                                                        roomExists = true;
                                                        break;
                                                    }
                                                }
                                            }

                                            if (roomExists) {
                                                System.out.println("room number already exists!");
                                            } else {
                                                System.out.print("Enter room type (single/double): ");
                                                String type = scanner.nextLine();
                                                System.out.print("Enter room price: ");
                                                double price = scanner.nextDouble();
                                                scanner.nextLine();

                                                String roomLine = roomNumber + "," + type + "," + price + ",false,,";
                                                FileManager.writeFile("src/resources/rooms.txt", roomLine);
                                                System.out.println("Room added successfully.");
                                            }

                                            System.out.print("Add another room? (yes/no): ");
                                            if (!scanner.nextLine().equalsIgnoreCase("yes")) addingRooms = false;
                                        }
                                    }
                                    case 3 -> {
                                        boolean deleting = true;
                                        while (deleting) {
                                            System.out.println("Select product type to delete from:");
                                            System.out.println("1. Food");
                                            System.out.println("2. Soft Drink");
                                            System.out.println("3. Alcohol Drink");
                                            System.out.println("4. Back to Admin Dashboard");
                                            System.out.print("Enter choice: ");
                                            String catInput = scanner.nextLine();
                                            int catChoice;
                                            try {
                                                catChoice = Integer.parseInt(catInput);
                                            } catch (NumberFormatException e) {
                                                System.out.println("Invalid input. Please enter a number.");
                                                continue;
                                            }
                                            if (catChoice == 4) break;

                                            String category = switch (catChoice) {
                                                case 1 -> "food";
                                                case 2 -> "softdrink";
                                                case 3 -> "alcohol";
                                                default -> {
                                                    System.out.println("Invalid category.");
                                                    yield null;
                                                }
                                            };

                                            system.showProductsByCategory(category);
                                            System.out.print("Enter product name to delete: ");
                                            String name = scanner.nextLine();
                                            system.deleteProduct(category, name);
                                            System.out.println("Updated list after deletion:");
                                            system.showProductsByCategory(category);
                                        }
                                    }
                                    case 4 -> {
                                        system.showAllRooms();
                                        System.out.print("Enter room number to delete: ");
                                        int roomNumber = scanner.nextInt();
                                        scanner.nextLine(); // consume newline
                                        system.deleteRoom(roomNumber);
                                        System.out.println("Updated list after deletion:");
                                        system.showAllRooms();
                                    }
                                    case 5 -> {
                                        boolean updating = true;
                                        while (updating) {
                                            System.out.println("\n--- Update Product Dashboard ---");
                                            System.out.println("1. Food");
                                            System.out.println("2. Soft Drink");
                                            System.out.println("3. Alcohol Drink");
                                            System.out.println("4. Back to Admin Dashboard");
                                            System.out.print("Enter your choice: ");
                                            String choiceInput = scanner.nextLine();
                                            int prodChoice;
                                            try {
                                                prodChoice = Integer.parseInt(choiceInput);
                                            } catch (NumberFormatException e) {
                                                System.out.println("Invalid input. Please enter a number.");
                                                continue;
                                            }

                                            if (prodChoice == 4) break;

                                            String category;
                                            switch (prodChoice) {
                                                case 1 -> category = "food";
                                                case 2 -> category = "softdrink";
                                                case 3 -> category = "alcohol";
                                                default -> {
                                                    System.out.println("Invalid category.");
                                                    continue;
                                                }
                                            }

                                            system.showProductsByCategory(category);
                                            System.out.print("Enter product name to update: ");
                                            String name = scanner.nextLine();
                                            system.updateProduct(category, name, scanner);
                                            System.out.println("Updated list after update:");
                                            system.showProductsByCategory(category);
                                        }
                                    }
                                    case 6 -> {
                                        system.showAllRooms();
                                        System.out.print("Enter room number to update: ");
                                        int roomNumber = scanner.nextInt();
                                        scanner.nextLine(); // consume newline
                                        system.updateRoom(roomNumber);
                                        System.out.println("Updated list after update:");
                                        system.showAllRooms();
                                    }
                                    case 7 -> {
                                        adminExit = true;
                                        System.out.println("Exiting Admin Dashboard...");
                                    }
                                    default -> System.out.println("Invalid option. Try again.");
                                }
                            }
                        } else {
                            System.out.println("Invalid admin login.");
                        }
                    }
                    case 2 -> {
                        boolean userExit = false;
                        List<String[]> orderedItems = new ArrayList<>();
                        List<Room> bookedRooms = new ArrayList<>();
                        while (!userExit) {
                            System.out.println("\n--- User Interface ---");
                            System.out.println("1. Order Product");
                            System.out.println("2. Book Room");
                            System.out.println("3. Exit");
                            System.out.print("Enter your choice: ");
                            String userChoice = scanner.nextLine();

                            switch (userChoice) {
                                case "1" -> {
                                    boolean ordering = true;
                                    while (ordering) {
                                        System.out.println("Select product category:");
                                        System.out.println("1. Food");
                                        System.out.println("2. Soft Drink");
                                        System.out.println("3. Alcohol Drink");
                                        System.out.println("4. Back");
                                        System.out.print("Enter your choice: ");
                                        String catInput = scanner.nextLine();
                                        int catChoice;
                                        try {
                                            catChoice = Integer.parseInt(catInput);
                                        } catch (NumberFormatException e) {
                                            System.out.println("Invalid input. Please enter a number.");
                                            continue;
                                        }
                                        if (catChoice == 4) break;

                                        String category;
                                        String filePath;
                                        switch (catChoice) {
                                            case 1 -> {
                                                category = "food";
                                                filePath = "src/resources/food.txt";
                                            }
                                            case 2 -> {
                                                category = "softdrink";
                                                filePath = "src/resources/softdrink.txt";
                                            }
                                            case 3 -> {
                                                category = "alcohol";
                                                filePath = "src/resources/alcohol.txt";
                                            }
                                            default -> {
                                                System.out.println("Invalid category.");
                                                continue;
                                            }
                                        }

                                        List<String[]> products = FileManager.readFile(filePath);
                                        if (products.isEmpty()) {
                                            System.out.println("No products available in this category.");
                                            continue;
                                        }
                                        System.out.println("Available " + category + "s:");
                                        for (String[] product : products) {
                                            if (product.length >= 3) {
                                                System.out.printf("Name: %s, Qty: %s, Price: $%s%n", product[0], product[1], product[2]);
                                            }
                                        }

                                        System.out.print("Enter product name: ");
                                        String productName = scanner.nextLine();
                                        System.out.print("Enter quantity: ");
                                        int qty;
                                        try {
                                            qty = Integer.parseInt(scanner.nextLine());
                                        } catch (NumberFormatException e) {
                                            System.out.println("Invalid quantity.");
                                            continue;
                                        }

                                        boolean found = false;
                                        for (String[] product : products) {
                                            if (product.length >= 3 && product[0].equalsIgnoreCase(productName)) {
                                                int availableQty;
                                                double price;
                                                try {
                                                    availableQty = Integer.parseInt(product[1]);
                                                    price = Double.parseDouble(product[2]);
                                                } catch (NumberFormatException e) {
                                                    System.out.println("Corrupted product data. Skipping.");
                                                    continue;
                                                }

                                                if (availableQty >= qty) {
                                                    product[1] = String.valueOf(availableQty - qty);
                                                    FileManager.overwriteFile(filePath, products);
                                                    orderedItems.add(new String[]{productName, String.valueOf(qty), String.valueOf(price)});
                                                    System.out.printf("Ordered %d %s for $%.2f%n", qty, productName, price * qty);
                                                    found = true;
                                                } else {
                                                    System.out.println("Not enough stock.");
                                                }
                                                break;
                                            }
                                        }

                                        if (!found) System.out.println("Product not found.");

                                        System.out.print("Do you want to order another product? (yes/no): ");
                                        String again = scanner.nextLine();
                                        if (!again.equalsIgnoreCase("yes")) ordering = false;
                                    }
                                }
                                case "2" -> {
                                    boolean booking = true;
                                    while (booking) {
                                        system.showAvailableRooms();
                                        System.out.print("Which type of room do you want? (single/double): ");
                                        String type = scanner.nextLine();

                                        List<String[]> data = FileManager.readFile("src/resources/rooms.txt");
                                        boolean roomFound = false;
                                        for (String[] room : data) {
                                            if (room.length >= 4 && room[1].equalsIgnoreCase(type) && room[3].equalsIgnoreCase("false")) {
                                                int roomNumber;
                                                double price;
                                                try {
                                                    roomNumber = Integer.parseInt(room[0]);
                                                    price = Double.parseDouble(room[2]);
                                                } catch (NumberFormatException e) {
                                                    System.out.println("Corrupted room data. Skipping.");
                                                    continue;
                                                }

                                                System.out.print("Enter your name: ");
                                                String name = scanner.nextLine();

                                                System.out.print("How many nights: ");
                                                int nights = scanner.nextInt();
                                                scanner.nextLine(); // consume newline

                                                if (system.bookRoom(name, roomNumber, String.valueOf(nights))) {
                                                    double totalRoomPrice = price * nights;
                                                    Room bookedRoom = new Room(roomNumber, type, totalRoomPrice);
                                                    bookedRooms.add(bookedRoom);
                                                    System.out.printf("Booked room %d (%s) for %d nights. Total: $%.2f%n", roomNumber, type, nights, totalRoomPrice);
                                                    roomFound = true;
                                                    break;
                                                }
                                            }
                                        }

                                        if (!roomFound) System.out.println("No available rooms of selected type.");

                                        System.out.print("Do you want to book another room? (yes/no): ");
                                        String another = scanner.nextLine();
                                        if (!another.equalsIgnoreCase("yes")) booking = false;
                                    }
                                }
                                case "3" -> {
                                    userExit = true;
                                    // Final Summary
                                    if (!orderedItems.isEmpty() || !bookedRooms.isEmpty()) {
                                        System.out.println("\n--- Final Summary ---");
                                        double total = 0;
                                        if (!orderedItems.isEmpty()) {
                                            System.out.println("Ordered Products:");
                                            for (String[] order : orderedItems) {
                                                String name = order[0];
                                                int quantity = Integer.parseInt(order[1]);
                                                double price = Double.parseDouble(order[2]);
                                                System.out.printf("Product: %-15s Qty: %-5d Price: $%-8.2f Subtotal: $%.2f%n", name, quantity, price, quantity * price);
                                                total += price * quantity;
                                            }
                                        }

                                        if (!bookedRooms.isEmpty()) {
                                            System.out.println("\nBooked Rooms:");
                                            for (Room r : bookedRooms) {
                                                System.out.printf("Room Number: %-5d Type: %-10s Price: $%.2f%n", r.getRoomNumber(), r.getType(), r.getPrice());
                                                total += r.getPrice();
                                            }
                                        }

                                        System.out.printf("\nTotal Amount Due: $%.2f%n", total);
                                    } else {
                                        System.out.println("No orders or bookings were made.");
                                    }
                                    System.out.println("Thank you for using the Hotel Inventory System!");
                                }
                                default -> System.out.println("Invalid option. Try again.");
                            }
                        }
                    }
                    case 3 -> {
                        System.out.println("Exiting system. Goodbye!");
                        running = false;
                    }
                    default -> System.out.println("Invalid option.");
                }
            }
        }
    }
}
