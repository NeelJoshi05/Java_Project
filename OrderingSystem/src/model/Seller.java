package model;

public class Seller extends User {
    public Seller(String username, String password, String name) {
        super(username, password, name);
    }

    @Override
    public String getRole() { return "SELLER"; }
}
