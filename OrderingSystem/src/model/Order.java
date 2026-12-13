package model;

public class Order {
    private int id;
    private int productId;
    private String productName;
    private String consumerUsername;
    private String sellerUsername;
    private int quantity;
    private double total;
    private String status;

    public Order(int id, int productId, String productName, String consumerUsername,
                 String sellerUsername, int quantity, double total, String status) {
        this.id = id;
        this.productId = productId;
        this.productName = productName;
        this.consumerUsername = consumerUsername;
        this.sellerUsername = sellerUsername;
        this.quantity = quantity;
        this.total = total;
        this.status = status;
    }

    public int getId() { return id; }
    public int getProductId() { return productId; }
    public String getProductName() { return productName; }
    public String getConsumerUsername() { return consumerUsername; }
    public String getSellerUsername() { return sellerUsername; }
    public int getQuantity() { return quantity; }
    public double getTotal() { return total; }
    public String getStatus() { return status; }
}
