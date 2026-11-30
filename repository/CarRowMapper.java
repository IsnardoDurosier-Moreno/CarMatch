<<<<<<< HEAD
package repository;

import model.BodyStyle;
import model.Car;
import model.Drivetrain;
import model.Transmission;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CarRowMapper {
    public Car mapRow(ResultSet rs) throws SQLException {
        return new Car(
                String.valueOf(rs.getInt("trim_id")),
                rs.getString("make_name"),
                rs.getString("model_name"),
                rs.getInt("year"),
                BodyStyle.valueOf(rs.getString("body_style")),
                rs.getBigDecimal("msrp"),
                rs.getBigDecimal("used_market_value"),
                rs.getInt("horsepower"),
                rs.getInt("mpg_city"),
                rs.getInt("mpg_highway"),
                rs.getInt("reliability_score"),
                Drivetrain.valueOf(rs.getString("drivetrain")),
                rs.getInt("engine_cylinders"),
                Transmission.valueOf(rs.getString("transmission")),
                rs.getInt("aftermarket_support"),
                rs.getBoolean("discontinued"),
                rs.getInt("cargo_capacity_lbs"),
                rs.getInt("seating_capacity"));
    }
}
=======
package repository;

import model.BodyStyle;
import model.Car;
import model.Drivetrain;
import model.Transmission;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CarRowMapper {
    public Car mapRow(ResultSet rs) throws SQLException {
        return new Car(
                String.valueOf(rs.getInt("trim_id")),
                rs.getString("make_name"),
                rs.getString("model_name"),
                rs.getInt("year"),
                BodyStyle.valueOf(rs.getString("body_style")),
                rs.getBigDecimal("msrp"),
                rs.getBigDecimal("used_market_value"),
                rs.getInt("horsepower"),
                rs.getInt("mpg_city"),
                rs.getInt("mpg_highway"),
                rs.getInt("reliability_score"),
                Drivetrain.valueOf(rs.getString("drivetrain")),
                rs.getInt("engine_cylinders"),
                Transmission.valueOf(rs.getString("transmission")),
                rs.getInt("aftermarket_support"),
                rs.getBoolean("discontinued"),
                rs.getInt("cargo_capacity_lbs"),
                rs.getInt("seating_capacity"));
    }
}
>>>>>>> 633bf677739c510a4736b9d6e98f54819d156d8a
