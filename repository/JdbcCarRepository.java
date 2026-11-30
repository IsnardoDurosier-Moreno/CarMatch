<<<<<<< HEAD
package repository;

import model.Car;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
public class JdbcCarRepository implements CarRepository {
    private static final String FIND_ALL_SQL = """
            SELECT
                t.id AS trim_id,
                mk.name AS make_name,
                m.name AS model_name,
                my.year,
                t.body_style,
                p.msrp,
                p.used_market_value,
                cs.horsepower,
                cs.mpg_city,
                cs.mpg_highway,
                cs.reliability_score,
                cs.drivetrain,
                cs.engine_cylinders,
                cs.transmission,
                cs.aftermarket_support,
                mk.discontinued,
                cs.cargo_capacity_lbs,
                cs.seating_capacity
            FROM trims t
            JOIN model_years my ON t.model_year_id = my.id
            JOIN models m ON my.model_id = m.id
            JOIN makes mk ON m.make_id = mk.id
            JOIN car_specs cs ON cs.trim_id = t.id
            JOIN pricing p ON p.trim_id = t.id
            ORDER BY mk.name, m.name, my.year DESC
            """;
    private static final String FIND_BY_ID_SQL = """
            SELECT
                t.id AS trim_id,
                mk.name AS make_name,
                m.name AS model_name,
                my.year,
                t.body_style,
                p.msrp,
                p.used_market_value,
                cs.horsepower,
                cs.mpg_city,
                cs.mpg_highway,
                cs.reliability_score,
                cs.drivetrain,
                cs.engine_cylinders,
                cs.transmission,
                cs.aftermarket_support,
                mk.discontinued,
                cs.cargo_capacity_lbs,
                cs.seating_capacity
            FROM trims t
            JOIN model_years my ON t.model_year_id = my.id
            JOIN models m ON my.model_id = m.id
            JOIN makes mk ON m.make_id = mk.id
            JOIN car_specs cs ON cs.trim_id = t.id
            JOIN pricing p ON p.trim_id = t.id
            WHERE t.id = ?
            """;
    private final DataSource dataSource;
    private final CarRowMapper rowMapper;
    public JdbcCarRepository(DataSource dataSource) {
        this(dataSource, new CarRowMapper());
    }
    public JdbcCarRepository(DataSource dataSource, CarRowMapper rowMapper) {
        this.dataSource = dataSource;
        this.rowMapper = rowMapper;
    }
    @Override
    public List<Car> findAll() {
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(FIND_ALL_SQL);
             ResultSet rs = stmt.executeQuery()) {
            List<Car> cars = new ArrayList<>();
            while (rs.next()) {
                cars.add(rowMapper.mapRow(rs));
            }
            return cars;
        } catch (SQLException e) {
            throw new RepositoryException("Failed to load cars", e);
        }
    }
    @Override
    public Optional<Car> findById(String id) {
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(FIND_BY_ID_SQL)) {
            stmt.setInt(1, Integer.parseInt(id));
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(rowMapper.mapRow(rs));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new RepositoryException("Failed to find car by id: " + id, e);
        }
    }
}
=======
package repository;

import model.Car;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
public class JdbcCarRepository implements CarRepository {
    private static final String FIND_ALL_SQL = """
            SELECT
                t.id AS trim_id,
                mk.name AS make_name,
                m.name AS model_name,
                my.year,
                t.body_style,
                p.msrp,
                p.used_market_value,
                cs.horsepower,
                cs.mpg_city,
                cs.mpg_highway,
                cs.reliability_score,
                cs.drivetrain,
                cs.engine_cylinders,
                cs.transmission,
                cs.aftermarket_support,
                mk.discontinued,
                cs.cargo_capacity_lbs,
                cs.seating_capacity
            FROM trims t
            JOIN model_years my ON t.model_year_id = my.id
            JOIN models m ON my.model_id = m.id
            JOIN makes mk ON m.make_id = mk.id
            JOIN car_specs cs ON cs.trim_id = t.id
            JOIN pricing p ON p.trim_id = t.id
            ORDER BY mk.name, m.name, my.year DESC
            """;
    private static final String FIND_BY_ID_SQL = """
            SELECT
                t.id AS trim_id,
                mk.name AS make_name,
                m.name AS model_name,
                my.year,
                t.body_style,
                p.msrp,
                p.used_market_value,
                cs.horsepower,
                cs.mpg_city,
                cs.mpg_highway,
                cs.reliability_score,
                cs.drivetrain,
                cs.engine_cylinders,
                cs.transmission,
                cs.aftermarket_support,
                mk.discontinued,
                cs.cargo_capacity_lbs,
                cs.seating_capacity
            FROM trims t
            JOIN model_years my ON t.model_year_id = my.id
            JOIN models m ON my.model_id = m.id
            JOIN makes mk ON m.make_id = mk.id
            JOIN car_specs cs ON cs.trim_id = t.id
            JOIN pricing p ON p.trim_id = t.id
            WHERE t.id = ?
            """;
    private final DataSource dataSource;
    private final CarRowMapper rowMapper;
    public JdbcCarRepository(DataSource dataSource) {
        this(dataSource, new CarRowMapper());
    }
    public JdbcCarRepository(DataSource dataSource, CarRowMapper rowMapper) {
        this.dataSource = dataSource;
        this.rowMapper = rowMapper;
    }
    @Override
    public List<Car> findAll() {
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(FIND_ALL_SQL);
             ResultSet rs = stmt.executeQuery()) {
            List<Car> cars = new ArrayList<>();
            while (rs.next()) {
                cars.add(rowMapper.mapRow(rs));
            }
            return cars;
        } catch (SQLException e) {
            throw new RepositoryException("Failed to load cars", e);
        }
    }
    @Override
    public Optional<Car> findById(String id) {
        try (Connection conn = dataSource.getConnection();
             PreparedStatement stmt = conn.prepareStatement(FIND_BY_ID_SQL)) {
            stmt.setInt(1, Integer.parseInt(id));
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(rowMapper.mapRow(rs));
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new RepositoryException("Failed to find car by id: " + id, e);
        }
    }
}
>>>>>>> 633bf677739c510a4736b9d6e98f54819d156d8a
