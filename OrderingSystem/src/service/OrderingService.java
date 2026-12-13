package service;

import java.util.*;
import model.*;
import exception.OrderingException;

public class OrderingService {
    private DatabaseStore store;

    public OrderingService(DatabaseStore store) {
        this.store = store;
    }

    public User login(String username, String password) {
        for (User user : store.getUsers()) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) return user;
        }
        return null;
    }

    public void register(String role, String username, String password, String name)
            throws OrderingException {
        if (username.trim().isEmpty() || password.trim().isEmpty() || name.trim().isEmpty())
            throw new OrderingException("All fields are required.");
        for (User u : store.getUsers()) {
            if (u.getUsername().equalsIgnoreCase(username))
                throw new OrderingException("Username already exists.");
        }
        User user;
        if ("1".equals(role)) user = new Seller(username, password, name);
        else user = new Consumer(username, password, name);
        store.saveUser(user);
    }

    public void addProduct(String name, double price, int quantity, String seller)
            throws OrderingException {
        if (name.trim().isEmpty() || price <= 0 || quantity <= 0)
            throw new OrderingException("Enter a valid name, price and quantity.");
        store.saveProduct(name, price, quantity, seller);
    }

    // Overloaded method: add product with default quantity of 1.
    public void addProduct(String name, double price, String seller)
            throws OrderingException {
        addProduct(name, price, 1, seller);
    }

    public List<Product> getAvailableProducts() {
        List<Product> available = new ArrayList<Product>();
        for (Product p : store.getProducts()) if (p.getQuantity() > 0) available.add(p);
        return available;
    }

    public List<Product> getSellerProducts(String seller) {
        List<Product> result = new ArrayList<Product>();
        for (Product p : store.getProducts())
            if (p.getSellerUsername().equals(seller)) result.add(p);
        return result;
    }

    public void placeOrder(int productId, int quantity, String consumer)
            throws OrderingException {
        if (quantity <= 0) throw new OrderingException("Quantity must be greater than zero.");
        List<Product> products = store.getProducts();
        Product selected = null;
        for (Product p : products) if (p.getId() == productId) selected = p;
        if (selected == null) throw new OrderingException("Product not found.");
        if (selected.getQuantity() < quantity) throw new OrderingException("Insufficient stock.");

        Order order = new Order(0, selected.getId(), selected.getName(), consumer,
            selected.getSellerUsername(), quantity, selected.getPrice() * quantity, "PLACED");
        if (!store.saveOrder(order))
            throw new OrderingException("Insufficient stock or product no longer exists.");
    }

    public List<Order> getConsumerOrders(String consumer) {
        List<Order> result = new ArrayList<Order>();
        for (Order o : store.getOrders())
            if (o.getConsumerUsername().equals(consumer)) result.add(o);
        return result;
    }

    public List<Order> getSellerOrders(String seller) {
        List<Order> result = new ArrayList<Order>();
        for (Order o : store.getOrders())
            if (o.getSellerUsername().equals(seller)) result.add(o);
        return result;
    }
}
