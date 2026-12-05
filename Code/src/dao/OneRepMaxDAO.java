package dao;

import database.DatabaseManager;
import model.OneRepMaxEntry;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Persists a user's logged one rep maxes (one per exercise per day). */
public class OneRepMaxDAO {

    /** Save an entry, replacing any earlier entry for the same exercise and date. */
    public void save(int userId, OneRepMaxEntry entry) {
        String sql = "INSERT INTO one_rep_maxes (user_id, record_date, exercise, weight, reps, " +
                "one_rep_max, estimated) VALUES (?, ?, ?, ?, ?, ?, ?) " +
                "ON CONFLICT(user_id, record_date, exercise) DO UPDATE SET weight=excluded.weight, " +
                "reps=excluded.reps, one_rep_max=excluded.one_rep_max, estimated=excluded.estimated";
        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, userId);
            statement.setString(2, entry.getDate().toString());
            statement.setString(3, entry.getExercise());
            statement.setDouble(4, entry.getWeight());
            statement.setInt(5, entry.getReps());
            statement.setDouble(6, entry.getOneRepMax());
            statement.setInt(7, entry.isEstimated() ? 1 : 0);
            statement.executeUpdate();
        } catch (SQLException ex) {
            throw new IllegalStateException("Could not save one rep max for " + entry.getExercise(), ex);
        }
    }

    /** Every logged one rep max for a user, oldest first. */
    public List<OneRepMaxEntry> findAllForUser(int userId) {
        List<OneRepMaxEntry> entries = new ArrayList<>();
        String sql = "SELECT * FROM one_rep_maxes WHERE user_id=? ORDER BY record_date, exercise";
        try (Connection connection = DatabaseManager.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, userId);
            try (ResultSet rows = statement.executeQuery()) {
                while (rows.next()) {
                    entries.add(new OneRepMaxEntry(
                            LocalDate.parse(rows.getString("record_date")),
                            rows.getString("exercise"),
                            rows.getDouble("weight"),
                            rows.getInt("reps"),
                            rows.getDouble("one_rep_max"),
                            rows.getInt("estimated") == 1));
                }
            }
            return entries;
        } catch (SQLException ex) {
            throw new IllegalStateException("Could not load one rep maxes.", ex);
        }
    }
}
