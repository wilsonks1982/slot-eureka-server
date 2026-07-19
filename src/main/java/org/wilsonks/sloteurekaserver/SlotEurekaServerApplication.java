package org.wilsonks.sloteurekaserver;

import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
@EnableEurekaServer
@Slf4j
public class SlotEurekaServerApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(SlotEurekaServerApplication.class, args);
        String port = context.getEnvironment().getProperty("server.port");
        log.info("✅ Slot Eureka Server is a service registry for microservices architecture");
        log.info("✅ Service discovery, no hardcoded URLs, dynamic service location");
        log.info("✅ Slot Eureka Server is running on port {}", port);
    }

}
