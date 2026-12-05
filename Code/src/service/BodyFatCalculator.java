package service;

/**
 * Body fat % from a 3-site skinfold caliper test (Jackson-Pollock 3-site,
 * chest / abdomen / thigh), converted with the Siri equation.
 *
 * The chest, abdomen and thigh sites are the Jackson-Pollock men's formula
 * (Jackson & Pollock, 1978). All skinfolds are in millimetres.
 */
public final class BodyFatCalculator {

    private BodyFatCalculator() { }

    /** Body density (g/cm³) from the sum of the three skinfolds and age. */
    public static double bodyDensity(double chestMm, double abdomenMm, double thighMm, int age) {
        double sum = chestMm + abdomenMm + thighMm;
        return 1.10938
                - 0.0008267 * sum
                + 0.0000016 * sum * sum
                - 0.0002574 * age;
    }

    /** Body fat percentage, rounded to one decimal place. */
    public static double bodyFatPercent(double chestMm, double abdomenMm, double thighMm, int age) {
        if (chestMm <= 0 || abdomenMm <= 0 || thighMm <= 0) {
            throw new IllegalArgumentException("All three skinfolds must be above zero.");
        }
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be above zero.");
        }
        double density = bodyDensity(chestMm, abdomenMm, thighMm, age);
        double percent = 495.0 / density - 450.0;
        percent = Math.max(0, percent);
        return Math.round(percent * 10.0) / 10.0;
    }
}
