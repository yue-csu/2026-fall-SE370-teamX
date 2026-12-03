package service;

import model.DailyRecord;
import model.FoodEntry;
import model.Goal;
import model.User;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DailyRecommendationService {

    private final FoodCatalogService foodCatalogService;

    public DailyRecommendationService() {

        this.foodCatalogService =
                new FoodCatalogService();
    }

    // =====================================================
    // DAILY PROGRESS RESULT
    // =====================================================

    public static class DailyProgress {

        private final int caloriesConsumed;
        private final int calorieGoal;
        private final int caloriesRemaining;

        private final int proteinConsumed;
        private final int proteinGoal;
        private final int proteinRemaining;

        private final int stepsCompleted;
        private final int stepGoal;
        private final int stepsRemaining;

        private final int workoutsCompleted;
        private final int workoutGoal;
        private final int workoutsRemaining;

        public DailyProgress(
                int caloriesConsumed,
                int calorieGoal,
                int caloriesRemaining,
                int proteinConsumed,
                int proteinGoal,
                int proteinRemaining,
                int stepsCompleted,
                int stepGoal,
                int stepsRemaining,
                int workoutsCompleted,
                int workoutGoal,
                int workoutsRemaining
        ) {

            this.caloriesConsumed =
                    caloriesConsumed;

            this.calorieGoal =
                    calorieGoal;

            this.caloriesRemaining =
                    caloriesRemaining;

            this.proteinConsumed =
                    proteinConsumed;

            this.proteinGoal =
                    proteinGoal;

            this.proteinRemaining =
                    proteinRemaining;

            this.stepsCompleted =
                    stepsCompleted;

            this.stepGoal =
                    stepGoal;

            this.stepsRemaining =
                    stepsRemaining;

            this.workoutsCompleted =
                    workoutsCompleted;

            this.workoutGoal =
                    workoutGoal;

            this.workoutsRemaining =
                    workoutsRemaining;
        }

        public int getCaloriesConsumed() {
            return caloriesConsumed;
        }

        public int getCalorieGoal() {
            return calorieGoal;
        }

        public int getCaloriesRemaining() {
            return caloriesRemaining;
        }

        public int getProteinConsumed() {
            return proteinConsumed;
        }

        public int getProteinGoal() {
            return proteinGoal;
        }

        public int getProteinRemaining() {
            return proteinRemaining;
        }

        public int getStepsCompleted() {
            return stepsCompleted;
        }

        public int getStepGoal() {
            return stepGoal;
        }

        public int getStepsRemaining() {
            return stepsRemaining;
        }

        public int getWorkoutsCompleted() {
            return workoutsCompleted;
        }

        public int getWorkoutGoal() {
            return workoutGoal;
        }

        public int getWorkoutsRemaining() {
            return workoutsRemaining;
        }
    }

    // =====================================================
    // GET DAILY PROGRESS
    // =====================================================

    public DailyProgress getDailyProgress(
            User user,
            LocalDate date
    ) {

        Goal goal =
                user.getGoal();

        DailyRecord record =
                user.getDailyRecord(
                        date
                );

        int caloriesConsumed =
                record == null
                        ?
                0
                        :
                record.getCalories();

        int proteinConsumed =
                record == null
                        ?
                0
                        :
                record.getProtein();

        int stepsCompleted =
                record == null
                        ?
                0
                        :
                record.getSteps();

        int calorieGoal =
                goal == null
                        ?
                0
                        :
                goal.getDailyCalorieGoal();

        int proteinGoal =
                goal == null
                        ?
                0
                        :
                goal.getDailyProteinGoal();

        int stepGoal =
                goal == null
                        ?
                0
                        :
                goal.getDailyStepGoal();

        int workoutGoal =
                goal == null
                        ?
                0
                        :
                goal.getWeeklyWorkoutGoal();

        int workoutsCompleted =
                countWorkoutsForWeek(
                        user,
                        date
                );

        int caloriesRemaining =
                Math.max(
                        0,
                        calorieGoal
                                -
                        caloriesConsumed
                );

        int proteinRemaining =
                Math.max(
                        0,
                        proteinGoal
                                -
                        proteinConsumed
                );

        int stepsRemaining =
                Math.max(
                        0,
                        stepGoal
                                -
                        stepsCompleted
                );

        int workoutsRemaining =
                Math.max(
                        0,
                        workoutGoal
                                -
                        workoutsCompleted
                );

        return new DailyProgress(
                caloriesConsumed,
                calorieGoal,
                caloriesRemaining,
                proteinConsumed,
                proteinGoal,
                proteinRemaining,
                stepsCompleted,
                stepGoal,
                stepsRemaining,
                workoutsCompleted,
                workoutGoal,
                workoutsRemaining
        );
    }

    // =====================================================
    // COUNT WORKOUTS FOR WEEK
    // =====================================================

    public int countWorkoutsForWeek(
            User user,
            LocalDate date
    ) {

        LocalDate startOfWeek =
                date.with(
                        DayOfWeek.MONDAY
                );

        LocalDate endOfWeek =
                startOfWeek.plusDays(
                        6
                );

        int completed =
                0;

        for (
                DailyRecord record
                :
                user.getDailyRecords()
        ) {

            LocalDate recordDate =
                    record.getDate();

            boolean inWeek =
                    !recordDate.isBefore(
                            startOfWeek
                    )
                            &&
                    !recordDate.isAfter(
                            endOfWeek
                    );

            if (
                    inWeek
                            &&
                    record.isWorkoutCompleted()
            ) {

                completed++;
            }
        }

        return completed;
    }

    // =====================================================
    // FOOD SUGGESTIONS
    // =====================================================

    public List<FoodEntry> getFoodSuggestions(
            User user,
            LocalDate date,
            int maxSuggestions
    ) {

        List<FoodEntry> suggestions =
                new ArrayList<>();

        if (
                maxSuggestions <= 0
        ) {

            return suggestions;
        }

        Goal goal =
                user.getGoal();

        if (
                goal == null
                        ||
                goal.getDailyCalorieGoal() <= 0
                        ||
                goal.getDailyProteinGoal() <= 0
        ) {

            return suggestions;
        }

        DailyProgress progress =
                getDailyProgress(
                        user,
                        date
                );

        int caloriesRemaining =
                progress.getCaloriesRemaining();

        int proteinRemaining =
                progress.getProteinRemaining();

        // Both goals already reached.
        if (
                caloriesRemaining <= 0
                        &&
                proteinRemaining <= 0
        ) {

            return suggestions;
        }

        List<FoodEntry> foods =
                foodCatalogService
                        .getAllFoods();

        // If protein is still needed, prioritize
        // foods that actually contain meaningful protein.
        if (
                proteinRemaining > 0
        ) {

            foods.removeIf(
                    food ->
                            food.getProteinPerServing()
                                    <
                            5
            );
        }

        foods.sort(
                (food1, food2) -> {

                    double score1 =
                            calculateFoodScore(
                                    food1,
                                    caloriesRemaining,
                                    proteinRemaining
                            );

                    double score2 =
                            calculateFoodScore(
                                    food2,
                                    caloriesRemaining,
                                    proteinRemaining
                            );

                    return Double.compare(
                            score2,
                            score1
                    );
                }
        );

        int limit =
                Math.min(
                        maxSuggestions,
                        foods.size()
                );

        for (
                int i = 0;
                i < limit;
                i++
        ) {

            FoodEntry food =
                    foods.get(i);

            suggestions.add(
                    new FoodEntry(
                            food.getName(),
                            food.getServing(),
                            food.getCaloriesPerServing(),
                            food.getProteinPerServing(),
                            1.0,
                            false
                    )
            );
        }

        return suggestions;
    }

    // =====================================================
    // FOOD SCORING
    // =====================================================

    private double calculateFoodScore(
            FoodEntry food,
            int caloriesRemaining,
            int proteinRemaining
    ) {

        double score =
                0;

        double foodProtein =
                food.getProteinPerServing();

        int foodCalories =
                food.getCaloriesPerServing();

        // =================================================
        // PROTEIN PRIORITY
        // =================================================

        if (
                proteinRemaining > 0
        ) {

            // Reward foods that help close the protein gap.
            score +=
                    Math.min(
                            foodProtein,
                            proteinRemaining
                    )
                            *
                    6;

            // Reward protein density.
            if (
                    foodCalories > 0
            ) {

                double proteinPer100Calories =
                        (
                                foodProtein
                                        /
                                foodCalories
                        )
                                *
                        100;

                score +=
                        proteinPer100Calories
                                *
                        2;
            }
        }

        // =================================================
        // CALORIE FIT
        // =================================================

        if (
                caloriesRemaining > 0
        ) {

            // Strongly prefer foods that fit inside
            // the user's remaining calories.
            if (
                    foodCalories
                            <=
                    caloriesRemaining
            ) {

                score +=
                        40;

            } else {

                // Penalize foods that would go well over.
                score -=
                        (
                                foodCalories
                                        -
                                caloriesRemaining
                        )
                                *
                        0.25;
            }

            // Favor reasonable serving sizes instead
            // of extremely high-calorie foods.
            int preferredCalories =
                    Math.min(
                            caloriesRemaining,
                            300
                    );

            score -=
                    Math.abs(
                            foodCalories
                                    -
                            preferredCalories
                    )
                            *
                    0.03;
        }

        // =================================================
        // IF PROTEIN GOAL IS ALREADY MET
        // =================================================

        if (
                proteinRemaining <= 0
                        &&
                caloriesRemaining > 0
        ) {

            // Once protein is met, calories matter more.
            if (
                    foodCalories
                            <=
                    caloriesRemaining
            ) {

                score +=
                        25;
            }
        }

        return score;
    }
}