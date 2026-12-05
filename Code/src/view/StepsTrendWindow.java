package view;

import model.DailyRecord;
import model.User;

/** Steps Graph: steps per day over time, skipping days with no step entry. */
public class StepsTrendWindow extends TrendGraphWindow {

    public static final Metric STEPS = new Metric(
            "Steps Over Time",
            "steps",
            "Daily steps",
            DailyRecord::getSteps,
            "%,.0f steps",
            7,
            true,
            "No steps logged yet. Add steps in Edit Fitness to see your trend."
    );

    public StepsTrendWindow(User user) {
        super(user, STEPS);
    }
}
