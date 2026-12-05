package service;

/**
 * Estimated one rep max from a set of reps, using the Epley formula:
 *
 *     1RM = weight × (1 + reps / 30)
 *
 * A single rep is already a 1RM, so it is returned unchanged. Estimates are
 * most accurate for sets of about 10 reps or fewer.
 */
public final class OneRepMaxCalculator {

    /** Above this many reps the estimate gets unreliable, so the window warns. */
    public static final int RELIABLE_REP_LIMIT = 10;

    private OneRepMaxCalculator() { }

    public static double estimate(double weight, int reps) {
        if (weight <= 0) {
            throw new IllegalArgumentException("Weight must be above zero.");
        }
        if (reps <= 0) {
            throw new IllegalArgumentException("Reps must be at least 1.");
        }
        double oneRepMax = reps == 1 ? weight : weight * (1 + reps / 30.0);
        return Math.round(oneRepMax * 10.0) / 10.0;
    }
}
