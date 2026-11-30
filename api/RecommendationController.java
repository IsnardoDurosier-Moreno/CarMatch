<<<<<<< HEAD
package api;

import api.dto.RecommendationRequest;
import api.dto.RecommendationResponse;
import model.Car;
import model.CarRecommendation;
import preference.UserPreferences;
import repository.CarRepository;
import service.RecommendationEngine;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
@RestController
@RequestMapping("/api")
public class RecommendationController {
    private final RecommendationEngine engine;
    private final CarRepository repository;
    public RecommendationController(RecommendationEngine engine, CarRepository repository) {
        this.engine = engine;
        this.repository = repository;
    }
    @PostMapping("/recommendations")
    public ResponseEntity<RecommendationResponse> recommend(@Valid @RequestBody RecommendationRequest request) {
        UserPreferences prefs = toUserPreferences(request);
        List<CarRecommendation> results = engine.recommend(prefs);
        return ResponseEntity.ok(RecommendationResponse.from(results));
    }
    @GetMapping("/cars/{id}")
    public ResponseEntity<RecommendationResponse.CarDto> getCar(@PathVariable String id) {
        return repository.findById(id)
                .map(car -> ResponseEntity.ok(RecommendationResponse.CarDto.from(car)))
                .orElse(ResponseEntity.notFound().build());
    }
    private UserPreferences toUserPreferences(RecommendationRequest request) {
        return UserPreferences.builder()
                .budgetMin(request.getBudgetMin())
                .budgetMax(request.getBudgetMax())
                .vehicleTypes(request.getVehicleTypes())
                .minHorsepower(request.getMinHorsepower())
                .maxHorsepower(request.getMaxHorsepower())
                .minMpg(request.getMinMpg())
                .minPassengers(request.getMinPassengers())
                .condition(request.getCondition())
                .preferredDrivetrains(request.getPreferredDrivetrains())
                .preferredTransmissions(request.getPreferredTransmissions())
                .primaryUseCase(request.getPrimaryUseCase())
                .secondaryUseCases(request.getSecondaryUseCases())
                .build();
    }
}
=======
package api;

public class RecommendationController {
    
}
>>>>>>> 633bf677739c510a4736b9d6e98f54819d156d8a
