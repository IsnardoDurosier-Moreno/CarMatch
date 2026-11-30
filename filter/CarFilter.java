<<<<<<< HEAD
package filter;

import model.Car;
import model.VehicleCondition;
import preferences.UserPreferences;
import java.math.BigDecimal;
public class CarFilter {
    public boolean passes(Car car, UserPreferences prefs) {
        return passesBudget(car, prefs)
                && passesBodyStyle(car, prefs)
                && passesPassengers(car, prefs)
                && passesMpg(car, prefs)
                && passesHorsepower(car, prefs)
                && passesDrivetrain(car, prefs)
                && passesTransmission(car, prefs)
                && passesCondition(car, prefs);
    }
    private boolean passesBudget(Car car, UserPreferences prefs) {
        BigDecimal price = getEffectivePrice(car, prefs.getCondition());
        return price.compareTo(prefs.getBudgetMin()) >= 0
                && price.compareTo(prefs.getBudgetMax()) <= 0;
    }
    private BigDecimal getEffectivePrice(Car car, VehicleCondition condition) {
        if (condition == VehicleCondition.NEW) {
            return car.getMsrp();
        }
        if (condition == VehicleCondition.USED) {
            return car.getUsedMarketValue();
        }
        // EITHER: use the lower price so more cars qualify
        return car.getUsedMarketValue().min(car.getMsrp());
    }
    private boolean passesBodyStyle(Car car, UserPreferences prefs) {
        if (prefs.getVehicleTypes().isEmpty()) {
            return true;
        }
        return prefs.getVehicleTypes().contains(car.getBodyStyle());
    }
    private boolean passesPassengers(Car car, UserPreferences prefs) {
        return car.getSeatingCapacity() >= prefs.getMinPassengers();
    }
    private boolean passesMpg(Car car, UserPreferences prefs) {
        if (prefs.getMinMpg() == null) {
            return true;
        }
        return car.getMpgCombined() >= prefs.getMinMpg();
    }
    private boolean passesHorsepower(Car car, UserPreferences prefs) {
        if (prefs.getMinHorsepower() != null && car.getHorsepower() < prefs.getMinHorsepower()) {
            return false;
        }
        if (prefs.getMaxHorsepower() != null && car.getHorsepower() > prefs.getMaxHorsepower()) {
            return false;
        }
        return true;
    }
    private boolean passesDrivetrain(Car car, UserPreferences prefs) {
        if (prefs.getPreferredDrivetrains().isEmpty()) {
            return true;
        }
        return prefs.getPreferredDrivetrains().contains(car.getDrivetrain());
    }
    private boolean passesTransmission(Car car, UserPreferences prefs) {
        if (prefs.getPreferredTransmissions().isEmpty()) {
            return true;
        }
        return prefs.getPreferredTransmissions().contains(car.getTransmission());
    }
    private boolean passesCondition(Car car, UserPreferences prefs) {
        VehicleCondition condition = prefs.getCondition();
        if (condition == VehicleCondition.EITHER) {
            return true;
        }
        if (condition == VehicleCondition.NEW) {
            return car.isNewModelYear();
        }
        return !car.isNewModelYear();
    }
=======
package filter;

import model.Car;
import model.VehicleCondition;
import preferences.UserPreferences;
import java.math.BigDecimal;
public class CarFilter {
    public boolean passes(Car car, UserPreferences prefs) {
        return passesBudget(car, prefs)
                && passesBodyStyle(car, prefs)
                && passesPassengers(car, prefs)
                && passesMpg(car, prefs)
                && passesHorsepower(car, prefs)
                && passesDrivetrain(car, prefs)
                && passesTransmission(car, prefs)
                && passesCondition(car, prefs);
    }
    private boolean passesBudget(Car car, UserPreferences prefs) {
        BigDecimal price = getEffectivePrice(car, prefs.getCondition());
        return price.compareTo(prefs.getBudgetMin()) >= 0
                && price.compareTo(prefs.getBudgetMax()) <= 0;
    }
    private BigDecimal getEffectivePrice(Car car, VehicleCondition condition) {
        if (condition == VehicleCondition.NEW) {
            return car.getMsrp();
        }
        if (condition == VehicleCondition.USED) {
            return car.getUsedMarketValue();
        }
        // EITHER: use the lower price so more cars qualify
        return car.getUsedMarketValue().min(car.getMsrp());
    }
    private boolean passesBodyStyle(Car car, UserPreferences prefs) {
        if (prefs.getVehicleTypes().isEmpty()) {
            return true;
        }
        return prefs.getVehicleTypes().contains(car.getBodyStyle());
    }
    private boolean passesPassengers(Car car, UserPreferences prefs) {
        return car.getSeatingCapacity() >= prefs.getMinPassengers();
    }
    private boolean passesMpg(Car car, UserPreferences prefs) {
        if (prefs.getMinMpg() == null) {
            return true;
        }
        return car.getMpgCombined() >= prefs.getMinMpg();
    }
    private boolean passesHorsepower(Car car, UserPreferences prefs) {
        if (prefs.getMinHorsepower() != null && car.getHorsepower() < prefs.getMinHorsepower()) {
            return false;
        }
        if (prefs.getMaxHorsepower() != null && car.getHorsepower() > prefs.getMaxHorsepower()) {
            return false;
        }
        return true;
    }
    private boolean passesDrivetrain(Car car, UserPreferences prefs) {
        if (prefs.getPreferredDrivetrains().isEmpty()) {
            return true;
        }
        return prefs.getPreferredDrivetrains().contains(car.getDrivetrain());
    }
    private boolean passesTransmission(Car car, UserPreferences prefs) {
        if (prefs.getPreferredTransmissions().isEmpty()) {
            return true;
        }
        return prefs.getPreferredTransmissions().contains(car.getTransmission());
    }
    private boolean passesCondition(Car car, UserPreferences prefs) {
        VehicleCondition condition = prefs.getCondition();
        if (condition == VehicleCondition.EITHER) {
            return true;
        }
        if (condition == VehicleCondition.NEW) {
            return car.isNewModelYear();
        }
        return !car.isNewModelYear();
    }
>>>>>>> 633bf677739c510a4736b9d6e98f54819d156d8a
}