package dev.parcelforge.parcelforge_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "dev.parcelforge")
public class ParcelforgeApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ParcelforgeApiApplication.class, args);
	}

}
