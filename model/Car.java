<<<<<<< HEAD
package model;

import java.math.BigDecimal;
import java.util.Objects;
public class Car {
    private final String id;
    private final String make;
    private final String model;
    private final int year;
    private final BodyStyle bodyStyle;
    private final BigDecimal msrp;
    private final BigDecimal usedMarketValue;
    private final int horsepower;
    private final int mpgCity;
    private final int mpgHighway;
    private final int reliabilityScore;
    private final Drivetrain drivetrain;
    private final int engineCylinders;
    private final Transmission transmission;
    private final int aftermarketSupport;
    private final boolean discontinuedMake;
    private final int cargoCapacityLbs;
    private final int seatingCapacity;
    public Car(
            String id,
            String make,
            String model,
            int year,
            BodyStyle bodyStyle,
            BigDecimal msrp,
            BigDecimal usedMarketValue,
            int horsepower,
            int mpgCity,
            int mpgHighway,
            int reliabilityScore,
            Drivetrain drivetrain,
            int engineCylinders,
            Transmission transmission,
            int aftermarketSupport,
            boolean discontinuedMake,
            int cargoCapacityLbs,
            int seatingCapacity) {
        this.id = id;
        this.make = make;
        this.model = model;
        this.year = year;
        this.bodyStyle = bodyStyle;
        this.msrp = msrp;
        this.usedMarketValue = usedMarketValue;
        this.horsepower = horsepower;
        this.mpgCity = mpgCity;
        this.mpgHighway = mpgHighway;
        this.reliabilityScore = reliabilityScore;
        this.drivetrain = drivetrain;
        this.engineCylinders = engineCylinders;
        this.transmission = transmission;
        this.aftermarketSupport = aftermarketSupport;
        this.discontinuedMake = discontinuedMake;
        this.cargoCapacityLbs = cargoCapacityLbs;
        this.seatingCapacity = seatingCapacity;
    }
    public String getId() {
        return id;
    }
    public String getMake() {
        return make;
    }
    public String getModel() {
        return model;
    }
    public int getYear() {
        return year;
    }
    public BodyStyle getBodyStyle() {
        return bodyStyle;
    }
    public BigDecimal getMsrp() {
        return msrp;
    }
    public BigDecimal getUsedMarketValue() {
        return usedMarketValue;
    }
    public int getHorsepower() {
        return horsepower;
    }
    public int getMpgCity() {
        return mpgCity;
    }
    public int getMpgHighway() {
        return mpgHighway;
    }
    public int getMpgCombined() {
        return (mpgCity + mpgHighway) / 2;
    }
    public int getReliabilityScore() {
        return reliabilityScore;
    }
    public Drivetrain getDrivetrain() {
        return drivetrain;
    }
    public int getEngineCylinders() {
        return engineCylinders;
    }
    public Transmission getTransmission() {
        return transmission;
    }
    public int getAftermarketSupport() {
        return aftermarketSupport;
    }
    public boolean isDiscontinuedMake() {
        return discontinuedMake;
    }
    public int getCargoCapacityLbs() {
        return cargoCapacityLbs;
    }
    public int getSeatingCapacity() {
        return seatingCapacity;
    }
    public boolean isNewModelYear() {
        return year >= 2024;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Car car = (Car) o;
        return Objects.equals(id, car.id);
    }
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    @Override
    public String toString() {
        return year + " " + make + " " + model;
    }
=======
package model;

import java.math.BigDecimal;
import java.util.Objects;
public class Car {
    private final String id;
    private final String make;
    private final String model;
    private final int year;
    private final BodyStyle bodyStyle;
    private final BigDecimal msrp;
    private final BigDecimal usedMarketValue;
    private final int horsepower;
    private final int mpgCity;
    private final int mpgHighway;
    private final int reliabilityScore;
    private final Drivetrain drivetrain;
    private final int engineCylinders;
    private final Transmission transmission;
    private final int aftermarketSupport;
    private final boolean discontinuedMake;
    private final int cargoCapacityLbs;
    private final int seatingCapacity;
    public Car(
            String id,
            String make,
            String model,
            int year,
            BodyStyle bodyStyle,
            BigDecimal msrp,
            BigDecimal usedMarketValue,
            int horsepower,
            int mpgCity,
            int mpgHighway,
            int reliabilityScore,
            Drivetrain drivetrain,
            int engineCylinders,
            Transmission transmission,
            int aftermarketSupport,
            boolean discontinuedMake,
            int cargoCapacityLbs,
            int seatingCapacity) {
        this.id = id;
        this.make = make;
        this.model = model;
        this.year = year;
        this.bodyStyle = bodyStyle;
        this.msrp = msrp;
        this.usedMarketValue = usedMarketValue;
        this.horsepower = horsepower;
        this.mpgCity = mpgCity;
        this.mpgHighway = mpgHighway;
        this.reliabilityScore = reliabilityScore;
        this.drivetrain = drivetrain;
        this.engineCylinders = engineCylinders;
        this.transmission = transmission;
        this.aftermarketSupport = aftermarketSupport;
        this.discontinuedMake = discontinuedMake;
        this.cargoCapacityLbs = cargoCapacityLbs;
        this.seatingCapacity = seatingCapacity;
    }
    public String getId() {
        return id;
    }
    public String getMake() {
        return make;
    }
    public String getModel() {
        return model;
    }
    public int getYear() {
        return year;
    }
    public BodyStyle getBodyStyle() {
        return bodyStyle;
    }
    public BigDecimal getMsrp() {
        return msrp;
    }
    public BigDecimal getUsedMarketValue() {
        return usedMarketValue;
    }
    public int getHorsepower() {
        return horsepower;
    }
    public int getMpgCity() {
        return mpgCity;
    }
    public int getMpgHighway() {
        return mpgHighway;
    }
    public int getMpgCombined() {
        return (mpgCity + mpgHighway) / 2;
    }
    public int getReliabilityScore() {
        return reliabilityScore;
    }
    public Drivetrain getDrivetrain() {
        return drivetrain;
    }
    public int getEngineCylinders() {
        return engineCylinders;
    }
    public Transmission getTransmission() {
        return transmission;
    }
    public int getAftermarketSupport() {
        return aftermarketSupport;
    }
    public boolean isDiscontinuedMake() {
        return discontinuedMake;
    }
    public int getCargoCapacityLbs() {
        return cargoCapacityLbs;
    }
    public int getSeatingCapacity() {
        return seatingCapacity;
    }
    public boolean isNewModelYear() {
        return year >= 2024;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Car car = (Car) o;
        return Objects.equals(id, car.id);
    }
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    @Override
    public String toString() {
        return year + " " + make + " " + model;
    }
>>>>>>> 633bf677739c510a4736b9d6e98f54819d156d8a
}