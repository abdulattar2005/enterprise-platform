package com.abdul.ep;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.retry.annotation.EnableRetry;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@SpringBootApplication @EnableCaching @EnableRetry @EnableScheduling
public class App {
  public static void main(String[] a) { SpringApplication.run(App.class, a); }
  @Bean SecurityFilterChain security(HttpSecurity http) throws Exception {
    // CSRF is off because clients send the Authorization header, not cookies
    return http.csrf(c -> c.disable())
      .authorizeHttpRequests(r -> r.requestMatchers("/actuator/health/**", "/actuator/prometheus").permitAll()
        .anyRequest().authenticated())
      .httpBasic(Customizer.withDefaults()).build();
  }
}
