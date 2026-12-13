package model;

public class Product {
    private int id;
    private String name;
    private double price;
    private int quantity;
    private String sellerUsername;

    public Product(int id, String name, double price, int quantity, String sellerUsername) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.sellerUsername = sellerUsername;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public String getSellerUsername() { return sellerUsername; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
