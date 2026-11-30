package model;

public class CarRecommendation {
    private final Car car;
    private final double matchPercentage;
    private final int rank;
    public CarRecommendation(Car car, double matchPercentage, int rank) {
        this.car = car;
        this.matchPercentage = matchPercentage;
        this.rank = rank;
    }
    public Car getCar() {
        return car;
    }
    public double getMatchPercentage() {
        return matchPercentage;
    }
    public int getRank() {
        return rank;
    }
}
