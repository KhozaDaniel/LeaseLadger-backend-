package landlord.service;

import landlord.exception.LandlordNotFoundException;
import landlord.model.Landlord;
import landlord.repository.LandlordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LandlordServiceImpl implements LandlordService {

    private final LandlordRepository landlordRepository;

    @Autowired
    public LandlordServiceImpl(LandlordRepository landlordRepository) {
        this.landlordRepository = landlordRepository;
    }

    @Override
    public Landlord createLandlord(Landlord landlord) {
        return landlordRepository.save(landlord);
    }

    @Override
    public Landlord getLandlordById(Long id) {
        return landlordRepository.findById(id)
                .orElseThrow(() -> new LandlordNotFoundException("Landlord not found with id: " + id));
    }

    @Override
    public List<Landlord> getAllLandlords() {
        return landlordRepository.findAll();
    }

    @Override
    public Landlord updateLandlord(Long id, Landlord updatedLandlord) {
        Landlord landlord = getLandlordById(id);
        landlord.setName(updatedLandlord.getName());
        landlord.setEmail(updatedLandlord.getEmail());
        return landlordRepository.save(landlord);
    }

    @Override
    public void deleteLandlord(Long id) {
        landlordRepository.deleteById(id);
    }

    @Override
    public Landlord registerLandlord(Landlord landlord) {
        if (landlordRepository.existsByEmail(landlord.getEmail())) {
            throw new IllegalArgumentException("Email already registered!");
        }
        return landlordRepository.save(landlord);
    }

    @Override
    public Landlord loginLandlord(String email, String password) {
        return landlordRepository.findByEmail(email)
                .filter(l -> String.valueOf(l.getPassword()).equals(password)) // match plain-text for now
                .orElseThrow(() -> new LandlordNotFoundException("Invalid email or password"));
    }

}
