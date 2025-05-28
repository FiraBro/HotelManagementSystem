package main.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List; // Import necessary classes
import java.util.Scanner;
import main.model.Admin;
import main.model.Customer;
import main.model.Room;
import main.model.User;


public class HotelSystem {
    private final List<User> users = new ArrayList<>();
    private final List<Room> rooms = new ArrayList<>();

    public HotelSystem() {
        loadUsers();
        loadRooms();
    }

    private void loadUsers() {
        List<String[]> data = FileManager.readFile("src/resources/users.txt");
        for (String[] user : data) {
            if (user[2].equals("admin")) {
                users.add(new Admin(user[0], user[1]));
            } else {
                users.add(new Customer(user[0], user[1]));
            }
        }
    }

    private void loadRooms() {
        List<String[]> data = FileManager.readFile("src/resources/rooms.txt");
        for (String[] entry : data) {
            if (entry.length < 4 || entry[0].trim().isEmpty()) {
                System.out.println("Skipping invalid room entry: " + Arrays.toString(entry));
                continue;
            }
            try {
                int roomNumber = Integer.parseInt(entry[0].trim());
                String type = entry[1].trim();
                double price = Double.parseDouble(entry[2].trim());
                boolean isBooked = Boolean.parseBoolean(entry[3].trim());
                String bookedBy = entry.length > 4 ? entry[4].trim() : null;
                String duration = entry.length > 5 ? entry[5].trim() : null;

                Room room = new Room(roomNumber, type, price);
                if (isBooked) {
                    room.book(bookedBy, duration);
                }
                rooms.add(room);
            } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                System.out.println("Error loading room entry: " + Arrays.toString(entry));
            }
        }
    }
    public User login(String username, String password) {
    List<String[]> userEntries = FileManager.readFile("src/resources/users.txt");
    for (String[] user : userEntries) {
        if (user.length >= 3) {
            if (user[0].equals(username) && user[1].equals(password)) {
                if (user[2].equalsIgnoreCase("admin")) {
                    return new Admin(user[0], user[1]);
                } else {
                    return new Customer(user[0], user[1]);
                }
            }
        }
    }
    return null;
}

    // Add Food
    public void addfood(String name, int quantity, double price) {
        String filePath = "src/resources/food.txt";
        List<String[]> food = FileManager.readFile(filePath);
        boolean found = false;

        for (int i = 0; i < food.size(); i++) {
            String[] product = food.get(i);
            if (product[0].equalsIgnoreCase(name)) {
                int existingQty = Integer.parseInt(product[1]);
                double existingPrice = Double.parseDouble(product[2]);
                if (price == existingPrice) {
                    int newQty = existingQty + quantity;
                    product[1] = String.valueOf(newQty);
                    food.set(i, product);
                    FileManager.overwriteFile(filePath, food);
                    System.out.println("food exists, updated quantity to " + newQty);
                } else {
                    System.out.println("Price mismatch! You cannot add the same food with a different price.");
                }
                found = true;
                break;
            }
        }
        if (!found) {
            String line = name + "," + quantity + "," + price;
            FileManager.writeFile(filePath, line);
            System.out.println("food added successfully.");
        }
    }

    // Add Alcohol
    public void addalcohol(String name, int quantity, double price) {
        String filePath = "src/resources/alcohol.txt";
        List<String[]> alcohol = FileManager.readFile(filePath);
        boolean found = false;

        for (int i = 0; i < alcohol.size(); i++) {
            String[] product = alcohol.get(i);
            if (product[0].equalsIgnoreCase(name)) {
                int existingQty = Integer.parseInt(product[1]);
                double existingPrice = Double.parseDouble(product[2]);
                if (price == existingPrice) {
                    int newQty = existingQty + quantity;
                    product[1] = String.valueOf(newQty);
                    alcohol.set(i, product);
                    FileManager.overwriteFile(filePath, alcohol);
                    System.out.println("alcohol exists, updated quantity to " + newQty);
                } else {
                    System.out.println("Price mismatch! You cannot add the same alcohol with a different price.");
                }
                found = true;
                break;
            }
        }
        if (!found) {
            String line = name + "," + quantity + "," + price;
            FileManager.writeFile(filePath, line);
            System.out.println("alcohol added successfully.");
        }
    }

    // Add Soft Drink
    public void addsoftdrink(String name, int quantity, double price) {
        String filePath = "src/resources/softdrink.txt";
        List<String[]> softdrink = FileManager.readFile(filePath);
        boolean found = false;

        for (int i = 0; i < softdrink.size(); i++) {
            String[] product = softdrink.get(i);
            if (product[0].equalsIgnoreCase(name)) {
                int existingQty = Integer.parseInt(product[1]);
                double existingPrice = Double.parseDouble(product[2]);
                if (price == existingPrice) {
                    int newQty = existingQty + quantity;
                    product[1] = String.valueOf(newQty);
                    softdrink.set(i, product);
                    FileManager.overwriteFile(filePath, softdrink);
                    System.out.println("softdrink exists, updated quantity to " + newQty);
                } else {
                    System.out.println("Price mismatch! You cannot add the same softdrink with a different price.");
                }
                found = true;
                break;
            }
        }
        if (!found) {
            String line = name + "," + quantity + "," + price;
            FileManager.writeFile(filePath, line);
            System.out.println("softdrink added successfully.");
        }
    }

    // Show products by category
    public void showProductsByCategory(String category) {
        String filePath = "src/resources/" + category + ".txt";
        List<String[]> products = FileManager.readFile(filePath);
        System.out.println("\nAvailable " + category + ":");
        for (String[] product : products) {
            if (product.length == 3) {
                System.out.println("Name: " + product[0] + " | Quantity: " + product[1] + " | Price: $" + product[2]);
            }
        }
    }

    // Show all rooms
    public void showAllRooms() {
        List<String[]> roomEntries = FileManager.readFile("src/resources/rooms.txt");
        System.out.println("\nAll Rooms:");
        for (String[] room : roomEntries) {
            if (room.length >= 3) {
                System.out.printf("Room: %s | Type: %s | Price: $%s | Booked: %s%n",
                        room[0], room[1], room[2], (room.length > 3 ? room[3] : "false"));
            }
        }
    }

    // Delete a product by category and name
    public void deleteProduct(String category, String name) {
        String path = "src/resources/" + category + ".txt";
        List<String[]> products = FileManager.readFile(path);
        boolean found = false;
        List<String[]> updated = new ArrayList<>();
        for (String[] product : products) {
            if (!product[0].equalsIgnoreCase(name)) {
                updated.add(product);
            } else {
                found = true;
            }
        }
        if (found) {
            FileManager.overwriteFile(path, updated);
            System.out.println("Product deleted successfully from " + category + ".");
        } else {
            System.out.println("Product not found in " + category + ".");
        }
    }
    // Update a product by category and name
    public void updateProduct(String category, String name, Scanner scanner) {
        String path = "src/resources/" + category + ".txt";
        List<String[]> products = FileManager.readFile(path);
        boolean found = false;
        for (String[] product : products) {
            if (product[0].equalsIgnoreCase(name)) {
                System.out.print("Enter new quantity: ");
                int qty = scanner.nextInt();
                System.out.print("Enter new price: ");
                double price = scanner.nextDouble();
                scanner.nextLine();
                product[1] = String.valueOf(qty);
                product[2] = String.valueOf(price);
                found = true;
                break;
            }
        }
        if (found) {
            FileManager.overwriteFile(path, products);
            System.out.println("Product updated successfully in " + category + ".");
        } else {
            System.out.println("Product not found in " + category + ".");
        }
    }

    // Delete a room by number
    public void deleteRoom(int roomNumber) {
        List<String[]> roomEntries = FileManager.readFile("src/resources/rooms.txt");
        boolean found = false;
        List<String[]> updatedRooms = new ArrayList<>();
        for (String[] room : roomEntries) {
            if (room.length > 0 && !room[0].isEmpty()) {
                try {
                    if (Integer.parseInt(room[0]) != roomNumber) {
                        updatedRooms.add(room);
                    } else {
                        found = true;
                    }
                } catch (NumberFormatException ignored) {}
            }
        }
        if (found) {
            FileManager.overwriteFile("src/resources/rooms.txt", updatedRooms);
            System.out.println("Room deleted successfully.");
        } else {
            System.out.println("Room not found.");
        }
    }

    // Update a room
    public void updateRoom(int roomNumber) {
        List<String[]> roomEntries = FileManager.readFile("src/resources/rooms.txt");
        boolean found = false;
        try (Scanner scanner = new Scanner(System.in)) {
            for (String[] room : roomEntries) {
                if (room.length > 0 && !room[0].isEmpty()) {
                    try {
                        if (Integer.parseInt(room[0]) == roomNumber) {
                            found = true;
                            System.out.print("Enter new room type (single/double): ");
                            String newType = scanner.nextLine();
                            System.out.print("Enter new price: ");
                            double newPrice = scanner.nextDouble();
                            scanner.nextLine(); // consume newline
                            room[1] = newType;
                            room[2] = String.valueOf(newPrice);
                            break;
                        }
                    } catch (NumberFormatException ignored) {}
                }
            }
        }
        if (found) {
            FileManager.overwriteFile("src/resources/rooms.txt", roomEntries);
            System.out.println("Room updated successfully.");
        } else {
            System.out.println("Room not found.");
        }
    }

    // Show all food products
    public void showProducts() {
        List<String[]> products = FileManager.readFile("src/resources/food.txt");
        System.out.println("\nAvailable food:");
        for (String[] product : products) {
            if (product.length == 3) {
                System.out.println("Name: " + product[0] + " | Quantity: " + product[1] + " | Price: $" + product[2]);
            }
        }
    }

    // Order a product (not used in main flow)
    public void orderProduct(String productName, int qty) {
        List<String[]> products = FileManager.readFile("src/resources/products.txt");
        List<String> updatedLines = new ArrayList<>();
        boolean found = false;
        for (String[] product : products) {
            if (product.length == 3 && product[0].equalsIgnoreCase(productName)) {
                int availableQty = Integer.parseInt(product[1]);
                if (availableQty >= qty) {
                    int newQty = availableQty - qty;
                    updatedLines.add(product[0] + "," + newQty + "," + product[2]);
                    found = true;
                    System.out.println("Order placed for " + qty + " " + productName + "(s).");
                } else {
                    System.out.println("Not enough stock. Only " + availableQty + " available.");
                    return;
                }
            } else {
                updatedLines.add(String.join(",", product));
            }
        }
        if (!found) {
            System.out.println("Product not found.");
        } else {
            FileManager.overwriteFilearray("src/resources/products.txt", updatedLines);
        }
    }

    // Register a new customer
    public void registerCustomer(String username, String password) {
        for (User u : users) {
            if (u.getUsername().equalsIgnoreCase(username)) {
                System.out.println("Username already exists. Please try a different one.");
                return;
            }
        }
        Customer newCustomer = new Customer(username, password);
        users.add(newCustomer);
        String newUserLine = username + "," + password + ",customer";
        FileManager.writeFile("src/resources/users.txt", newUserLine);
    }

    // Book a room
    public boolean bookRoom(String username, int roomNumber, String duration) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == roomNumber && !room.isBooked()) {
                room.book(username, duration);
                saveRoomsToFile();
                System.out.println("Room " + roomNumber + " booked for " + duration + " nights  by " + username + ".");
                return true;
            }
        }
        System.out.println("Room " + roomNumber + " is not available.");
        return false;
    }

    // Save all rooms to file
    private void saveRoomsToFile() {
        List<String> roomLines = new ArrayList<>();
        for (Room room : rooms) {
            roomLines.add(room.toFileString());
        }
        FileManager.overwriteFilearray("src/resources/rooms.txt", roomLines);
    }

    // Show available rooms
    public void showAvailableRooms() {
        System.out.println("Available Rooms:");
        for (Room room : rooms) {
            if (!room.isBooked()) {
                System.out.println("Room " + room.getRoomNumber());
            }
        }
    }
}