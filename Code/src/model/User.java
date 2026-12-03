package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Represents a user account in the Health & Fitness Tracker
public class User {

    // Account attributes
    private int userId;
    private String name;
    private String email;
    private String password;

    // Daily health and fitness history
    private ArrayList<DailyRecord> dailyRecords;

    public User(
            int userId,
            String name,
            String email,
            String password
    ) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;

        this.dailyRecords = new ArrayList<>();
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public List<DailyRecord> getDailyRecords() {
        return dailyRecords;
    }

    public DailyRecord getDailyRecord(LocalDate date) {

        for (DailyRecord record : dailyRecords) {

            if (record.getDate().equals(date)) {
                return record;
            }
        }

        return null;
    }

    public DailyRecord getOrCreateDailyRecord(
            LocalDate date
    ) {

        DailyRecord existingRecord =
                getDailyRecord(date);

        if (existingRecord != null) {
            return existingRecord;
        }

        DailyRecord newRecord =
                new DailyRecord(date);

        dailyRecords.add(newRecord);

        return newRecord;
    }

    public void addDailyRecord(
            DailyRecord record
    ) {

        dailyRecords.add(record);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}