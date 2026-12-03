package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DailyRecord {

    private LocalDate date;

    // Daily fitness
    private int steps;

    // Workout focus
    private String primaryFocus;
    private String secondaryFocus;

    // Multiple exercises can belong to one day
    private ArrayList<WorkoutExercise> exercises;

    // Health
    private int calories;
    private int protein;
    private double sleepHours;
    private double weight;

    // Measurements
    private double bodyFat;
    private double chest;
    private double abdomen;
    private double thigh;

    public DailyRecord(LocalDate date) {

        this.date = date;

        exercises =
                new ArrayList<>();
    }

    public LocalDate getDate() {
        return date;
    }

    public int getSteps() {
        return steps;
    }

    public String getPrimaryFocus() {
        return primaryFocus;
    }

    public String getSecondaryFocus() {
        return secondaryFocus;
    }

    public List<WorkoutExercise> getExercises() {
        return exercises;
    }

    public int getCalories() {
        return calories;
    }

    public int getProtein() {
        return protein;
    }

    public double getSleepHours() {
        return sleepHours;
    }

    public double getWeight() {
        return weight;
    }

    public double getBodyFat() {
        return bodyFat;
    }

    public double getChest() {
        return chest;
    }

    public double getAbdomen() {
        return abdomen;
    }

    public double getThigh() {
        return thigh;
    }

    public void setSteps(int steps) {
        this.steps = steps;
    }

    public void setPrimaryFocus(
            String primaryFocus
    ) {
        this.primaryFocus =
                primaryFocus;
    }

    public void setSecondaryFocus(
            String secondaryFocus
    ) {
        this.secondaryFocus =
                secondaryFocus;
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

    public void setSleepHours(
            double sleepHours
    ) {
        this.sleepHours = sleepHours;
    }

    public void setWeight(
            double weight
    ) {
        this.weight = weight;
    }

    public void setBodyFat(
            double bodyFat
    ) {
        this.bodyFat = bodyFat;
    }

    public void setChest(
            double chest
    ) {
        this.chest = chest;
    }

    public void setAbdomen(
            double abdomen
    ) {
        this.abdomen = abdomen;
    }

    public void setThigh(
            double thigh
    ) {
        this.thigh = thigh;
    }

    // Backward compatibility for older dashboard code

    public String getExercise() {

        if (exercises.isEmpty()) {
            return null;
        }

        return exercises
                .get(0)
                .getName();
    }

    public int getSets() {

        if (exercises.isEmpty()) {
            return 0;
        }

        return exercises
                .get(0)
                .getSets();
    }

    public int getReps() {

        if (exercises.isEmpty()) {
            return 0;
        }

        return exercises
                .get(0)
                .getReps();
    }
}