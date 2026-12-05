package view;

import model.DailyRecord;
import model.User;

/** Calories graph: daily calorie intake over time, skipping days with no food logged. */
public class CaloriesTrendWindow extends TrendGraphWindow {

    public static final Metric CALORIES = new Metric(
            "Calorie Intake Over Time",
            "calories",
            "Daily calories",
            DailyRecord::getCalories,
            "%,.0f cal",
            7,
            true,
            "No calories logged yet. Add food in Edit Health to see your trend."
    );

    public CaloriesTrendWindow(User user) {
        super(user, CALORIES);
    }
}
