<<<<<<< HEAD
package repository;

import model.BodyStyle;
import model.Car;
import model.Drivetrain;
import model.Transmission;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
public class CarSeedData {
    public static List<Car> createSeedCars() {
        List<Car> cars = new ArrayList<>();
        // Daily drivers - sedans/hatchbacks
        cars.add(car("c001", "Honda", "Civic", 2024, BodyStyle.SEDAN, 24500, 22000, 158, 32, 42, 88,
                Drivetrain.FWD, 4, Transmission.CVT, 72, false, 500, 5));
        cars.add(car("c002", "Toyota", "Corolla", 2023, BodyStyle.SEDAN, 22000, 19500, 169, 32, 41, 92,
                Drivetrain.FWD, 4, Transmission.CVT, 65, false, 450, 5));
        cars.add(car("c003", "Hyundai", "Elantra", 2024, BodyStyle.SEDAN, 21500, 18000, 147, 33, 42, 85,
                Drivetrain.FWD, 4, Transmission.CVT, 58, false, 480, 5));
        cars.add(car("c004", "Mazda", "Mazda3", 2023, BodyStyle.HATCHBACK, 26000, 23000, 186, 28, 36, 84,
                Drivetrain.FWD, 4, Transmission.AUTOMATIC, 68, false, 520, 5));
        cars.add(car("c005", "Subaru", "Impreza", 2022, BodyStyle.SEDAN, 22500, 20000, 152, 28, 36, 80,
                Drivetrain.AWD, 4, Transmission.CVT, 70, false, 550, 5));
        // SUVs / crossovers
        cars.add(car("c006", "Toyota", "RAV4", 2024, BodyStyle.SUV, 32000, 28000, 203, 27, 35, 90,
                Drivetrain.AWD, 4, Transmission.AUTOMATIC, 75, false, 1500, 5));
        cars.add(car("c007", "Honda", "CR-V", 2023, BodyStyle.SUV, 31000, 27000, 190, 28, 34, 89,
                Drivetrain.AWD, 4, Transmission.CVT, 70, false, 1400, 5));
        cars.add(car("c008", "Ford", "Explorer", 2024, BodyStyle.SUV, 38000, 34000, 300, 21, 28, 78,
                Drivetrain.AWD, 6, Transmission.AUTOMATIC, 60, false, 5600, 7));
        cars.add(car("c009", "Jeep", "Grand Cherokee", 2023, BodyStyle.SUV, 42000, 36000, 293, 19, 26, 72,
                Drivetrain.FOUR_WD, 6, Transmission.AUTOMATIC, 65, false, 6200, 5));
        cars.add(car("c010", "Kia", "Telluride", 2024, BodyStyle.SUV, 37000, 33000, 291, 20, 26, 82,
                Drivetrain.AWD, 6, Transmission.AUTOMATIC, 55, false, 5000, 8));
        // Trucks - towing/hauling
        cars.add(car("c011", "Ford", "F-150", 2024, BodyStyle.TRUCK, 45000, 40000, 400, 18, 24, 75,
                Drivetrain.FOUR_WD, 6, Transmission.AUTOMATIC, 85, false, 13000, 6));
        cars.add(car("c012", "Chevrolet", "Silverado 1500", 2023, BodyStyle.TRUCK, 44000, 39000, 355, 17, 23, 70,
                Drivetrain.FOUR_WD, 6, Transmission.AUTOMATIC, 80, false, 12000, 6));
        cars.add(car("c013", "Ram", "1500", 2024, BodyStyle.TRUCK, 47000, 42000, 395, 17, 25, 68,
                Drivetrain.FOUR_WD, 6, Transmission.AUTOMATIC, 78, false, 12750, 6));
        cars.add(car("c014", "Toyota", "Tacoma", 2023, BodyStyle.TRUCK, 35000, 32000, 278, 19, 24, 85,
                Drivetrain.FOUR_WD, 6, Transmission.AUTOMATIC, 82, false, 6800, 5));
        cars.add(car("c015", "Nissan", "Frontier", 2022, BodyStyle.TRUCK, 32000, 28000, 310, 18, 24, 76,
                Drivetrain.FOUR_WD, 6, Transmission.AUTOMATIC, 70, false, 6720, 5));
        // Performance / track / race
        cars.add(car("c016", "Porsche", "911 Carrera", 2024, BodyStyle.COUPE, 115000, 105000, 379, 18, 25, 65,
                Drivetrain.RWD, 6, Transmission.DCT, 90, false, 200, 4));
        cars.add(car("c017", "Chevrolet", "Corvette", 2024, BodyStyle.COUPE, 68000, 62000, 495, 16, 24, 70,
                Drivetrain.RWD, 8, Transmission.DCT, 88, false, 350, 2));
        cars.add(car("c018", "BMW", "M3", 2023, BodyStyle.SEDAN, 78000, 70000, 473, 16, 23, 62,
                Drivetrain.RWD, 6, Transmission.AUTOMATIC, 92, false, 400, 5));
        cars.add(car("c019", "Subaru", "WRX", 2024, BodyStyle.SEDAN, 32000, 29000, 271, 19, 26, 74,
                Drivetrain.AWD, 4, Transmission.MANUAL, 85, false, 600, 5));
        cars.add(car("c020", "Mazda", "MX-5 Miata", 2024, BodyStyle.CONVERTIBLE, 29000, 26000, 181, 26, 34, 78,
                Drivetrain.RWD, 4, Transmission.MANUAL, 80, false, 150, 2));
        cars.add(car("c021", "Nissan", "GT-R", 2021, BodyStyle.COUPE, 115000, 95000, 565, 16, 23, 55,
                Drivetrain.AWD, 6, Transmission.DCT, 75, false, 250, 4));
        // Project / show cars
        cars.add(car("c022", "Ford", "Mustang GT", 2024, BodyStyle.COUPE, 45000, 40000, 480, 15, 24, 72,
                Drivetrain.RWD, 8, Transmission.MANUAL, 95, false, 300, 4));
        cars.add(car("c023", "Chevrolet", "Camaro SS", 2023, BodyStyle.COUPE, 43000, 38000, 455, 16, 26, 68,
                Drivetrain.RWD, 8, Transmission.MANUAL, 93, false, 280, 4));
        cars.add(car("c024", "Dodge", "Challenger R/T", 2022, BodyStyle.COUPE, 42000, 36000, 375, 15, 23, 65,
                Drivetrain.RWD, 8, Transmission.AUTOMATIC, 94, false, 320, 5));
        cars.add(car("c025", "Nissan", "350Z", 2008, BodyStyle.COUPE, 33000, 12000, 306, 17, 24, 70,
                Drivetrain.RWD, 6, Transmission.MANUAL, 88, false, 200, 2));
        cars.add(car("c026", "Honda", "S2000", 2009, BodyStyle.CONVERTIBLE, 34000, 28000, 237, 20, 28, 75,
                Drivetrain.RWD, 4, Transmission.MANUAL, 82, false, 100, 2));
        // Discontinued makes (2000s/2010s)
        cars.add(car("c027", "Pontiac", "G8 GT", 2009, BodyStyle.SEDAN, 32000, 15000, 361, 15, 24, 60,
                Drivetrain.RWD, 8, Transmission.AUTOMATIC, 70, true, 450, 5));
        cars.add(car("c028", "Saturn", "Sky Red Line", 2008, BodyStyle.CONVERTIBLE, 28000, 11000, 260, 19, 28, 58,
                Drivetrain.RWD, 4, Transmission.MANUAL, 55, true, 120, 2));
        cars.add(car("c029", "Saab", "9-3 Aero", 2010, BodyStyle.SEDAN, 38000, 8000, 280, 18, 26, 55,
                Drivetrain.AWD, 4, Transmission.MANUAL, 45, true, 400, 5));
        cars.add(car("c030", "Pontiac", "Solstice GXP", 2009, BodyStyle.CONVERTIBLE, 26000, 10000, 260, 19, 28, 57,
                Drivetrain.RWD, 4, Transmission.MANUAL, 60, true, 100, 2));
        // Vans / minivans / hauling
        cars.add(car("c031", "Honda", "Odyssey", 2024, BodyStyle.MINIVAN, 38000, 34000, 280, 19, 28, 86,
                Drivetrain.FWD, 6, Transmission.AUTOMATIC, 50, false, 3500, 8));
        cars.add(car("c032", "Toyota", "Sienna", 2023, BodyStyle.MINIVAN, 37000, 33000, 245, 36, 36, 88,
                Drivetrain.AWD, 4, Transmission.CVT, 48, false, 3200, 8));
        cars.add(car("c033", "Mercedes-Benz", "Sprinter", 2023, BodyStyle.VAN, 52000, 45000, 188, 22, 24, 70,
                Drivetrain.RWD, 4, Transmission.AUTOMATIC, 40, false, 5000, 12));
        cars.add(car("c034", "Ford", "Transit", 2022, BodyStyle.VAN, 45000, 38000, 275, 15, 19, 72,
                Drivetrain.RWD, 6, Transmission.AUTOMATIC, 55, false, 4500, 15));
        // Budget / storage picks
        cars.add(car("c035", "Toyota", "Camry", 1998, BodyStyle.SEDAN, 20000, 3500, 133, 23, 31, 82,
                Drivetrain.FWD, 4, Transmission.AUTOMATIC, 50, false, 400, 5));
        cars.add(car("c036", "Honda", "Accord", 2001, BodyStyle.SEDAN, 22000, 4000, 150, 22, 30, 80,
                Drivetrain.FWD, 4, Transmission.AUTOMATIC, 55, false, 420, 5));
        cars.add(car("c037", "Ford", "Focus", 2014, BodyStyle.HATCHBACK, 18000, 6000, 160, 26, 36, 75,
                Drivetrain.FWD, 4, Transmission.MANUAL, 62, false, 380, 5));
        cars.add(car("c038", "Volkswagen", "Golf GTI", 2019, BodyStyle.HATCHBACK, 28000, 22000, 228, 24, 32, 76,
                Drivetrain.FWD, 4, Transmission.MANUAL, 85, false, 450, 5));
        // Electric / hybrid options
        cars.add(car("c039", "Tesla", "Model 3", 2024, BodyStyle.SEDAN, 42990, 35000, 283, 132, 132, 78,
                Drivetrain.RWD, 0, Transmission.AUTOMATIC, 70, false, 400, 5));
        cars.add(car("c040", "Toyota", "Prius", 2024, BodyStyle.HATCHBACK, 28500, 25000, 139, 57, 56, 94,
                Drivetrain.FWD, 4, Transmission.CVT, 45, false, 350, 5));
        // Wagons / niche
        cars.add(car("c041", "Subaru", "Outback", 2024, BodyStyle.WAGON, 33000, 29000, 182, 26, 33, 83,
                Drivetrain.AWD, 4, Transmission.CVT, 72, false, 1200, 5));
        cars.add(car("c042", "Audi", "RS5", 2023, BodyStyle.COUPE, 78000, 68000, 444, 18, 26, 64,
                Drivetrain.AWD, 6, Transmission.AUTOMATIC, 78, false, 350, 4));
        cars.add(car("c043", "Jeep", "Wrangler Rubicon", 2024, BodyStyle.SUV, 48000, 44000, 285, 17, 24, 60,
                Drivetrain.FOUR_WD, 6, Transmission.MANUAL, 90, false, 3500, 5));
        cars.add(car("c044", "Land Rover", "Defender", 2024, BodyStyle.SUV, 65000, 58000, 395, 17, 22, 58,
                Drivetrain.FOUR_WD, 6, Transmission.AUTOMATIC, 55, false, 8200, 7));
        return cars;
    }
    private static Car car(
            String id,
            String make,
            String model,
            int year,
            BodyStyle bodyStyle,
            int msrp,
            int usedValue,
            int hp,
            int mpgCity,
            int mpgHighway,
            int reliability,
            Drivetrain drivetrain,
            int cylinders,
            Transmission transmission,
            int aftermarket,
            boolean discontinued,
            int cargoLbs,
            int seats) {
        return new Car(
                id,
                make,
                model,
                year,
                bodyStyle,
                BigDecimal.valueOf(msrp),
                BigDecimal.valueOf(usedValue),
                hp,
                mpgCity,
                mpgHighway,
                reliability,
                drivetrain,
                cylinders,
                transmission,
                aftermarket,
                discontinued,
                cargoLbs,
                seats);
    }
}
=======
package repository;

import model.BodyStyle;
import model.Car;
import model.Drivetrain;
import model.Transmission;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
public class CarSeedData {
    public static List<Car> createSeedCars() {
        List<Car> cars = new ArrayList<>();
        // Daily drivers - sedans/hatchbacks
        cars.add(car("c001", "Honda", "Civic", 2024, BodyStyle.SEDAN, 24500, 22000, 158, 32, 42, 88,
                Drivetrain.FWD, 4, Transmission.CVT, 72, false, 500, 5));
        cars.add(car("c002", "Toyota", "Corolla", 2023, BodyStyle.SEDAN, 22000, 19500, 169, 32, 41, 92,
                Drivetrain.FWD, 4, Transmission.CVT, 65, false, 450, 5));
        cars.add(car("c003", "Hyundai", "Elantra", 2024, BodyStyle.SEDAN, 21500, 18000, 147, 33, 42, 85,
                Drivetrain.FWD, 4, Transmission.CVT, 58, false, 480, 5));
        cars.add(car("c004", "Mazda", "Mazda3", 2023, BodyStyle.HATCHBACK, 26000, 23000, 186, 28, 36, 84,
                Drivetrain.FWD, 4, Transmission.AUTOMATIC, 68, false, 520, 5));
        cars.add(car("c005", "Subaru", "Impreza", 2022, BodyStyle.SEDAN, 22500, 20000, 152, 28, 36, 80,
                Drivetrain.AWD, 4, Transmission.CVT, 70, false, 550, 5));
        // SUVs / crossovers
        cars.add(car("c006", "Toyota", "RAV4", 2024, BodyStyle.SUV, 32000, 28000, 203, 27, 35, 90,
                Drivetrain.AWD, 4, Transmission.AUTOMATIC, 75, false, 1500, 5));
        cars.add(car("c007", "Honda", "CR-V", 2023, BodyStyle.SUV, 31000, 27000, 190, 28, 34, 89,
                Drivetrain.AWD, 4, Transmission.CVT, 70, false, 1400, 5));
        cars.add(car("c008", "Ford", "Explorer", 2024, BodyStyle.SUV, 38000, 34000, 300, 21, 28, 78,
                Drivetrain.AWD, 6, Transmission.AUTOMATIC, 60, false, 5600, 7));
        cars.add(car("c009", "Jeep", "Grand Cherokee", 2023, BodyStyle.SUV, 42000, 36000, 293, 19, 26, 72,
                Drivetrain.FOUR_WD, 6, Transmission.AUTOMATIC, 65, false, 6200, 5));
        cars.add(car("c010", "Kia", "Telluride", 2024, BodyStyle.SUV, 37000, 33000, 291, 20, 26, 82,
                Drivetrain.AWD, 6, Transmission.AUTOMATIC, 55, false, 5000, 8));
        // Trucks - towing/hauling
        cars.add(car("c011", "Ford", "F-150", 2024, BodyStyle.TRUCK, 45000, 40000, 400, 18, 24, 75,
                Drivetrain.FOUR_WD, 6, Transmission.AUTOMATIC, 85, false, 13000, 6));
        cars.add(car("c012", "Chevrolet", "Silverado 1500", 2023, BodyStyle.TRUCK, 44000, 39000, 355, 17, 23, 70,
                Drivetrain.FOUR_WD, 6, Transmission.AUTOMATIC, 80, false, 12000, 6));
        cars.add(car("c013", "Ram", "1500", 2024, BodyStyle.TRUCK, 47000, 42000, 395, 17, 25, 68,
                Drivetrain.FOUR_WD, 6, Transmission.AUTOMATIC, 78, false, 12750, 6));
        cars.add(car("c014", "Toyota", "Tacoma", 2023, BodyStyle.TRUCK, 35000, 32000, 278, 19, 24, 85,
                Drivetrain.FOUR_WD, 6, Transmission.AUTOMATIC, 82, false, 6800, 5));
        cars.add(car("c015", "Nissan", "Frontier", 2022, BodyStyle.TRUCK, 32000, 28000, 310, 18, 24, 76,
                Drivetrain.FOUR_WD, 6, Transmission.AUTOMATIC, 70, false, 6720, 5));
        // Performance / track / race
        cars.add(car("c016", "Porsche", "911 Carrera", 2024, BodyStyle.COUPE, 115000, 105000, 379, 18, 25, 65,
                Drivetrain.RWD, 6, Transmission.DCT, 90, false, 200, 4));
        cars.add(car("c017", "Chevrolet", "Corvette", 2024, BodyStyle.COUPE, 68000, 62000, 495, 16, 24, 70,
                Drivetrain.RWD, 8, Transmission.DCT, 88, false, 350, 2));
        cars.add(car("c018", "BMW", "M3", 2023, BodyStyle.SEDAN, 78000, 70000, 473, 16, 23, 62,
                Drivetrain.RWD, 6, Transmission.AUTOMATIC, 92, false, 400, 5));
        cars.add(car("c019", "Subaru", "WRX", 2024, BodyStyle.SEDAN, 32000, 29000, 271, 19, 26, 74,
                Drivetrain.AWD, 4, Transmission.MANUAL, 85, false, 600, 5));
        cars.add(car("c020", "Mazda", "MX-5 Miata", 2024, BodyStyle.CONVERTIBLE, 29000, 26000, 181, 26, 34, 78,
                Drivetrain.RWD, 4, Transmission.MANUAL, 80, false, 150, 2));
        cars.add(car("c021", "Nissan", "GT-R", 2021, BodyStyle.COUPE, 115000, 95000, 565, 16, 23, 55,
                Drivetrain.AWD, 6, Transmission.DCT, 75, false, 250, 4));
        // Project / show cars
        cars.add(car("c022", "Ford", "Mustang GT", 2024, BodyStyle.COUPE, 45000, 40000, 480, 15, 24, 72,
                Drivetrain.RWD, 8, Transmission.MANUAL, 95, false, 300, 4));
        cars.add(car("c023", "Chevrolet", "Camaro SS", 2023, BodyStyle.COUPE, 43000, 38000, 455, 16, 26, 68,
                Drivetrain.RWD, 8, Transmission.MANUAL, 93, false, 280, 4));
        cars.add(car("c024", "Dodge", "Challenger R/T", 2022, BodyStyle.COUPE, 42000, 36000, 375, 15, 23, 65,
                Drivetrain.RWD, 8, Transmission.AUTOMATIC, 94, false, 320, 5));
        cars.add(car("c025", "Nissan", "350Z", 2008, BodyStyle.COUPE, 33000, 12000, 306, 17, 24, 70,
                Drivetrain.RWD, 6, Transmission.MANUAL, 88, false, 200, 2));
        cars.add(car("c026", "Honda", "S2000", 2009, BodyStyle.CONVERTIBLE, 34000, 28000, 237, 20, 28, 75,
                Drivetrain.RWD, 4, Transmission.MANUAL, 82, false, 100, 2));
        // Discontinued makes (2000s/2010s)
        cars.add(car("c027", "Pontiac", "G8 GT", 2009, BodyStyle.SEDAN, 32000, 15000, 361, 15, 24, 60,
                Drivetrain.RWD, 8, Transmission.AUTOMATIC, 70, true, 450, 5));
        cars.add(car("c028", "Saturn", "Sky Red Line", 2008, BodyStyle.CONVERTIBLE, 28000, 11000, 260, 19, 28, 58,
                Drivetrain.RWD, 4, Transmission.MANUAL, 55, true, 120, 2));
        cars.add(car("c029", "Saab", "9-3 Aero", 2010, BodyStyle.SEDAN, 38000, 8000, 280, 18, 26, 55,
                Drivetrain.AWD, 4, Transmission.MANUAL, 45, true, 400, 5));
        cars.add(car("c030", "Pontiac", "Solstice GXP", 2009, BodyStyle.CONVERTIBLE, 26000, 10000, 260, 19, 28, 57,
                Drivetrain.RWD, 4, Transmission.MANUAL, 60, true, 100, 2));
        // Vans / minivans / hauling
        cars.add(car("c031", "Honda", "Odyssey", 2024, BodyStyle.MINIVAN, 38000, 34000, 280, 19, 28, 86,
                Drivetrain.FWD, 6, Transmission.AUTOMATIC, 50, false, 3500, 8));
        cars.add(car("c032", "Toyota", "Sienna", 2023, BodyStyle.MINIVAN, 37000, 33000, 245, 36, 36, 88,
                Drivetrain.AWD, 4, Transmission.CVT, 48, false, 3200, 8));
        cars.add(car("c033", "Mercedes-Benz", "Sprinter", 2023, BodyStyle.VAN, 52000, 45000, 188, 22, 24, 70,
                Drivetrain.RWD, 4, Transmission.AUTOMATIC, 40, false, 5000, 12));
        cars.add(car("c034", "Ford", "Transit", 2022, BodyStyle.VAN, 45000, 38000, 275, 15, 19, 72,
                Drivetrain.RWD, 6, Transmission.AUTOMATIC, 55, false, 4500, 15));
        // Budget / storage picks
        cars.add(car("c035", "Toyota", "Camry", 1998, BodyStyle.SEDAN, 20000, 3500, 133, 23, 31, 82,
                Drivetrain.FWD, 4, Transmission.AUTOMATIC, 50, false, 400, 5));
        cars.add(car("c036", "Honda", "Accord", 2001, BodyStyle.SEDAN, 22000, 4000, 150, 22, 30, 80,
                Drivetrain.FWD, 4, Transmission.AUTOMATIC, 55, false, 420, 5));
        cars.add(car("c037", "Ford", "Focus", 2014, BodyStyle.HATCHBACK, 18000, 6000, 160, 26, 36, 75,
                Drivetrain.FWD, 4, Transmission.MANUAL, 62, false, 380, 5));
        cars.add(car("c038", "Volkswagen", "Golf GTI", 2019, BodyStyle.HATCHBACK, 28000, 22000, 228, 24, 32, 76,
                Drivetrain.FWD, 4, Transmission.MANUAL, 85, false, 450, 5));
        // Electric / hybrid options
        cars.add(car("c039", "Tesla", "Model 3", 2024, BodyStyle.SEDAN, 42990, 35000, 283, 132, 132, 78,
                Drivetrain.RWD, 0, Transmission.AUTOMATIC, 70, false, 400, 5));
        cars.add(car("c040", "Toyota", "Prius", 2024, BodyStyle.HATCHBACK, 28500, 25000, 139, 57, 56, 94,
                Drivetrain.FWD, 4, Transmission.CVT, 45, false, 350, 5));
        // Wagons / niche
        cars.add(car("c041", "Subaru", "Outback", 2024, BodyStyle.WAGON, 33000, 29000, 182, 26, 33, 83,
                Drivetrain.AWD, 4, Transmission.CVT, 72, false, 1200, 5));
        cars.add(car("c042", "Audi", "RS5", 2023, BodyStyle.COUPE, 78000, 68000, 444, 18, 26, 64,
                Drivetrain.AWD, 6, Transmission.AUTOMATIC, 78, false, 350, 4));
        cars.add(car("c043", "Jeep", "Wrangler Rubicon", 2024, BodyStyle.SUV, 48000, 44000, 285, 17, 24, 60,
                Drivetrain.FOUR_WD, 6, Transmission.MANUAL, 90, false, 3500, 5));
        cars.add(car("c044", "Land Rover", "Defender", 2024, BodyStyle.SUV, 65000, 58000, 395, 17, 22, 58,
                Drivetrain.FOUR_WD, 6, Transmission.AUTOMATIC, 55, false, 8200, 7));
        return cars;
    }
    private static Car car(
            String id,
            String make,
            String model,
            int year,
            BodyStyle bodyStyle,
            int msrp,
            int usedValue,
            int hp,
            int mpgCity,
            int mpgHighway,
            int reliability,
            Drivetrain drivetrain,
            int cylinders,
            Transmission transmission,
            int aftermarket,
            boolean discontinued,
            int cargoLbs,
            int seats) {
        return new Car(
                id,
                make,
                model,
                year,
                bodyStyle,
                BigDecimal.valueOf(msrp),
                BigDecimal.valueOf(usedValue),
                hp,
                mpgCity,
                mpgHighway,
                reliability,
                drivetrain,
                cylinders,
                transmission,
                aftermarket,
                discontinued,
                cargoLbs,
                seats);
    }
}
>>>>>>> 633bf677739c510a4736b9d6e98f54819d156d8a
