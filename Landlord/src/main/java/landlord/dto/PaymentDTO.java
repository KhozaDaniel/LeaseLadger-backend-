package landlord.dto;

import java.util.Date;

public class PaymentDTO {
    private Long id;
    private Double amount;
    private Date datePaid;
    private String month;
    private Long tenantId;

    public PaymentDTO() {}

    public PaymentDTO(Long id, Double amount, Date datePaid, String month, Long tenantId) {
        this.id = id;
        this.amount = amount;
        this.datePaid = datePaid;
        this.month = month;
        this.tenantId = tenantId;
    }

    public Long getId() { return id; }

    public void setId(Long id) { this.id = id; }

    public Double getAmount() { return amount; }

    public void setAmount(Double amount) { this.amount = amount; }

    public Date getDatePaid() { return datePaid; }

    public void setDatePaid(Date datePaid) { this.datePaid = datePaid; }

    public String getMonth() { return month; }

    public void setMonth(String month) { this.month = month; }

    public Long getTenantId() { return tenantId; }

    public void setTenantId(Long tenantId) { this.tenantId = tenantId; }
}
