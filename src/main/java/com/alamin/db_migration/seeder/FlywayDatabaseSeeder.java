package com.alamin.db_migration.seeder;


import org.flywaydb.core.api.callback.Callback;
import org.flywaydb.core.api.callback.Context;
import org.flywaydb.core.api.callback.Event;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class FlywayDatabaseSeeder implements Callback {

    @Override
    public boolean supports(Event event, Context context) {
        return event == Event.AFTER_MIGRATE;
    }

    @Override
    public void handle(Event event, Context context) {
        System.out.println(" Seeder running...");

        try (Statement statement = context.getConnection().createStatement()) {
            String email = "admin@example.com";
            String checkQuery = "SELECT COUNT(*) FROM users WHERE email = '" + email + "'";

            ResultSet resultSet = statement.executeQuery(checkQuery);
            resultSet.next();

            if (resultSet.getInt(1) == 0) {
                String insertQuery = "INSERT INTO users (email, name) VALUES ('" + email + "', 'Admin')";
                statement.execute(insertQuery);
                System.out.println("Super Admin inserted.");
            } else {
                System.out.println("Super Admin already exists.");
            }
        } catch (SQLException e) {
            throw new RuntimeException(" Seeder failed: ", e);
        }
    }

    @Override
    public boolean canHandleInTransaction(Event event, Context context) {
        return true;
    }

    @Override
    public String getCallbackName() {
        return "FlywayDatabaseSeeder";
    }
}
