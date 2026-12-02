package model;

import java.util.ArrayList;

public class User {

    // Personal Attributes
    private int userId;
    private String name;
    private String email;
    private String passwordHash;
    private int age;
    private double height;
    private double weight;
    private String activityLevel;

    // User Data Collections
    private ArrayList<Workout> workouts;
    private ArrayList<goal> goals;
    private ArrayList<exercise> exercises;
    private ArrayList<NutritionLog> nutritionLogs;
    private ArrayList<UserMeasurement> measurements;
    private ArrayList<ProgressTracker> progressTrackers;

    // Constructor
    public User(int userId, String name, String email, String passwordHash,
                int age, double height, double weight, String activityLevel) {

        this.userId = userId;
        this.name = name;
        this.email = email;
        this.passwordHash = passwordHash;
        this.age = age;
        this.height = height;
        this.weight = weight;
        this.activityLevel = activityLevel;

        // Initialize collections
        this.workouts = new ArrayList<>();
        this.goals = new ArrayList<>();
        this.exercises = new ArrayList<>();
        this.nutritionLogs = new ArrayList<>();
        this.measurements = new ArrayList<>();
        this.progressTrackers = new ArrayList<>();
    }

    // Personal Information Getters and Setters

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public int getAge() {
        return age;
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    public String getActivityLevel() {
        return activityLevel;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setActivityLevel(String activityLevel) {
        this.activityLevel = activityLevel;
    }

    // Collection Getters

    public ArrayList<Workout> getWorkouts() {
        return workouts;
    }

    public ArrayList<goal> getGoals() {
        return goals;
    }

    public ArrayList<exercise> getExercises() {
        return exercises;
    }

    public ArrayList<NutritionLog> getNutritionLogs() {
        return nutritionLogs;
    }

    public ArrayList<UserMeasurement> getMeasurements() {
        return measurements;
    }

    public ArrayList<ProgressTracker> getProgressTrackers() {
        return progressTrackers;
    }

    // Collection Methods

    public void addWorkout(Workout workout) {
        workouts.add(workout);
    }

    public void addGoal(goal goal) {
        goals.add(goal);
    }

    public void addExercise(exercise exercise) {
        exercises.add(exercise);
    }

    public void addNutritionLog(NutritionLog log) {
        nutritionLogs.add(log);
    }

    public void addMeasurement(UserMeasurement measurement) {
        measurements.add(measurement);
    }

    public void addProgressTracker(ProgressTracker tracker) {
        progressTrackers.add(tracker);
    }
}
