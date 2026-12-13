package main;

import java.util.*;
import model.*;
import service.*;
import exception.OrderingException;

public class OrderingSystem {
    private static Scanner sc = new Scanner(System.in);
    private static OrderingService service = new OrderingService(new DatabaseStore());

    public static void main(String[] args) {
        System.out.println("===== SIMPLE ORDERING SYSTEM =====");
        while (true) {
            System.out.println("\\n1. Register\\n2. Login\\n3. Exit");
            int choice = readInt("Enter choice: ");
            try {
                if (choice == 1) register();
                else if (choice == 2) login();
                else if (choice == 3) {
                    System.out.println("Thank you for using the Ordering System.");
                    break;
                } else System.out.println("Invalid choice.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void register() throws OrderingException {
        System.out.println("Register as: 1. Seller  2. Consumer");
        String role = sc.nextLine().trim();
        if (!role.equals("1") && !role.equals("2")) {
            System.out.println("Invalid role.");
            return;
        }
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Username: ");
        String username = sc.nextLine().trim();
        System.out.print("Password: ");
        String password = sc.nextLine();
        service.register(role, username, password, name);
        System.out.println("Registration successful. Please login.");
    }

    private static void login() {
        System.out.print("Username: ");
        String username = sc.nextLine().trim();
        System.out.print("Password: ");
        String password = sc.nextLine();
        User user = service.login(username, password);
        if (user == null) {
            System.out.println("Invalid username or password.");
            return;
        }
        System.out.println("Welcome, " + user.getName() + "!");
        if (user instanceof Seller) sellerMenu((Seller) user);
        else consumerMenu((Consumer) user);
    }

    private static void sellerMenu(Seller seller) {
        while (true) {
            System.out.println("\\n--- SELLER MENU ---");
            System.out.println("1. Add Product\\n2. View My Products\\n3. View Orders Received\\n4. Logout");
            int choice = readInt("Enter choice: ");
            try {
                if (choice == 1) {
                    System.out.print("Product name: ");
                    String name = sc.nextLine();
                    double price = readDouble("Price: ");
                    int quantity = readInt("Quantity: ");
                    service.addProduct(name, price, quantity, seller.getUsername());
                    System.out.println("Product added successfully.");
                } else if (choice == 2) showProducts(service.getSellerProducts(seller.getUsername()));
                else if (choice == 3) showOrders(service.getSellerOrders(seller.getUsername()));
                else if (choice == 4) break;
                else System.out.println("Invalid choice.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void consumerMenu(Consumer consumer) {
        while (true) {
            System.out.println("\\n--- CONSUMER MENU ---");
            System.out.println("1. View Products\\n2. Place Order\\n3. View My Orders\\n4. Logout");
            int choice = readInt("Enter choice: ");
            try {
                if (choice == 1) showProducts(service.getAvailableProducts());
                else if (choice == 2) {
                    showProducts(service.getAvailableProducts());
                    int id = readInt("Enter product ID: ");
                    int quantity = readInt("Enter quantity: ");
                    service.placeOrder(id, quantity, consumer.getUsername());
                    System.out.println("Order placed successfully.");
                } else if (choice == 3) showOrders(service.getConsumerOrders(consumer.getUsername()));
                else if (choice == 4) break;
                else System.out.println("Invalid choice.");
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void showProducts(List<Product> products) {
        System.out.println("\\nID | Product | Price | Available | Seller");
        if (products.isEmpty()) System.out.println("No products found.");
        for (Product p : products)
            System.out.println(p.getId() + " | " + p.getName() + " | Rs." + p.getPrice() +
                " | " + p.getQuantity() + " | " + p.getSellerUsername());
    }

    private static void showOrders(List<Order> orders) {
        System.out.println("\\nOrder ID | Product | Consumer | Quantity | Total | Status");
        if (orders.isEmpty()) System.out.println("No orders found.");
        for (Order o : orders)
            System.out.println(o.getId() + " | " + o.getProductName() + " | " +
                o.getConsumerUsername() + " | " + o.getQuantity() + " | Rs." +
                o.getTotal() + " | " + o.getStatus());
    }

    private static int readInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                int value = Integer.parseInt(sc.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }
}
