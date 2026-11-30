<<<<<<< HEAD
package service;

import filter.CarFilter;
import model.Car;
import model.CarRecommendation;
import preference.UserPreferences;
import repository.CarRepository;
import scoring.RecommendationScorer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RecommendationEngine {
    private final CarRepository repository;
    private final CarFilter filter;
    private final RecommendationScorer scorer;
    public RecommendationEngine(CarRepository repository) {
        this(repository, new CarFilter(), new RecommendationScorer());
    }
    public RecommendationEngine(CarRepository repository, CarFilter filter, RecommendationScorer scorer) {
        this.repository = repository;
        this.filter = filter;
        this.scorer = scorer;
    }
    public List<CarRecommendation> recommend(UserPreferences prefs) {
        List<ScoredCar> scored = repository.findAll().stream()
                .filter(car -> filter.passes(car, prefs))
                .map(car -> new ScoredCar(car, scorer.score(car, prefs)))
                .sorted(Comparator.comparing(ScoredCar::matchPercentage).reversed())
                .toList();
        List<CarRecommendation> results = new ArrayList<>();
        for (int i = 0; i < scored.size(); i++) {
            ScoredCar entry = scored.get(i);
            results.add(new CarRecommendation(entry.car(), entry.matchPercentage(), i + 1));
        }
        return results;
    }
    private record ScoredCar(Car car, double matchPercentage) {}
}
=======
package service;

import filter.CarFilter;
import model.Car;
import model.CarRecommendation;
import preference.UserPreferences;
import repository.CarRepository;
import scoring.RecommendationScorer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RecommendationEngine {
    private final CarRepository repository;
    private final CarFilter filter;
    private final RecommendationScorer scorer;
    public RecommendationEngine(CarRepository repository) {
        this(repository, new CarFilter(), new RecommendationScorer());
    }
    public RecommendationEngine(CarRepository repository, CarFilter filter, RecommendationScorer scorer) {
        this.repository = repository;
        this.filter = filter;
        this.scorer = scorer;
    }
    public List<CarRecommendation> recommend(UserPreferences prefs) {
        List<ScoredCar> scored = repository.findAll().stream()
                .filter(car -> filter.passes(car, prefs))
                .map(car -> new ScoredCar(car, scorer.score(car, prefs)))
                .sorted(Comparator.comparing(ScoredCar::matchPercentage).reversed())
                .toList();
        List<CarRecommendation> results = new ArrayList<>();
        for (int i = 0; i < scored.size(); i++) {
            ScoredCar entry = scored.get(i);
            results.add(new CarRecommendation(entry.car(), entry.matchPercentage(), i + 1));
        }
        return results;
    }
    private record ScoredCar(Car car, double matchPercentage) {}
}
>>>>>>> 633bf677739c510a4736b9d6e98f54819d156d8a
