package view;

import model.DailyRecord;
import model.User;

/** Body Fat Graph: calculated body fat % over time, skipping days with no measurement. */
public class BodyFatTrendWindow extends TrendGraphWindow {

    public static final Metric BODY_FAT = new Metric(
            "Body Fat Over Time",
            "body fat %",
            "Body fat %",
            DailyRecord::getBodyFat,
            "%.1f%%",
            30,
            false,
            "No body fat logged yet. Enter your caliper measurements in Edit Measurements."
    );

    public BodyFatTrendWindow(User user) {
        super(user, BODY_FAT);
    }
}
