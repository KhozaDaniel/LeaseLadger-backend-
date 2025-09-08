package landlord.model;

import jakarta.persistence.*;

import java.util.Date;

@Entity
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Double amount;

    @Temporal(TemporalType.DATE)
    private Date datePaid;
    private String month;

    @ManyToOne
    @JoinColumn(name = "tenant_id")
    private landlord.model.Tenant tenant;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Date getDatePaid() {
        return datePaid;
    }

    public void setDatePaid(Date datePaid) {
        this.datePaid = datePaid;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public landlord.model.Tenant getTenant() {
        return tenant;
    }

    public void setTenant(landlord.model.Tenant tenant) {
        this.tenant = tenant;
    }
}

