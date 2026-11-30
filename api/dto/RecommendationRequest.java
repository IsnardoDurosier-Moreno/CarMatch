<<<<<<< HEAD
package api.dto;

import model.BodyStyle;
import model.Drivetrain;
import model.Transmission;
import model.VehicleCondition;
import preference.VehicleUseCase;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Set;

public class RecommendationRequest {
    @NotNull
    @DecimalMin("0")
    private BigDecimal budgetMin;
    @NotNull
    @DecimalMin("0")
    private BigDecimal budgetMax;
    private Set<BodyStyle> vehicleTypes;
    private Integer minHorsepower;
    private Integer maxHorsepower;
    private Integer minMpg;
    private int minPassengers = 2;
    @NotNull
    private VehicleCondition condition = VehicleCondition.EITHER;
    private Set<Drivetrain> preferredDrivetrains;
    private Set<Transmission> preferredTransmissions;
    @NotNull
    private VehicleUseCase primaryUseCase;
    private Set<VehicleUseCase> secondaryUseCases;
    public BigDecimal getBudgetMin() {
        return budgetMin;
    }
    public void setBudgetMin(BigDecimal budgetMin) {
        this.budgetMin = budgetMin;
    }
    public BigDecimal getBudgetMax() {
        return budgetMax;
    }
    public void setBudgetMax(BigDecimal budgetMax) {
        this.budgetMax = budgetMax;
    }
    public Set<BodyStyle> getVehicleTypes() {
        return vehicleTypes;
    }
    public void setVehicleTypes(Set<BodyStyle> vehicleTypes) {
        this.vehicleTypes = vehicleTypes;
    }
    public Integer getMinHorsepower() {
        return minHorsepower;
    }
    public void setMinHorsepower(Integer minHorsepower) {
        this.minHorsepower = minHorsepower;
    }
    public Integer getMaxHorsepower() {
        return maxHorsepower;
    }
    public void setMaxHorsepower(Integer maxHorsepower) {
        this.maxHorsepower = maxHorsepower;
    }
    public Integer getMinMpg() {
        return minMpg;
    }
    public void setMinMpg(Integer minMpg) {
        this.minMpg = minMpg;
    }
    public int getMinPassengers() {
        return minPassengers;
    }
    public void setMinPassengers(int minPassengers) {
        this.minPassengers = minPassengers;
    }
    public VehicleCondition getCondition() {
        return condition;
    }
    public void setCondition(VehicleCondition condition) {
        this.condition = condition;
    }
    public Set<Drivetrain> getPreferredDrivetrains() {
        return preferredDrivetrains;
    }
    public void setPreferredDrivetrains(Set<Drivetrain> preferredDrivetrains) {
        this.preferredDrivetrains = preferredDrivetrains;
    }
    public Set<Transmission> getPreferredTransmissions() {
        return preferredTransmissions;
    }
    public void setPreferredTransmissions(Set<Transmission> preferredTransmissions) {
        this.preferredTransmissions = preferredTransmissions;
    }
    public VehicleUseCase getPrimaryUseCase() {
        return primaryUseCase;
    }
    public void setPrimaryUseCase(VehicleUseCase primaryUseCase) {
        this.primaryUseCase = primaryUseCase;
    }
    public Set<VehicleUseCase> getSecondaryUseCases() {
        return secondaryUseCases;
    }
    public void setSecondaryUseCases(Set<VehicleUseCase> secondaryUseCases) {
        this.secondaryUseCases = secondaryUseCases;
    }
}
=======
package api.dto;

public class RecommendationRequest {
    
}
>>>>>>> 633bf677739c510a4736b9d6e98f54819d156d8a
