package landlord.service;

import landlord.model.Tenant;

import java.util.List;

public interface TenantService {
    Tenant createTenant(Tenant tenant);

    Tenant getTenantById(Long id);

    List<Tenant> getAllTenants();
    Tenant updateTenant(Long id, Tenant updatedTenant);
    void deleteTenant(Long id);
}
