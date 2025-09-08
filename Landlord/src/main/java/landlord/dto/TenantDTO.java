package landlord.dto;

public class TenantDTO {
    private Long id;
    private String name;
    private String contactInfo;
    private Long landlordId;

    public TenantDTO() {}

    public TenantDTO(Long id, String name, String contactInfo, Long landlordId) {
        this.id = id;
        this.name = name;
        this.contactInfo = contactInfo;
        this.landlordId = landlordId;
    }

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getContactInfo() { return contactInfo; }

    public void setContactInfo(String contactInfo) { this.contactInfo = contactInfo; }

    public Long getLandlordId() { return landlordId; }

    public void setLandlordId(Long landlordId) { this.landlordId = landlordId; }
}
