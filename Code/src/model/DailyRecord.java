package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DailyRecord {

    private LocalDate date;

    // Fitness
    private int steps;

    private String primaryFocus;
    private String secondaryFocus;

    private ArrayList<WorkoutExercise> exercises;

    // Allows a user to mark a workout completed
    // even if they do not enter exercise details.
    private boolean workoutCompleted;

    // Nutrition
    private ArrayList<FoodEntry> foods;

    // Legacy/manual totals
    private int calories;
    private int protein;

    // Health
    private double sleepHours;
    private double weight;

    // Measurements
    private double bodyFat;
    private double chest;
    private double abdomen;
    private double thigh;

    public DailyRecord(
            LocalDate date
    ) {

        this.date =
                date;

        this.exercises =
                new ArrayList<>();

        this.foods =
                new ArrayList<>();

        this.workoutCompleted =
                false;
    }

    // =====================================================
    // DATE
    // =====================================================

    public LocalDate getDate() {
        return date;
    }

    // =====================================================
    // FITNESS
    // =====================================================

    public int getSteps() {
        return steps;
    }

    public void setSteps(
            int steps
    ) {
        this.steps = steps;
    }

    public String getPrimaryFocus() {
        return primaryFocus;
    }

    public void setPrimaryFocus(
            String primaryFocus
    ) {
        this.primaryFocus = primaryFocus;
    }

    public String getSecondaryFocus() {
        return secondaryFocus;
    }

    public void setSecondaryFocus(
            String secondaryFocus
    ) {
        this.secondaryFocus = secondaryFocus;
    }

    public List<WorkoutExercise> getExercises() {
        return exercises;
    }

    public void addExercise(
            WorkoutExercise exercise
    ) {

        exercises.add(
                exercise
        );
    }

    public void clearExercises() {

        exercises.clear();
    }

    // =====================================================
    // WORKOUT COMPLETION
    // =====================================================

    public boolean isWorkoutCompleted() {

    return workoutCompleted;
}

    public void setWorkoutCompleted(
            boolean workoutCompleted
    ) {

        this.workoutCompleted =
                workoutCompleted;
    }

    // =====================================================
    // FOOD
    // =====================================================

    public List<FoodEntry> getFoods() {
        return foods;
    }

    public void addFood(
            FoodEntry food
    ) {

        foods.add(
                food
        );
    }

    public void removeFood(
            FoodEntry food
    ) {

        foods.remove(
                food
        );
    }

    public void clearFoods() {

        foods.clear();
    }

    // =====================================================
    // NUTRITION TOTALS
    // =====================================================

    public int getCalories() {

        if (
                !foods.isEmpty()
        ) {

            int total =
                    0;

            for (
                    FoodEntry food
                    :
                    foods
            ) {

                total +=
                        food.getTotalCalories();
            }

            return total;
        }

        return calories;
    }

    public int getProtein() {

        if (
                !foods.isEmpty()
        ) {

            double total =
                    0;

            for (
                    FoodEntry food
                    :
                    foods
            ) {

                total +=
                        food.getTotalProtein();
            }

            return (int)
                    Math.round(
                            total
                    );
        }

        return protein;
    }

    public double getExactProtein() {

        double total =
                0;

        for (
                FoodEntry food
                :
                foods
        ) {

            total +=
                    food.getTotalProtein();
        }

        return total;
    }

    public void setCalories(
            int calories
    ) {
        this.calories = calories;
    }

    public void setProtein(
            int protein
    ) {
        this.protein = protein;
    }

    // =====================================================
    // HEALTH
    // =====================================================

    public double getSleepHours() {
        return sleepHours;
    }

    public void setSleepHours(
            double sleepHours
    ) {
        this.sleepHours = sleepHours;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(
            double weight
    ) {
        this.weight = weight;
    }

    // =====================================================
    // MEASUREMENTS
    // =====================================================

    public double getBodyFat() {
        return bodyFat;
    }

    public void setBodyFat(
            double bodyFat
    ) {
        this.bodyFat = bodyFat;
    }

    public double getChest() {
        return chest;
    }

    public void setChest(
            double chest
    ) {
        this.chest = chest;
    }

    public double getAbdomen() {
        return abdomen;
    }

    public void setAbdomen(
            double abdomen
    ) {
        this.abdomen = abdomen;
    }

    public double getThigh() {
        return thigh;
    }

    public void setThigh(
            double thigh
    ) {
        this.thigh = thigh;
    }

    // =====================================================
    // BACKWARD COMPATIBILITY
    // =====================================================

    public String getExercise() {

        if (
                exercises.isEmpty()
        ) {

            return null;
        }

        return exercises
                .get(0)
                .getName();
    }

    public int getSets() {

        if (
                exercises.isEmpty()
        ) {

            return 0;
        }

        return exercises
                .get(0)
                .getSets();
    }

    public int getReps() {

        if (
                exercises.isEmpty()
        ) {

            return 0;
        }

        return exercises
                .get(0)
                .getReps();
    }
}