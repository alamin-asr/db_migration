package com.alamin.db_migration;

import com.alamin.db_migration.seeder.FlywayDatabaseSeeder;
import org.flywaydb.core.Flyway;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.flyway.FlywayMigrationStrategy;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DbMigrationApplication {

	public static void main(String[] args) {
		SpringApplication.run(DbMigrationApplication.class, args);
	}
	@Bean
	public FlywayMigrationStrategy flywayMigrationStrategy(@Value("${spring.profiles.active}") String activeProfile) {
		return (flywayOld) -> {

			/*
			 Update the existing autoconfigured Flyway
			 bean to include our callback class
			*/
			Flyway flyway = Flyway.configure()
					.configuration(flywayOld.getConfiguration())
					.callbacks(new FlywayDatabaseSeeder())
					.load();

			if (!"local".equalsIgnoreCase(activeProfile)) {
				flyway.migrate();
			}

		};
	}



	}




