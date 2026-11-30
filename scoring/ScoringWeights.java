<<<<<<< HEAD
package scoring;

public class ScoringWeights {
    private final double budgetFit;
    private final double fuelEconomy;
    private final double performance;
    private final double drivetrainTransmission;
    private final double useCaseSuitability;
    private final double reliability;
    private final double aftermarketSupport;

    public ScoringWeights(
            double budgetFit,
            double fuelEconomy,
            double performance,
            double drivetrainTransmission,
            double useCaseSuitability,
            double reliability,
            double aftermarketSupport) {
        this.budgetFit = budgetFit;
        this.fuelEconomy = fuelEconomy;
        this.performance = performance;
        this.drivetrainTransmission = drivetrainTransmission;
        this.useCaseSuitability = useCaseSuitability;
        this.reliability = reliability;
        this.aftermarketSupport = aftermarketSupport;
    }
    
    public static ScoringWeights defaults() {
        return new ScoringWeights(0.20, 0.15, 0.15, 0.10, 0.25, 0.10, 0.05);
    }
    public double getBudgetFit() {
        return budgetFit;
    }
    public double getFuelEconomy() {
        return fuelEconomy;
    }
    public double getPerformance() {
        return performance;
    }
    public double getDrivetrainTransmission() {
        return drivetrainTransmission;
    }
    public double getUseCaseSuitability() {
        return useCaseSuitability;
    }
    public double getReliability() {
        return reliability;
    }
    public double getAftermarketSupport() {
        return aftermarketSupport;
    }
}
=======
package scoring;

public class ScoringWeights {
    private final double budgetFit;
    private final double fuelEconomy;
    private final double performance;
    private final double drivetrainTransmission;
    private final double useCaseSuitability;
    private final double reliability;
    private final double aftermarketSupport;

    public ScoringWeights(
            double budgetFit,
            double fuelEconomy,
            double performance,
            double drivetrainTransmission,
            double useCaseSuitability,
            double reliability,
            double aftermarketSupport) {
        this.budgetFit = budgetFit;
        this.fuelEconomy = fuelEconomy;
        this.performance = performance;
        this.drivetrainTransmission = drivetrainTransmission;
        this.useCaseSuitability = useCaseSuitability;
        this.reliability = reliability;
        this.aftermarketSupport = aftermarketSupport;
    }
    
    public static ScoringWeights defaults() {
        return new ScoringWeights(0.20, 0.15, 0.15, 0.10, 0.25, 0.10, 0.05);
    }
    public double getBudgetFit() {
        return budgetFit;
    }
    public double getFuelEconomy() {
        return fuelEconomy;
    }
    public double getPerformance() {
        return performance;
    }
    public double getDrivetrainTransmission() {
        return drivetrainTransmission;
    }
    public double getUseCaseSuitability() {
        return useCaseSuitability;
    }
    public double getReliability() {
        return reliability;
    }
    public double getAftermarketSupport() {
        return aftermarketSupport;
    }
}
>>>>>>> 633bf677739c510a4736b9d6e98f54819d156d8a
