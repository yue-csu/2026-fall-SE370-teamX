package dao;

import database.DatabaseManager;
import model.DailyRecord;
import model.FoodEntry;
import model.User;
import model.WorkoutExercise;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Persists a user's dated health, nutrition, measurement and workout records. */
public class DailyRecordDAO {

    /** Save or replace one day's record, including its food and exercise lists. */
    public void save(int userId, DailyRecord record) {
        String sql = "INSERT INTO daily_records (user_id, record_date, steps, primary_focus, " +
                "secondary_focus, workout_completed, calories, protein, sleep_hours, weight, " +
                "body_fat, chest, abdomen, thigh) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) " +
                "ON CONFLICT(user_id, record_date) DO UPDATE SET steps=excluded.steps, " +
                "primary_focus=excluded.primary_focus, secondary_focus=excluded.secondary_focus, " +
                "workout_completed=excluded.workout_completed, calories=excluded.calories, " +
                "protein=excluded.protein, sleep_hours=excluded.sleep_hours, weight=excluded.weight, " +
                "body_fat=excluded.body_fat, chest=excluded.chest, abdomen=excluded.abdomen, thigh=excluded.thigh";

        try (Connection connection = DatabaseManager.getConnection()) {
            connection.setAutoCommit(false);
            try {
                try (PreparedStatement statement = connection.prepareStatement(sql)) {
                    statement.setInt(1, userId);
                    statement.setString(2, record.getDate().toString());
                    statement.setInt(3, record.getSteps());
                    statement.setString(4, record.getPrimaryFocus());
                    statement.setString(5, record.getSecondaryFocus());
                    statement.setInt(6, record.isWorkoutCompleted() ? 1 : 0);
                    statement.setInt(7, record.getCalories());
                    statement.setInt(8, record.getProtein());
                    statement.setDouble(9, record.getSleepHours());
                    statement.setDouble(10, record.getWeight());
                    statement.setDouble(11, record.getBodyFat());
                    statement.setDouble(12, record.getChest());
                    statement.setDouble(13, record.getAbdomen());
                    statement.setDouble(14, record.getThigh());
                    statement.executeUpdate();
                }

                // Replace child rows for this date so edits/removals are reflected exactly.
                try (PreparedStatement foodsDelete = connection.prepareStatement(
                        "DELETE FROM food_entries WHERE user_id=? AND record_date=?");
                     PreparedStatement exercisesDelete = connection.prepareStatement(
                        "DELETE FROM workout_exercises WHERE user_id=? AND record_date=?")) {
                    foodsDelete.setInt(1, userId);
                    foodsDelete.setString(2, record.getDate().toString());
                    foodsDelete.executeUpdate();
                    exercisesDelete.setInt(1, userId);
                    exercisesDelete.setString(2, record.getDate().toString());
                    exercisesDelete.executeUpdate();
                }

                String foodSql = "INSERT INTO food_entries (user_id, record_date, entry_order, name, serving, " +
                        "calories_per_serving, protein_per_serving, quantity, custom) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement statement = connection.prepareStatement(foodSql)) {
                    int index = 0;
                    for (FoodEntry food : record.getFoods()) {
                        statement.setInt(1, userId);
                        statement.setString(2, record.getDate().toString());
                        statement.setInt(3, index++);
                        statement.setString(4, food.getName());
                        statement.setString(5, food.getServing());
                        statement.setInt(6, food.getCaloriesPerServing());
                        statement.setDouble(7, food.getProteinPerServing());
                        statement.setDouble(8, food.getQuantity());
                        statement.setInt(9, food.isCustom() ? 1 : 0);
                        statement.addBatch();
                    }
                    statement.executeBatch();
                }

                String exerciseSql = "INSERT INTO workout_exercises (user_id, record_date, exercise_order, name, sets, reps, weight) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?)";
                try (PreparedStatement statement = connection.prepareStatement(exerciseSql)) {
                    int index = 0;
                    for (WorkoutExercise exercise : record.getExercises()) {
                        statement.setInt(1, userId);
                        statement.setString(2, record.getDate().toString());
                        statement.setInt(3, index++);
                        statement.setString(4, exercise.getName());
                        statement.setInt(5, exercise.getSets());
                        statement.setInt(6, exercise.getReps());
                        statement.setDouble(7, exercise.getWeight());
                        statement.addBatch();
                    }
                    statement.executeBatch();
                }
                connection.commit();
            } catch (SQLException | RuntimeException ex) {
                connection.rollback();
                throw ex;
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Could not save daily health record for " + record.getDate(), ex);
        }
    }

    /** Load every saved date for a user, including food and exercise details. */
    public List<DailyRecord> findAllForUser(int userId) {
        List<DailyRecord> records = new ArrayList<>();
        String sql = "SELECT * FROM daily_records WHERE user_id=? ORDER BY record_date";
        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, userId);
            try (ResultSet rows = statement.executeQuery()) {
                while (rows.next()) {
                    DailyRecord record = new DailyRecord(LocalDate.parse(rows.getString("record_date")));
                    record.setSteps(rows.getInt("steps"));
                    record.setPrimaryFocus(rows.getString("primary_focus"));
                    record.setSecondaryFocus(rows.getString("secondary_focus"));
                    record.setWorkoutCompleted(rows.getInt("workout_completed") == 1);
                    record.setCalories(rows.getInt("calories"));
                    record.setProtein(rows.getInt("protein"));
                    record.setSleepHours(rows.getDouble("sleep_hours"));
                    record.setWeight(rows.getDouble("weight"));
                    record.setBodyFat(rows.getDouble("body_fat"));
                    record.setChest(rows.getDouble("chest"));
                    record.setAbdomen(rows.getDouble("abdomen"));
                    record.setThigh(rows.getDouble("thigh"));
                    loadFoods(connection, userId, record);
                    loadExercises(connection, userId, record);
                    records.add(record);
                }
            }
            return records;
        } catch (SQLException ex) {
            throw new IllegalStateException("Could not load daily health records.", ex);
        }
    }

    private void loadFoods(Connection connection, int userId, DailyRecord record) throws SQLException {
        String sql = "SELECT * FROM food_entries WHERE user_id=? AND record_date=? ORDER BY entry_order";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, userId);
            statement.setString(2, record.getDate().toString());
            try (ResultSet rows = statement.executeQuery()) {
                while (rows.next()) {
                    record.addFood(new FoodEntry(rows.getString("name"), rows.getString("serving"),
                            rows.getInt("calories_per_serving"), rows.getDouble("protein_per_serving"),
                            rows.getDouble("quantity"), rows.getInt("custom") == 1));
                }
            }
        }
    }

    private void loadExercises(Connection connection, int userId, DailyRecord record) throws SQLException {
        String sql = "SELECT * FROM workout_exercises WHERE user_id=? AND record_date=? ORDER BY exercise_order";
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, userId);
            statement.setString(2, record.getDate().toString());
            try (ResultSet rows = statement.executeQuery()) {
                while (rows.next()) {
                    record.addExercise(new WorkoutExercise(rows.getString("name"), rows.getInt("sets"),
                            rows.getInt("reps"), rows.getDouble("weight")));
                }
            }
        }
    }

    public void loadIntoUser(User user) {
        for (DailyRecord record : findAllForUser(user.getUserId())) {
            user.addDailyRecord(record);
        }
    }
}
