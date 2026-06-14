import java.sql.Date;

public class Item {
    private int id;
    private String name;
    private String category;
    private String description;
    private String status; // "LOST" or "FOUND"
    private Date dateReported;
    private String location;
    private String reportedBy;
    private String contactInfo;

    public Item(int id, String name, String category, String description, String status, Date dateReported, String location, String reportedBy, String contactInfo) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.description = description;
        this.status = status;
        this.dateReported = dateReported;
        this.location = location;
        this.reportedBy = reportedBy;
        this.contactInfo = contactInfo;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public Date getDateReported() { return dateReported; }
    public String getLocation() { return location; }
    public String getReportedBy() { return reportedBy; }
    public String getContactInfo() { return contactInfo; }
}
