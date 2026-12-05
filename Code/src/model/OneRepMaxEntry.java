package model;

import java.time.LocalDate;

/**
 * One logged one rep max for an exercise on a date.
 *
 * When {@code estimated} is true the 1RM was calculated from {@code weight}
 * and {@code reps}; otherwise the user entered their known 1RM directly and
 * weight/reps are 0.
 */
public class OneRepMaxEntry {

    private final LocalDate date;
    private final String exercise;
    private final double weight;
    private final int reps;
    private final double oneRepMax;
    private final boolean estimated;

    public OneRepMaxEntry(
            LocalDate date,
            String exercise,
            double weight,
            int reps,
            double oneRepMax,
            boolean estimated
    ) {
        this.date = date;
        this.exercise = exercise;
        this.weight = weight;
        this.reps = reps;
        this.oneRepMax = oneRepMax;
        this.estimated = estimated;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getExercise() {
        return exercise;
    }

    public double getWeight() {
        return weight;
    }

    public int getReps() {
        return reps;
    }

    public double getOneRepMax() {
        return oneRepMax;
    }

    public boolean isEstimated() {
        return estimated;
    }
}
