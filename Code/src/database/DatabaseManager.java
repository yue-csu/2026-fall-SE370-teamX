package database;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/** Creates and opens the local SQLite database for this desktop installation. */
public final class DatabaseManager {
    private static final Path DATABASE_DIRECTORY = Paths.get(
            System.getProperty("user.home"), ".health-fitness-tracker");
    private static final Path DATABASE_FILE = DATABASE_DIRECTORY.resolve("tracker.db");

    private DatabaseManager() { }

    public static Connection getConnection() throws SQLException {
        try {
            Files.createDirectories(DATABASE_DIRECTORY);
        } catch (IOException ex) {
            throw new SQLException("Could not create the local database directory.", ex);
        }

        Connection connection = DriverManager.getConnection(
                "jdbc:sqlite:" + DATABASE_FILE.toAbsolutePath());
        try (Statement statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");
            statement.execute("PRAGMA busy_timeout = 5000");
        }
        return connection;
    }

    public static void initialize() throws SQLException {
        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {
            statement.executeUpdate(
                "CREATE TABLE IF NOT EXISTS users (" +
                "user_id INTEGER PRIMARY KEY, name TEXT NOT NULL, " +
                "email TEXT NOT NULL COLLATE NOCASE UNIQUE, password_hash TEXT NOT NULL)");
            statement.executeUpdate(
                "CREATE TABLE IF NOT EXISTS user_profiles (" +
                "user_id INTEGER PRIMARY KEY REFERENCES users(user_id) ON DELETE CASCADE, " +
                "age INTEGER NOT NULL, height REAL NOT NULL, weight REAL NOT NULL, " +
                "activity_level TEXT NOT NULL)");
            statement.executeUpdate(
                "CREATE TABLE IF NOT EXISTS goals (" +
                "user_id INTEGER PRIMARY KEY REFERENCES users(user_id) ON DELETE CASCADE, " +
                "daily_step_goal INTEGER NOT NULL, daily_calorie_goal INTEGER NOT NULL, " +
                "daily_protein_goal INTEGER NOT NULL, target_weight REAL NOT NULL, " +
                "weekly_workout_goal INTEGER NOT NULL, fitness_goal TEXT)");
            statement.executeUpdate(
                "CREATE TABLE IF NOT EXISTS daily_records (" +
                "user_id INTEGER NOT NULL REFERENCES users(user_id) ON DELETE CASCADE, " +
                "record_date TEXT NOT NULL, steps INTEGER NOT NULL DEFAULT 0, " +
                "primary_focus TEXT, secondary_focus TEXT, workout_completed INTEGER NOT NULL DEFAULT 0, " +
                "calories INTEGER NOT NULL DEFAULT 0, protein INTEGER NOT NULL DEFAULT 0, " +
                "sleep_hours REAL NOT NULL DEFAULT 0, weight REAL NOT NULL DEFAULT 0, " +
                "body_fat REAL NOT NULL DEFAULT 0, chest REAL NOT NULL DEFAULT 0, " +
                "abdomen REAL NOT NULL DEFAULT 0, thigh REAL NOT NULL DEFAULT 0, " +
                "PRIMARY KEY(user_id, record_date))");
            statement.executeUpdate(
                "CREATE TABLE IF NOT EXISTS food_entries (" +
                "user_id INTEGER NOT NULL, record_date TEXT NOT NULL, entry_order INTEGER NOT NULL, " +
                "name TEXT NOT NULL, serving TEXT, calories_per_serving INTEGER NOT NULL, " +
                "protein_per_serving REAL NOT NULL, quantity REAL NOT NULL, custom INTEGER NOT NULL, " +
                "PRIMARY KEY(user_id, record_date, entry_order), " +
                "FOREIGN KEY(user_id, record_date) REFERENCES daily_records(user_id, record_date) ON DELETE CASCADE)");
            statement.executeUpdate(
                "CREATE TABLE IF NOT EXISTS workout_exercises (" +
                "user_id INTEGER NOT NULL, record_date TEXT NOT NULL, exercise_order INTEGER NOT NULL, " +
                "name TEXT NOT NULL, sets INTEGER NOT NULL, reps INTEGER NOT NULL, weight REAL NOT NULL, " +
                "PRIMARY KEY(user_id, record_date, exercise_order), " +
                "FOREIGN KEY(user_id, record_date) REFERENCES daily_records(user_id, record_date) ON DELETE CASCADE)");
            statement.executeUpdate(
                "CREATE TABLE IF NOT EXISTS one_rep_maxes (" +
                "user_id INTEGER NOT NULL REFERENCES users(user_id) ON DELETE CASCADE, " +
                "record_date TEXT NOT NULL, exercise TEXT NOT NULL, " +
                "weight REAL NOT NULL DEFAULT 0, reps INTEGER NOT NULL DEFAULT 0, " +
                "one_rep_max REAL NOT NULL, estimated INTEGER NOT NULL DEFAULT 1, " +
                "PRIMARY KEY(user_id, record_date, exercise))");
        }
    }

    public static Path getDatabaseFile() {
        return DATABASE_FILE;
    }
}
