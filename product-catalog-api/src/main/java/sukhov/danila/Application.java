package sukhov.danila;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableSwaggerUi
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
