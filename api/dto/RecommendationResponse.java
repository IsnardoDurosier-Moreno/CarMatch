<<<<<<< HEAD
package api.dto;

import model.BodyStyle;
import model.Car;
import model.CarRecommendation;
import model.Drivetrain;
import model.Transmission;
import java.math.BigDecimal;
import java.util.List;

public class RecommendationResponse {
    private final List<RecommendationItem> recommendations;
    public RecommendationResponse(List<RecommendationItem> recommendations) {
        this.recommendations = recommendations;
    }
    public List<RecommendationItem> getRecommendations() {
        return recommendations;
    }
    public static RecommendationResponse from(List<CarRecommendation> recommendations) {
        List<RecommendationItem> items = recommendations.stream()
                .map(RecommendationItem::from)
                .toList();
        return new RecommendationResponse(items);
    }
    public static class RecommendationItem {
        private final int rank;
        private final double matchPercentage;
        private final CarDto car;
        public RecommendationItem(int rank, double matchPercentage, CarDto car) {
            this.rank = rank;
            this.matchPercentage = matchPercentage;
            this.car = car;
        }
        public int getRank() {
            return rank;
        }
        public double getMatchPercentage() {
            return matchPercentage;
        }
        public CarDto getCar() {
            return car;
        }
        static RecommendationItem from(CarRecommendation rec) {
            return new RecommendationItem(rec.getRank(), rec.getMatchPercentage(), CarDto.from(rec.getCar()));
        }
    }
    public static class CarDto {
        private final String id;
        private final String make;
        private final String model;
        private final int year;
        private final BodyStyle bodyStyle;
        private final BigDecimal msrp;
        private final BigDecimal usedMarketValue;
        private final int horsepower;
        private final int mpgCombined;
        private final int reliabilityScore;
        private final Drivetrain drivetrain;
        private final int engineCylinders;
        private final Transmission transmission;
        private final int aftermarketSupport;
        public CarDto(
                String id, String make, String model, int year, BodyStyle bodyStyle,
                BigDecimal msrp, BigDecimal usedMarketValue, int horsepower, int mpgCombined,
                int reliabilityScore, Drivetrain drivetrain, int engineCylinders,
                Transmission transmission, int aftermarketSupport) {
            this.id = id;
            this.make = make;
            this.model = model;
            this.year = year;
            this.bodyStyle = bodyStyle;
            this.msrp = msrp;
            this.usedMarketValue = usedMarketValue;
            this.horsepower = horsepower;
            this.mpgCombined = mpgCombined;
            this.reliabilityScore = reliabilityScore;
            this.drivetrain = drivetrain;
            this.engineCylinders = engineCylinders;
            this.transmission = transmission;
            this.aftermarketSupport = aftermarketSupport;
        }
        public String getId() { return id; }
        public String getMake() { return make; }
        public String getModel() { return model; }
        public int getYear() { return year; }
        public BodyStyle getBodyStyle() { return bodyStyle; }
        public BigDecimal getMsrp() { return msrp; }
        public BigDecimal getUsedMarketValue() { return usedMarketValue; }
        public int getHorsepower() { return horsepower; }
        public int getMpgCombined() { return mpgCombined; }
        public int getReliabilityScore() { return reliabilityScore; }
        public Drivetrain getDrivetrain() { return drivetrain; }
        public int getEngineCylinders() { return engineCylinders; }
        public Transmission getTransmission() { return transmission; }
        public int getAftermarketSupport() { return aftermarketSupport; }
        static CarDto from(Car car) {
            return new CarDto(
                    car.getId(), car.getMake(), car.getModel(), car.getYear(), car.getBodyStyle(),
                    car.getMsrp(), car.getUsedMarketValue(), car.getHorsepower(), car.getMpgCombined(),
                    car.getReliabilityScore(), car.getDrivetrain(), car.getEngineCylinders(),
                    car.getTransmission(), car.getAftermarketSupport());
        }
    }
}
=======
package api.dto;

public class RecommendationResponse {
    
}
>>>>>>> 633bf677739c510a4736b9d6e98f54819d156d8a
