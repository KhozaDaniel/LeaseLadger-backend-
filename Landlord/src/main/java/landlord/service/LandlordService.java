package landlord.service;

import landlord.model.Landlord;

import java.util.List;

public interface LandlordService {
    Landlord createLandlord(Landlord landlord);
    Landlord getLandlordById(Long id);
    List<Landlord> getAllLandlords();
    Landlord updateLandlord(Long id, Landlord updatedLandlord);
    void deleteLandlord(Long id);

    Landlord registerLandlord(Landlord landlord);
    Landlord loginLandlord(String email, String password);
}
