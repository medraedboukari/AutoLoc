package tn.esprit.boukarimohamedraed4iet_i4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@EnableAspectJAutoProxy
@SpringBootApplication
public class BoukariMohamedRaed4IetI4Application {

    public static void main(String[] args) {
        SpringApplication.run(BoukariMohamedRaed4IetI4Application.class, args);
    }

}
