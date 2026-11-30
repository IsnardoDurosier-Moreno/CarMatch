<<<<<<< HEAD
package config;

import filter.CarFilter;
import repository.CarRepository;
import repository.InMemoryCarRepository;
import repository.JdbcCarRepository;
import scoring.RecommendationScorer;
import service.RecommendationEngine;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import javax.sql.DataSource;

@Configuration
public class AppConfig {
    @Bean
    CarRepository carRepository(
            @Value("${dealership.repository.type:inmemory}") String repositoryType,
            @Value("${spring.datasource.url:jdbc:postgresql://localhost:5432/car_dealership}") String jdbcUrl,
            @Value("${spring.datasource.username:postgres}") String username,
            @Value("${spring.datasource.password:postgres}") String password) {
        if ("jdbc".equalsIgnoreCase(repositoryType)) {
            return new JdbcCarRepository(createDataSource(jdbcUrl, username, password));
        }
        return new InMemoryCarRepository();
    }

    @Bean
    RecommendationEngine recommendationEngine(CarRepository carRepository) {
        return new RecommendationEngine(carRepository, new CarFilter(), new RecommendationScorer());
    }

    private DataSource createDataSource(String jdbcUrl, String username, String password) {
        DatabaseConfig.DbSettings settings = new DatabaseConfig.DbSettings(jdbcUrl, username, password);
        return new DatabaseConfig(settings).getDataSource();
    }
}
=======
package config;

public class AppConfig {
    
}
>>>>>>> 633bf677739c510a4736b9d6e98f54819d156d8a
