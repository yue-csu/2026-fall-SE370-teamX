package model;

public class Goal {

    private int userId;

    private int dailyStepGoal;
    private int dailyCalorieGoal;
    private int dailyProteinGoal;

    private double targetWeight;

    private int weeklyWorkoutGoal;

    private String fitnessGoal;

    public Goal(int userId) {

        this.userId = userId;

        this.dailyStepGoal = 0;
        this.dailyCalorieGoal = 0;
        this.dailyProteinGoal = 0;

        this.targetWeight = 0.0;

        this.weeklyWorkoutGoal = 0;

        this.fitnessGoal = null;
    }

    public int getUserId() {
        return userId;
    }

    public int getDailyStepGoal() {
        return dailyStepGoal;
    }

    public int getDailyCalorieGoal() {
        return dailyCalorieGoal;
    }

    public int getDailyProteinGoal() {
        return dailyProteinGoal;
    }

    public double getTargetWeight() {
        return targetWeight;
    }

    public int getWeeklyWorkoutGoal() {
        return weeklyWorkoutGoal;
    }

    public String getFitnessGoal() {
        return fitnessGoal;
    }

    public void setDailyStepGoal(
            int dailyStepGoal
    ) {
        this.dailyStepGoal =
                dailyStepGoal;
    }

    public void setDailyCalorieGoal(
            int dailyCalorieGoal
    ) {
        this.dailyCalorieGoal =
                dailyCalorieGoal;
    }

    public void setDailyProteinGoal(
            int dailyProteinGoal
    ) {
        this.dailyProteinGoal =
                dailyProteinGoal;
    }

    public void setTargetWeight(
            double targetWeight
    ) {
        this.targetWeight =
                targetWeight;
    }

    public void setWeeklyWorkoutGoal(
            int weeklyWorkoutGoal
    ) {
        this.weeklyWorkoutGoal =
                weeklyWorkoutGoal;
    }

    public void setFitnessGoal(
            String fitnessGoal
    ) {
        this.fitnessGoal =
                fitnessGoal;
    }
}