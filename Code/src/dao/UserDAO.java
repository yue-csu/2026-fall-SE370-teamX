package dao;

import database.DatabaseManager;
import model.Goal;
import model.User;
import model.UserProfile;
import java.sql.*;

/** SQLite-backed local account, profile and goal storage. */
public class UserDAO implements UserDAOInterface {
    public UserDAO() {
        try { DatabaseManager.initialize(); }
        catch (SQLException ex) { throw new IllegalStateException("Unable to initialize local database.", ex); }
    }

    @Override public User findByEmail(String email) {
        String sql = "SELECT user_id,name,email,password_hash FROM users WHERE email=?";
        User user;
        try (Connection c = DatabaseManager.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, email.trim());
            try (ResultSet r = p.executeQuery()) {
                if (!r.next()) return null;
                user = new User(r.getInt("user_id"), r.getString("name"),
                        r.getString("email"), r.getString("password_hash"));
            }
            loadProfileAndGoal(c, user);
        } catch (SQLException ex) {
            throw new IllegalStateException("Could not retrieve account.", ex);
        }
        // Load the daily history after closing the account connection.
        new DailyRecordDAO().loadIntoUser(user);
        return user;
    }

    @Override public boolean addUser(User user) {
        String sql="INSERT INTO users(user_id,name,email,password_hash) VALUES(?,?,?,?)";
        try(Connection c=DatabaseManager.getConnection(); PreparedStatement p=c.prepareStatement(sql)) {
            p.setInt(1,user.getUserId()); p.setString(2,user.getName()); p.setString(3,user.getEmail().trim()); p.setString(4,user.getPassword()); p.executeUpdate(); return true;
        } catch(SQLException ex) {
            if(ex.getMessage()!=null && ex.getMessage().toLowerCase().contains("unique")) return false;
            throw new IllegalStateException("Could not create account.",ex);
        }
    }

    @Override public boolean updateUser(User user) {
        try(Connection c=DatabaseManager.getConnection()) {
            c.setAutoCommit(false);
            try {
                try(PreparedStatement p=c.prepareStatement("UPDATE users SET name=?,email=? WHERE user_id=?")) {
                    p.setString(1,user.getName()); p.setString(2,user.getEmail().trim()); p.setInt(3,user.getUserId()); p.executeUpdate();
                }
                saveProfile(c,user); saveGoal(c,user); c.commit(); return true;
            } catch(SQLException ex) { c.rollback(); throw ex; }
        } catch(SQLException ex) { throw new IllegalStateException("Could not save profile and goals.",ex); }
    }

    @Override public int nextUserId() {
        try(Connection c=DatabaseManager.getConnection(); PreparedStatement p=c.prepareStatement("SELECT COALESCE(MAX(user_id),0)+1 FROM users"); ResultSet r=p.executeQuery()) { return r.next()?r.getInt(1):1; }
        catch(SQLException ex) { throw new IllegalStateException("Could not generate user ID.",ex); }
    }

    private void loadProfileAndGoal(Connection c, User u) throws SQLException {
        try(PreparedStatement p=c.prepareStatement("SELECT * FROM user_profiles WHERE user_id=?")) {
            p.setInt(1,u.getUserId()); try(ResultSet r=p.executeQuery()) { if(r.next()) u.setProfile(new UserProfile(u.getUserId(),u.getUserId(),r.getInt("age"),r.getDouble("height"),r.getDouble("weight"),r.getString("activity_level"))); }
        }
        try(PreparedStatement p=c.prepareStatement("SELECT * FROM goals WHERE user_id=?")) {
            p.setInt(1,u.getUserId()); try(ResultSet r=p.executeQuery()) { if(r.next()) { Goal g=new Goal(u.getUserId()); g.setDailyStepGoal(r.getInt("daily_step_goal")); g.setDailyCalorieGoal(r.getInt("daily_calorie_goal")); g.setDailyProteinGoal(r.getInt("daily_protein_goal")); g.setTargetWeight(r.getDouble("target_weight")); g.setWeeklyWorkoutGoal(r.getInt("weekly_workout_goal")); g.setFitnessGoal(r.getString("fitness_goal")); u.setGoal(g); } }
        }
    }

    private void saveProfile(Connection c, User u) throws SQLException {
        UserProfile x=u.getProfile(); if(x==null)return;
        String sql="INSERT INTO user_profiles(user_id,age,height,weight,activity_level) VALUES(?,?,?,?,?) ON CONFLICT(user_id) DO UPDATE SET age=excluded.age,height=excluded.height,weight=excluded.weight,activity_level=excluded.activity_level";
        try(PreparedStatement p=c.prepareStatement(sql)) { p.setInt(1,u.getUserId()); p.setInt(2,x.getAge()); p.setDouble(3,x.getHeight()); p.setDouble(4,x.getWeight()); p.setString(5,x.getActivityLevel()); p.executeUpdate(); }
    }

    private void saveGoal(Connection c, User u) throws SQLException {
        Goal g=u.getGoal(); if(g==null)return;
        String sql="INSERT INTO goals(user_id,daily_step_goal,daily_calorie_goal,daily_protein_goal,target_weight,weekly_workout_goal,fitness_goal) VALUES(?,?,?,?,?,?,?) ON CONFLICT(user_id) DO UPDATE SET daily_step_goal=excluded.daily_step_goal,daily_calorie_goal=excluded.daily_calorie_goal,daily_protein_goal=excluded.daily_protein_goal,target_weight=excluded.target_weight,weekly_workout_goal=excluded.weekly_workout_goal,fitness_goal=excluded.fitness_goal";
        try(PreparedStatement p=c.prepareStatement(sql)) { p.setInt(1,u.getUserId()); p.setInt(2,g.getDailyStepGoal()); p.setInt(3,g.getDailyCalorieGoal()); p.setInt(4,g.getDailyProteinGoal()); p.setDouble(5,g.getTargetWeight()); p.setInt(6,g.getWeeklyWorkoutGoal()); p.setString(7,g.getFitnessGoal()); p.executeUpdate(); }
    }
}
