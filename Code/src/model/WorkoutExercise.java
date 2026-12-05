package model;

public class WorkoutExercise {

    private String name;
    private int sets;
    private int reps;
    private double weight;

    public WorkoutExercise(
            String name,
            int sets,
            int reps,
            double weight
    ) {
        this.name = name;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public int getSets() {
        return sets;
    }

    public int getReps() {
        return reps;
    }

    public double getWeight() {
        return weight;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSets(int sets) {
        this.sets = sets;
    }

    public void setReps(int reps) {
        this.reps = reps;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public String toString() {

        if (weight > 0) {
            return String.format(
                    "%s — %d sets × %d reps @ %.1f lb",
                    name,
                    sets,
                    reps,
                    weight
            );
        }

        return String.format(
                "%s — %d sets × %d reps",
                name,
                sets,
                reps
        );
    }
}