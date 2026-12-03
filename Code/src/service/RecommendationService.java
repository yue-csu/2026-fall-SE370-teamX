package service;

import model.UserProfile;

public class RecommendationService {

    // =====================================================
    // RECOMMENDATION RESULT
    // =====================================================

    public static class GoalRecommendation {

        private final int dailySteps;
        private final int dailyCalories;
        private final int dailyProtein;
        private final int weeklyWorkouts;

        public GoalRecommendation(
                int dailySteps,
                int dailyCalories,
                int dailyProtein,
                int weeklyWorkouts
        ) {

            this.dailySteps = dailySteps;
            this.dailyCalories = dailyCalories;
            this.dailyProtein = dailyProtein;
            this.weeklyWorkouts = weeklyWorkouts;
        }

        public int getDailySteps() {
            return dailySteps;
        }

        public int getDailyCalories() {
            return dailyCalories;
        }

        public int getDailyProtein() {
            return dailyProtein;
        }

        public int getWeeklyWorkouts() {
            return weeklyWorkouts;
        }
    }

    // =====================================================
    // CALCULATE GOALS
    // =====================================================

    public GoalRecommendation calculateGoals(
            UserProfile profile,
            String fitnessGoal
    ) {

        if (profile == null) {

            throw new IllegalArgumentException(
                    "A user profile is required."
            );
        }

        if (
                fitnessGoal == null
                        ||
                fitnessGoal.trim().isEmpty()
        ) {

            throw new IllegalArgumentException(
                    "A fitness goal is required."
            );
        }

        double weight =
                profile.getWeight();

        String activityLevel =
                profile.getActivityLevel();

        // =================================================
        // ESTIMATED MAINTENANCE CALORIES
        //
        // Simple class-project estimate based on body weight
        // and activity level.
        // =================================================

        double caloriesPerPound;

        if (
                "Sedentary".equalsIgnoreCase(
                        activityLevel
                )
        ) {

            caloriesPerPound = 12.0;

        } else if (
                "Lightly Active".equalsIgnoreCase(
                        activityLevel
                )
        ) {

            caloriesPerPound = 13.0;

        } else if (
                "Moderately Active".equalsIgnoreCase(
                        activityLevel
                )
        ) {

            caloriesPerPound = 14.0;

        } else if (
                "Very Active".equalsIgnoreCase(
                        activityLevel
                )
        ) {

            caloriesPerPound = 15.0;

        } else {

            caloriesPerPound = 13.0;
        }

        int maintenanceCalories =
                roundToNearest50(
                        weight
                                *
                        caloriesPerPound
                );

        int calories;
        int protein;
        int steps;
        int weeklyWorkouts;

        // =================================================
        // LOSE WEIGHT
        // =================================================

        if (
                "Lose Weight".equalsIgnoreCase(
                        fitnessGoal
                )
        ) {

            calories =
                    maintenanceCalories
                            -
                    300;

            protein =
                    (int)
                            Math.round(
                                    weight
                                            *
                                    0.8
                            );

            steps =
                    10000;

            weeklyWorkouts =
                    4;
        }

        // =================================================
        // BUILD MUSCLE
        // =================================================

        else if (
                "Build Muscle".equalsIgnoreCase(
                        fitnessGoal
                )
        ) {

            calories =
                    maintenanceCalories
                            +
                    250;

            protein =
                    (int)
                            Math.round(
                                    weight
                            );

            steps =
                    8000;

            weeklyWorkouts =
                    5;
        }

        // =================================================
        // MAINTAIN
        // =================================================

        else {

            calories =
                    maintenanceCalories;

            protein =
                    (int)
                            Math.round(
                                    weight
                                            *
                                    0.75
                            );

            steps =
                    8000;

            weeklyWorkouts =
                    4;
        }

        // =================================================
        // ACTIVITY ADJUSTMENTS
        // =================================================

        if (
                "Sedentary".equalsIgnoreCase(
                        activityLevel
                )
        ) {

            steps += 1000;

        } else if (
                "Very Active".equalsIgnoreCase(
                        activityLevel
                )
        ) {

            steps =
                    Math.max(
                            7000,
                            steps - 1000
                    );
        }

        // Safety floor for this class-project calculator.
        calories =
                Math.max(
                        calories,
                        1200
                );

        return new GoalRecommendation(
                steps,
                calories,
                protein,
                weeklyWorkouts
        );
    }

    // =====================================================
    // ROUND CALORIES
    // =====================================================

    private int roundToNearest50(
            double value
    ) {

        return (int)
                (
                        Math.round(
                                value / 50.0
                        )
                                *
                        50
                );
    }
}