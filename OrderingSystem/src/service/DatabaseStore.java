package service;

import db_config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.Consumer;
import model.Order;
import model.Product;
import model.Seller;
import model.User;

public class DatabaseStore {
    public List<User> getUsers() {
        List<User> result = new ArrayList<User>();
        String sql = "SELECT username, password, name, role FROM users ORDER BY username";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rows = statement.executeQuery()) {
            while (rows.next()) {
                String role = rows.getString("role");
                String username = rows.getString("username");
                String password = rows.getString("password");
                String name = rows.getString("name");
                if ("SELLER".equals(role)) result.add(new Seller(username, password, name));
                else if ("CONSUMER".equals(role)) result.add(new Consumer(username, password, name));
            }
            return result;
        } catch (SQLException e) {
            throw new IllegalStateException(
                "Could not load users from the database: " + e.getMessage(), e);
        }
    }

    public void saveUser(User user) {
        String sql = "INSERT INTO users (username, password, name, role) VALUES (?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, user.getUsername());
            statement.setString(2, user.getPassword());
            statement.setString(3, user.getName());
            statement.setString(4, user.getRole());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Could not save user to the database.", e);
        }
    }

    public List<Product> getProducts() {
        List<Product> result = new ArrayList<Product>();
        String sql = "SELECT product_id, product_name, price, quantity, seller_username "
            + "FROM products ORDER BY product_id";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rows = statement.executeQuery()) {
            while (rows.next()) {
                result.add(new Product(rows.getInt("product_id"),
                    rows.getString("product_name"), rows.getDouble("price"),
                    rows.getInt("quantity"), rows.getString("seller_username")));
            }
            return result;
        } catch (SQLException e) {
            throw new IllegalStateException("Could not load products from the database.", e);
        }
    }

    public void saveProduct(String name, double price, int quantity, String sellerUsername) {
        String sql = "INSERT INTO products (product_name, price, quantity, seller_username) "
            + "VALUES (?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setDouble(2, price);
            statement.setInt(3, quantity);
            statement.setString(4, sellerUsername);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new IllegalStateException("Could not save product to the database.", e);
        }
    }

    public List<Order> getOrders() {
        List<Order> result = new ArrayList<Order>();
        String sql = "SELECT order_id, product_id, product_name, consumer_username, "
            + "seller_username, quantity, total, status FROM orders ORDER BY order_id";
        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rows = statement.executeQuery()) {
            while (rows.next()) {
                result.add(new Order(rows.getInt("order_id"), rows.getInt("product_id"),
                    rows.getString("product_name"), rows.getString("consumer_username"),
                    rows.getString("seller_username"), rows.getInt("quantity"),
                    rows.getDouble("total"), rows.getString("status")));
            }
            return result;
        } catch (SQLException e) {
            throw new IllegalStateException("Could not load orders from the database.", e);
        }
    }

    public boolean saveOrder(Order order) {
        String updateStock = "UPDATE products SET quantity = quantity - ? "
            + "WHERE product_id = ? AND quantity >= ?";
        String insertOrder = "INSERT INTO orders "
            + "(product_id, product_name, consumer_username, seller_username, quantity, total, status) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection connection = DBConnection.getConnection()) {
            connection.setAutoCommit(false);
            try (PreparedStatement stockStatement = connection.prepareStatement(updateStock);
                 PreparedStatement orderStatement = connection.prepareStatement(insertOrder)) {
                stockStatement.setInt(1, order.getQuantity());
                stockStatement.setInt(2, order.getProductId());
                stockStatement.setInt(3, order.getQuantity());
                if (stockStatement.executeUpdate() != 1) {
                    connection.rollback();
                    return false;
                }

                orderStatement.setInt(1, order.getProductId());
                orderStatement.setString(2, order.getProductName());
                orderStatement.setString(3, order.getConsumerUsername());
                orderStatement.setString(4, order.getSellerUsername());
                orderStatement.setInt(5, order.getQuantity());
                orderStatement.setDouble(6, order.getTotal());
                orderStatement.setString(7, order.getStatus());
                orderStatement.executeUpdate();
                connection.commit();
                return true;
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new IllegalStateException("Could not save order to the database.", e);
        }
    }
}
