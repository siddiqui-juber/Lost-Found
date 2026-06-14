public class User {
    private int id;
    private String username;
    private String fullName;
    private String contact;

    public User(int id, String username, String fullName, String contact) {
        this.id = id;
        this.username = username;
        this.fullName = fullName;
        this.contact = contact;
    }

    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getFullName() { return fullName; }
    public String getContact() { return contact; }
}
