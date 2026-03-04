package com.telangana.scheme;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ParentSupportSchemeApplication {

	public static void main(String[] args) {

		SpringApplication.run(ParentSupportSchemeApplication.class, args);

		System.out.println("Total Loaded Classes: " +
				java.lang.management.ManagementFactory
						.getClassLoadingMXBean()
						.getLoadedClassCount());

	}

}
