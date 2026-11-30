<<<<<<< HEAD
package preferences;

import model.BodyStyle;
import model.Drivetrain;
import model.Transmission;
import model.VehicleCondition;
import preferences.VehicleUseCase;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
public class UserPreferences {
    private final Set<BodyStyle> vehicleTypes;
    private final Integer minHorsepower;
    private final Integer maxHorsepower;
    private final Integer minMpg;
    private final int minPassengers;
    private final VehicleCondition condition;
    private final Set<Drivetrain> preferredDrivetrains;
    private final Set<Transmission> preferredTransmissions;
    private final VehicleUseCase primaryUseCase;
    private final Set<VehicleUseCase> secondaryUseCases;
    private final BigDecimal budgetMin;
    private final BigDecimal budgetMax;    
    private UserPreferences(Builder builder) {
        this.budgetMin = builder.budgetMin;
        this.budgetMax = builder.budgetMax;
        this.vehicleTypes = builder.vehicleTypes == null
                ? Collections.emptySet()
                : Collections.unmodifiableSet(new HashSet<>(builder.vehicleTypes));
        this.minHorsepower = builder.minHorsepower;
        this.maxHorsepower = builder.maxHorsepower;
        this.minMpg = builder.minMpg;
        this.minPassengers = builder.minPassengers;
        this.condition = builder.condition;
        this.preferredDrivetrains = builder.preferredDrivetrains == null
                ? Collections.emptySet()
                : Collections.unmodifiableSet(new HashSet<>(builder.preferredDrivetrains));
        this.preferredTransmissions = builder.preferredTransmissions == null
                ? Collections.emptySet()
                : Collections.unmodifiableSet(new HashSet<>(builder.preferredTransmissions));
        this.primaryUseCase = builder.primaryUseCase;
        this.secondaryUseCases = builder.secondaryUseCases == null
                ? Collections.emptySet()
                : Collections.unmodifiableSet(new HashSet<>(builder.secondaryUseCases));
    }
    public BigDecimal getBudgetMin() {
        return budgetMin;
    }
    public BigDecimal getBudgetMax() {
        return budgetMax;
    }
    public Set<BodyStyle> getVehicleTypes() {
        return vehicleTypes;
    }
    public Integer getMinHorsepower() {
        return minHorsepower;
    }
    public Integer getMaxHorsepower() {
        return maxHorsepower;
    }
    public Integer getMinMpg() {
        return minMpg;
    }
    public int getMinPassengers() {
        return minPassengers;
    }
    public VehicleCondition getCondition() {
        return condition;
    }
    public Set<Drivetrain> getPreferredDrivetrains() {
        return preferredDrivetrains;
    }
    public Set<Transmission> getPreferredTransmissions() {
        return preferredTransmissions;
    }
    public VehicleUseCase getPrimaryUseCase() {
        return primaryUseCase;
    }
    public Set<VehicleUseCase> getSecondaryUseCases() {
        return secondaryUseCases;
    }
    public static Builder builder() {
        return new Builder();
    }
    public static class Builder {
        private BigDecimal budgetMin;
        private BigDecimal budgetMax;
        private Set<BodyStyle> vehicleTypes;
        private Integer minHorsepower;
        private Integer maxHorsepower;
        private Integer minMpg;
        private int minPassengers = 2;
        private VehicleCondition condition = VehicleCondition.EITHER;
        private Set<Drivetrain> preferredDrivetrains;
        private Set<Transmission> preferredTransmissions;
        private VehicleUseCase primaryUseCase;
        private Set<VehicleUseCase> secondaryUseCases;
        public Builder budgetMin(BigDecimal budgetMin) {
            this.budgetMin = budgetMin;
            return this;
        }
        public Builder budgetMax(BigDecimal budgetMax) {
            this.budgetMax = budgetMax;
            return this;
        }
        public Builder vehicleTypes(Set<BodyStyle> vehicleTypes) {
            this.vehicleTypes = vehicleTypes;
            return this;
        }
        public Builder minHorsepower(Integer minHorsepower) {
            this.minHorsepower = minHorsepower;
            return this;
        }
        public Builder maxHorsepower(Integer maxHorsepower) {
            this.maxHorsepower = maxHorsepower;
            return this;
        }
        public Builder minMpg(Integer minMpg) {
            this.minMpg = minMpg;
            return this;
        }
        public Builder minPassengers(int minPassengers) {
            this.minPassengers = minPassengers;
            return this;
        }
        public Builder condition(VehicleCondition condition) {
            this.condition = condition;
            return this;
        }
        public Builder preferredDrivetrains(Set<Drivetrain> preferredDrivetrains) {
            this.preferredDrivetrains = preferredDrivetrains;
            return this;
        }
        public Builder preferredTransmissions(Set<Transmission> preferredTransmissions) {
            this.preferredTransmissions = preferredTransmissions;
            return this;
        }
        public Builder primaryUseCase(VehicleUseCase primaryUseCase) {
            this.primaryUseCase = primaryUseCase;
            return this;
        }
        public Builder secondaryUseCases(Set<VehicleUseCase> secondaryUseCases) {
            this.secondaryUseCases = secondaryUseCases;
            return this;
        }
        public UserPreferences build() {
            if (budgetMin == null || budgetMax == null) {
                throw new IllegalStateException("Budget min and max are required");
            }
            if (primaryUseCase == null) {
                throw new IllegalStateException("Primary use case is required");
            }
            return new UserPreferences(this);
        }
    }
=======
package preferences;

import model.BodyStyle;
import model.Drivetrain;
import model.Transmission;
import model.VehicleCondition;
import preferences.VehicleUseCase;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
public class UserPreferences {
    private final Set<BodyStyle> vehicleTypes;
    private final Integer minHorsepower;
    private final Integer maxHorsepower;
    private final Integer minMpg;
    private final int minPassengers;
    private final VehicleCondition condition;
    private final Set<Drivetrain> preferredDrivetrains;
    private final Set<Transmission> preferredTransmissions;
    private final VehicleUseCase primaryUseCase;
    private final Set<VehicleUseCase> secondaryUseCases;
    private final BigDecimal budgetMin;
    private final BigDecimal budgetMax;    
    private UserPreferences(Builder builder) {
        this.budgetMin = builder.budgetMin;
        this.budgetMax = builder.budgetMax;
        this.vehicleTypes = builder.vehicleTypes == null
                ? Collections.emptySet()
                : Collections.unmodifiableSet(new HashSet<>(builder.vehicleTypes));
        this.minHorsepower = builder.minHorsepower;
        this.maxHorsepower = builder.maxHorsepower;
        this.minMpg = builder.minMpg;
        this.minPassengers = builder.minPassengers;
        this.condition = builder.condition;
        this.preferredDrivetrains = builder.preferredDrivetrains == null
                ? Collections.emptySet()
                : Collections.unmodifiableSet(new HashSet<>(builder.preferredDrivetrains));
        this.preferredTransmissions = builder.preferredTransmissions == null
                ? Collections.emptySet()
                : Collections.unmodifiableSet(new HashSet<>(builder.preferredTransmissions));
        this.primaryUseCase = builder.primaryUseCase;
        this.secondaryUseCases = builder.secondaryUseCases == null
                ? Collections.emptySet()
                : Collections.unmodifiableSet(new HashSet<>(builder.secondaryUseCases));
    }
    public BigDecimal getBudgetMin() {
        return budgetMin;
    }
    public BigDecimal getBudgetMax() {
        return budgetMax;
    }
    public Set<BodyStyle> getVehicleTypes() {
        return vehicleTypes;
    }
    public Integer getMinHorsepower() {
        return minHorsepower;
    }
    public Integer getMaxHorsepower() {
        return maxHorsepower;
    }
    public Integer getMinMpg() {
        return minMpg;
    }
    public int getMinPassengers() {
        return minPassengers;
    }
    public VehicleCondition getCondition() {
        return condition;
    }
    public Set<Drivetrain> getPreferredDrivetrains() {
        return preferredDrivetrains;
    }
    public Set<Transmission> getPreferredTransmissions() {
        return preferredTransmissions;
    }
    public VehicleUseCase getPrimaryUseCase() {
        return primaryUseCase;
    }
    public Set<VehicleUseCase> getSecondaryUseCases() {
        return secondaryUseCases;
    }
    public static Builder builder() {
        return new Builder();
    }
    public static class Builder {
        private BigDecimal budgetMin;
        private BigDecimal budgetMax;
        private Set<BodyStyle> vehicleTypes;
        private Integer minHorsepower;
        private Integer maxHorsepower;
        private Integer minMpg;
        private int minPassengers = 2;
        private VehicleCondition condition = VehicleCondition.EITHER;
        private Set<Drivetrain> preferredDrivetrains;
        private Set<Transmission> preferredTransmissions;
        private VehicleUseCase primaryUseCase;
        private Set<VehicleUseCase> secondaryUseCases;
        public Builder budgetMin(BigDecimal budgetMin) {
            this.budgetMin = budgetMin;
            return this;
        }
        public Builder budgetMax(BigDecimal budgetMax) {
            this.budgetMax = budgetMax;
            return this;
        }
        public Builder vehicleTypes(Set<BodyStyle> vehicleTypes) {
            this.vehicleTypes = vehicleTypes;
            return this;
        }
        public Builder minHorsepower(Integer minHorsepower) {
            this.minHorsepower = minHorsepower;
            return this;
        }
        public Builder maxHorsepower(Integer maxHorsepower) {
            this.maxHorsepower = maxHorsepower;
            return this;
        }
        public Builder minMpg(Integer minMpg) {
            this.minMpg = minMpg;
            return this;
        }
        public Builder minPassengers(int minPassengers) {
            this.minPassengers = minPassengers;
            return this;
        }
        public Builder condition(VehicleCondition condition) {
            this.condition = condition;
            return this;
        }
        public Builder preferredDrivetrains(Set<Drivetrain> preferredDrivetrains) {
            this.preferredDrivetrains = preferredDrivetrains;
            return this;
        }
        public Builder preferredTransmissions(Set<Transmission> preferredTransmissions) {
            this.preferredTransmissions = preferredTransmissions;
            return this;
        }
        public Builder primaryUseCase(VehicleUseCase primaryUseCase) {
            this.primaryUseCase = primaryUseCase;
            return this;
        }
        public Builder secondaryUseCases(Set<VehicleUseCase> secondaryUseCases) {
            this.secondaryUseCases = secondaryUseCases;
            return this;
        }
        public UserPreferences build() {
            if (budgetMin == null || budgetMax == null) {
                throw new IllegalStateException("Budget min and max are required");
            }
            if (primaryUseCase == null) {
                throw new IllegalStateException("Primary use case is required");
            }
            return new UserPreferences(this);
        }
    }
>>>>>>> 633bf677739c510a4736b9d6e98f54819d156d8a
}