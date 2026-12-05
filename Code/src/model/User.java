package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class User {

    private int userId;
    private String name;
    private String email;
    private String password;

    private UserProfile profile;
    private Goal goal;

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

        this.dailyRecords =
                new ArrayList<>();

        this.goal =
                new Goal(
                        userId
                );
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

    public UserProfile getProfile() {
        return profile;
    }

    public Goal getGoal() {
        return goal;
    }

    public List<DailyRecord> getDailyRecords() {
        return dailyRecords;
    }

    public void setProfile(
            UserProfile profile
    ) {

        this.profile =
                profile;
    }

    public void setGoal(
            Goal goal
    ) {

        this.goal =
                goal;
    }

    public DailyRecord getDailyRecord(
            LocalDate date
    ) {

        for (
                DailyRecord record
                :
                dailyRecords
        ) {

            if (
                    record
                            .getDate()
                            .equals(
                                    date
                            )
            ) {

                return record;
            }
        }

        return null;
    }

    public DailyRecord getOrCreateDailyRecord(
            LocalDate date
    ) {

        DailyRecord existing =
                getDailyRecord(
                        date
                );

        if (
                existing != null
        ) {

            return existing;
        }

        DailyRecord newRecord =
                new DailyRecord(
                        date
                );

        dailyRecords.add(
                newRecord
        );

        return newRecord;
    }

    public void addDailyRecord(
            DailyRecord record
    ) {
        DailyRecord existing = getDailyRecord(record.getDate());
        if (existing != null) {
            dailyRecords.remove(existing);
        }
        dailyRecords.add(record);
    }

    public void setName(
            String name
    ) {

        this.name =
                name;
    }

    public void setEmail(
            String email
    ) {

        this.email =
                email;
    }

    public void setPassword(
            String password
    ) {

        this.password =
                password;
    }
}