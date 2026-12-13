package model;

public class Consumer extends User {
    public Consumer(String username, String password, String name) {
        super(username, password, name);
    }

    @Override
    public String getRole() { return "CONSUMER"; }
}
