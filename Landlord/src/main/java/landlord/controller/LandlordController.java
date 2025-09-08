package landlord.controller;

import landlord.model.Landlord;
import landlord.service.LandlordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/landlords")
public class LandlordController {

    @Autowired
    private LandlordService landlordService;

    @PostMapping
    public ResponseEntity<Landlord> createLandlord(@RequestBody Landlord landlord) {
        return ResponseEntity.ok(landlordService.createLandlord(landlord));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Landlord> getLandlordById(@PathVariable Long id) {
        return ResponseEntity.ok(landlordService.getLandlordById(id));
    }

    @GetMapping
    public ResponseEntity<List<Landlord>> getAllLandlords() {
        return ResponseEntity.ok(landlordService.getAllLandlords());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Landlord> updateLandlord(@PathVariable Long id, @RequestBody Landlord updatedLandlord) {
        return ResponseEntity.ok(landlordService.updateLandlord(id, updatedLandlord));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLandlord(@PathVariable Long id) {
        landlordService.deleteLandlord(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/register")
    public ResponseEntity<Landlord> register(@RequestBody Landlord landlord) {
        return ResponseEntity.ok(landlordService.registerLandlord(landlord));
    }

    @PostMapping("/login")
    public ResponseEntity<Landlord> login(@RequestParam String email, @RequestParam String password) {
        return ResponseEntity.ok(landlordService.loginLandlord(email, password));
    }
}
