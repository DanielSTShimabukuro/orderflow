package orderflow.infrastructure.configuration;

import java.time.Clock;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GeneralConfiguration {
  @Bean
  Clock clock() {
    return Clock.systemUTC();
  }
}
