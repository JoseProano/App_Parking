package ec.edu.espe.zone_core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"ec.edu.espe.zone_core", "ec.edu.controller"})
public class ZoneCoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(ZoneCoreApplication.class, args);
	}

}
