package view;

import model.DailyRecord;
import model.User;

/** Bodyweight graph: weight over time, skipping days with no weigh-in. */
public class BodyweightTrendWindow extends TrendGraphWindow {

    public static final Metric BODYWEIGHT = new Metric(
            "Bodyweight Over Time",
            "lbs",
            "Weigh-ins",
            DailyRecord::getWeight,
            "%.1f lbs",
            7,
            false,
            "No weigh-ins logged yet. Add your weight in Edit Health to see your trend."
    );

    public BodyweightTrendWindow(User user) {
        super(user, BODYWEIGHT);
    }
}
