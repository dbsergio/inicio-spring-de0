package es.fplumara.dam2.springdemo.Config;

import es.fplumara.dam2.springdemo.Domain.AppInfo;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;

@Configuration
public class AppConfig {

    @Bean
    @Primary
    public AppInfo mainAppInfo() {
        return new AppInfo("App PRINCIPAL", "1.0");
    }

    @Bean
    public AppInfo secondaryAppInfo() {
        return new AppInfo("App SECUNDARIA", "2.0");
    }
}