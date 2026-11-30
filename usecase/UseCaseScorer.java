<<<<<<< HEAD
package usecase;

import model.BodyStyle;
import model.Car;
import model.Drivetrain;
import model.Transmission;
import preference.VehicleUseCase;
import java.util.EnumSet;
import java.util.Set;
public class UseCaseScorer {
    public double score(Car car, VehicleUseCase useCase) {
        return switch (useCase) {
            case DAILY_DRIVING -> scoreDailyDriving(car);
            case PROJECT -> scoreProject(car);
            case RACE -> scoreRace(car);
            case TRACK -> scoreTrack(car);
            case SHOW_CAR -> scoreShowCar(car);
            case TOWING -> scoreTowing(car);
            case STORAGE -> scoreStorage(car);
            case HAULING -> scoreHauling(car);
        };
    }
    public double scoreForAllUseCases(Car car, VehicleUseCase primary, Set<VehicleUseCase> secondary) {
        double totalWeight = 1.0;
        double weightedSum = score(car, primary);
        if (secondary != null && !secondary.isEmpty()) {
            double secondaryWeight = 0.5;
            totalWeight += secondary.size() * secondaryWeight;
            for (VehicleUseCase useCase : secondary) {
                weightedSum += score(car, useCase) * secondaryWeight;
            }
        }
        return weightedSum / totalWeight;
    }
    private double scoreDailyDriving(Car car) {
        double reliability = car.getReliabilityScore();
        double mpg = scaleMpg(car.getMpgCombined(), 20, 50);
        double bodyStyle = bodyStyleScore(car.getBodyStyle(),
                EnumSet.of(BodyStyle.SEDAN, BodyStyle.HATCHBACK, BodyStyle.CROSSOVER), 70);
        return average(reliability, mpg, bodyStyle);
    }
    private double scoreProject(Car car) {
        double aftermarket = car.getAftermarketSupport();
        double rwdBonus = car.getDrivetrain() == Drivetrain.RWD ? 85 : 50;
        double bodyStyle = bodyStyleScore(car.getBodyStyle(),
                EnumSet.of(BodyStyle.COUPE, BodyStyle.CONVERTIBLE, BodyStyle.HATCHBACK), 75);
        return average(aftermarket, rwdBonus, bodyStyle);
    }
    private double scoreRace(Car car) {
        double hp = scaleHorsepower(car.getHorsepower(), 200, 600);
        double lightweight = bodyStyleScore(car.getBodyStyle(),
                EnumSet.of(BodyStyle.COUPE, BodyStyle.CONVERTIBLE), 80);
        double transmission = transmissionScore(car.getTransmission(),
                EnumSet.of(Transmission.MANUAL, Transmission.DCT), 90);
        return average(hp, lightweight, transmission);
    }
    private double scoreTrack(Car car) {
        double hp = scaleHorsepower(car.getHorsepower(), 250, 550);
        double handling = car.getDrivetrain() == Drivetrain.RWD ? 90 : 70;
        double transmission = transmissionScore(car.getTransmission(),
                EnumSet.of(Transmission.MANUAL, Transmission.DCT), 85);
        return average(hp, handling, transmission);
    }
    private double scoreShowCar(Car car) {
        double aftermarket = car.getAftermarketSupport();
        double bodyStyle = bodyStyleScore(car.getBodyStyle(),
                EnumSet.of(BodyStyle.COUPE, BodyStyle.CONVERTIBLE), 85);
        double uniqueness = car.isDiscontinuedMake() ? 75 : 55;
        return average(aftermarket, bodyStyle, uniqueness);
    }
    private double scoreTowing(Car car) {
        double cargo = scaleValue(car.getCargoCapacityLbs(), 3000, 12000);
        double bodyStyle = bodyStyleScore(car.getBodyStyle(),
                EnumSet.of(BodyStyle.TRUCK, BodyStyle.SUV), 90);
        double drivetrain = drivetrainScore(car.getDrivetrain(),
                EnumSet.of(Drivetrain.FOUR_WD, Drivetrain.AWD), 85);
        return average(cargo, bodyStyle, drivetrain);
    }
    private double scoreStorage(Car car) {
        double value = 100 - scaleValue(car.getUsedMarketValue().doubleValue(), 3000, 30000);
        double reliability = car.getReliabilityScore();
        return average(value, reliability, 60);
    }
    private double scoreHauling(Car car) {
        double cargo = scaleValue(car.getCargoCapacityLbs(), 2000, 8000);
        double seats = scaleValue(car.getSeatingCapacity(), 5, 15);
        double bodyStyle = bodyStyleScore(car.getBodyStyle(),
                EnumSet.of(BodyStyle.VAN, BodyStyle.MINIVAN, BodyStyle.TRUCK, BodyStyle.SUV), 85);
        return average(cargo, seats, bodyStyle);
    }
    private double bodyStyleScore(BodyStyle actual, Set<BodyStyle> preferred, double matchScore) {
        return preferred.contains(actual) ? matchScore : 40;
    }
    private double drivetrainScore(Drivetrain actual, Set<Drivetrain> preferred, double matchScore) {
        return preferred.contains(actual) ? matchScore : 45;
    }
    private double transmissionScore(Transmission actual, Set<Transmission> preferred, double matchScore) {
        return preferred.contains(actual) ? matchScore : 50;
    }
    private double scaleMpg(int mpg, int min, int max) {
        return clamp((mpg - min) * 100.0 / (max - min));
    }
    private double scaleHorsepower(int hp, int min, int max) {
        return clamp((hp - min) * 100.0 / (max - min));
    }
    private double scaleValue(double value, double min, double max) {
        return clamp((value - min) * 100.0 / (max - min));
    }
    private double average(double... values) {
        double sum = 0;
        for (double value : values) {
            sum += value;
        }
        return sum / values.length;
    }
    private double clamp(double value) {
        return Math.max(0, Math.min(100, value));
    }
}
=======
package usecase;

import model.BodyStyle;
import model.Car;
import model.Drivetrain;
import model.Transmission;
import preference.VehicleUseCase;
import java.util.EnumSet;
import java.util.Set;
public class UseCaseScorer {
    public double score(Car car, VehicleUseCase useCase) {
        return switch (useCase) {
            case DAILY_DRIVING -> scoreDailyDriving(car);
            case PROJECT -> scoreProject(car);
            case RACE -> scoreRace(car);
            case TRACK -> scoreTrack(car);
            case SHOW_CAR -> scoreShowCar(car);
            case TOWING -> scoreTowing(car);
            case STORAGE -> scoreStorage(car);
            case HAULING -> scoreHauling(car);
        };
    }
    public double scoreForAllUseCases(Car car, VehicleUseCase primary, Set<VehicleUseCase> secondary) {
        double totalWeight = 1.0;
        double weightedSum = score(car, primary);
        if (secondary != null && !secondary.isEmpty()) {
            double secondaryWeight = 0.5;
            totalWeight += secondary.size() * secondaryWeight;
            for (VehicleUseCase useCase : secondary) {
                weightedSum += score(car, useCase) * secondaryWeight;
            }
        }
        return weightedSum / totalWeight;
    }
    private double scoreDailyDriving(Car car) {
        double reliability = car.getReliabilityScore();
        double mpg = scaleMpg(car.getMpgCombined(), 20, 50);
        double bodyStyle = bodyStyleScore(car.getBodyStyle(),
                EnumSet.of(BodyStyle.SEDAN, BodyStyle.HATCHBACK, BodyStyle.CROSSOVER), 70);
        return average(reliability, mpg, bodyStyle);
    }
    private double scoreProject(Car car) {
        double aftermarket = car.getAftermarketSupport();
        double rwdBonus = car.getDrivetrain() == Drivetrain.RWD ? 85 : 50;
        double bodyStyle = bodyStyleScore(car.getBodyStyle(),
                EnumSet.of(BodyStyle.COUPE, BodyStyle.CONVERTIBLE, BodyStyle.HATCHBACK), 75);
        return average(aftermarket, rwdBonus, bodyStyle);
    }
    private double scoreRace(Car car) {
        double hp = scaleHorsepower(car.getHorsepower(), 200, 600);
        double lightweight = bodyStyleScore(car.getBodyStyle(),
                EnumSet.of(BodyStyle.COUPE, BodyStyle.CONVERTIBLE), 80);
        double transmission = transmissionScore(car.getTransmission(),
                EnumSet.of(Transmission.MANUAL, Transmission.DCT), 90);
        return average(hp, lightweight, transmission);
    }
    private double scoreTrack(Car car) {
        double hp = scaleHorsepower(car.getHorsepower(), 250, 550);
        double handling = car.getDrivetrain() == Drivetrain.RWD ? 90 : 70;
        double transmission = transmissionScore(car.getTransmission(),
                EnumSet.of(Transmission.MANUAL, Transmission.DCT), 85);
        return average(hp, handling, transmission);
    }
    private double scoreShowCar(Car car) {
        double aftermarket = car.getAftermarketSupport();
        double bodyStyle = bodyStyleScore(car.getBodyStyle(),
                EnumSet.of(BodyStyle.COUPE, BodyStyle.CONVERTIBLE), 85);
        double uniqueness = car.isDiscontinuedMake() ? 75 : 55;
        return average(aftermarket, bodyStyle, uniqueness);
    }
    private double scoreTowing(Car car) {
        double cargo = scaleValue(car.getCargoCapacityLbs(), 3000, 12000);
        double bodyStyle = bodyStyleScore(car.getBodyStyle(),
                EnumSet.of(BodyStyle.TRUCK, BodyStyle.SUV), 90);
        double drivetrain = drivetrainScore(car.getDrivetrain(),
                EnumSet.of(Drivetrain.FOUR_WD, Drivetrain.AWD), 85);
        return average(cargo, bodyStyle, drivetrain);
    }
    private double scoreStorage(Car car) {
        double value = 100 - scaleValue(car.getUsedMarketValue().doubleValue(), 3000, 30000);
        double reliability = car.getReliabilityScore();
        return average(value, reliability, 60);
    }
    private double scoreHauling(Car car) {
        double cargo = scaleValue(car.getCargoCapacityLbs(), 2000, 8000);
        double seats = scaleValue(car.getSeatingCapacity(), 5, 15);
        double bodyStyle = bodyStyleScore(car.getBodyStyle(),
                EnumSet.of(BodyStyle.VAN, BodyStyle.MINIVAN, BodyStyle.TRUCK, BodyStyle.SUV), 85);
        return average(cargo, seats, bodyStyle);
    }
    private double bodyStyleScore(BodyStyle actual, Set<BodyStyle> preferred, double matchScore) {
        return preferred.contains(actual) ? matchScore : 40;
    }
    private double drivetrainScore(Drivetrain actual, Set<Drivetrain> preferred, double matchScore) {
        return preferred.contains(actual) ? matchScore : 45;
    }
    private double transmissionScore(Transmission actual, Set<Transmission> preferred, double matchScore) {
        return preferred.contains(actual) ? matchScore : 50;
    }
    private double scaleMpg(int mpg, int min, int max) {
        return clamp((mpg - min) * 100.0 / (max - min));
    }
    private double scaleHorsepower(int hp, int min, int max) {
        return clamp((hp - min) * 100.0 / (max - min));
    }
    private double scaleValue(double value, double min, double max) {
        return clamp((value - min) * 100.0 / (max - min));
    }
    private double average(double... values) {
        double sum = 0;
        for (double value : values) {
            sum += value;
        }
        return sum / values.length;
    }
    private double clamp(double value) {
        return Math.max(0, Math.min(100, value));
    }
}
>>>>>>> 633bf677739c510a4736b9d6e98f54819d156d8a
