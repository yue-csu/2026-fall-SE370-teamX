package service;

import model.UserProfile;

public class RecommendationService {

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

            this.dailySteps =
                    dailySteps;

            this.dailyCalories =
                    dailyCalories;

            this.dailyProtein =
                    dailyProtein;

            this.weeklyWorkouts =
                    weeklyWorkouts;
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
    // BACKWARD COMPATIBILITY
    // =====================================================

    public GoalRecommendation calculateGoals(
            UserProfile profile,
            String fitnessGoal
    ) {

        return calculateGoals(
                profile,
                fitnessGoal,
                profile.getWeight()
        );
    }

    // =====================================================
    // PERSONALIZED GOAL CALCULATION
    // =====================================================

    public GoalRecommendation calculateGoals(
            UserProfile profile,
            String fitnessGoal,
            double targetWeight
    ) {

        if (
                profile == null
        ) {

            throw new IllegalArgumentException(
                    "Profile is required."
            );
        }

        if (
                fitnessGoal == null
                        ||
                fitnessGoal.trim().isEmpty()
        ) {

            throw new IllegalArgumentException(
                    "Fitness goal is required."
            );
        }

        if (
                targetWeight <= 0
        ) {

            throw new IllegalArgumentException(
                    "Target weight must be greater than zero."
            );
        }

        double currentWeight =
                profile.getWeight();

        String activityLevel =
                profile.getActivityLevel();

        // =================================================
        // ACTIVITY MULTIPLIER
        //
        // This is intentionally simple for the class project.
        // =================================================

        double caloriesPerPound;

        if (
                "Sedentary".equalsIgnoreCase(
                        activityLevel
                )
        ) {

            caloriesPerPound =
                    12.0;

        } else if (
                "Lightly Active".equalsIgnoreCase(
                        activityLevel
                )
        ) {

            caloriesPerPound =
                    13.0;

        } else if (
                "Moderately Active".equalsIgnoreCase(
                        activityLevel
                )
        ) {

            caloriesPerPound =
                    14.0;

        } else if (
                "Very Active".equalsIgnoreCase(
                        activityLevel
                )
        ) {

            caloriesPerPound =
                    15.0;

        } else {

            caloriesPerPound =
                    13.0;
        }

        int maintenanceCalories =
                roundToNearest50(
                        currentWeight
                                *
                        caloriesPerPound
                );

        double weightDifference =
                Math.abs(
                        targetWeight
                                -
                        currentWeight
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

            int deficit =
                    250
                            +
                    (int)
                            Math.min(
                                    250,
                                    weightDifference
                                            *
                                    10
                            );

            calories =
                    maintenanceCalories
                            -
                    deficit;

            protein =
                    (int)
                            Math.round(
                                    targetWeight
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

            int surplus =
                    150
                            +
                    (int)
                            Math.min(
                                    200,
                                    weightDifference
                                            *
                                    8
                            );

            calories =
                    maintenanceCalories
                            +
                    surplus;

            protein =
                    (int)
                            Math.round(
                                    targetWeight
                                            *
                                    0.9
                            );

            steps =
                    8000;

            weeklyWorkouts =
                    5;
        }

        // =================================================
        // MAINTAIN WEIGHT
        // =================================================

        else {

            double planningWeight =
                    (
                            currentWeight
                                    +
                            targetWeight
                    )
                            /
                    2.0;

            calories =
                    roundToNearest50(
                            planningWeight
                                    *
                            caloriesPerPound
                    );

            protein =
                    (int)
                            Math.round(
                                    targetWeight
                                            *
                                    0.75
                            );

            steps =
                    8000;

            weeklyWorkouts =
                    4;
        }

        // Prevent obviously unusable values.
        calories =
                Math.max(
                        calories,
                        1200
                );

        protein =
                Math.max(
                        protein,
                        1
                );

        return new GoalRecommendation(
                steps,
                calories,
                protein,
                weeklyWorkouts
        );
    }

    // =====================================================
    // ROUNDING
    // =====================================================

    private int roundToNearest50(
            double value
    ) {

        return (int)
                (
                        Math.round(
                                value
                                        /
                                50.0
                        )
                                *
                        50
                );
    }
}