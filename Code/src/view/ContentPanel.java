package view;

import model.DailyRecord;
import model.Goal;
import model.User;
import model.UserProfile;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ContentPanel extends JPanel {

    private static final Color PAGE_BACKGROUND =
            new Color(244, 247, 251);

    private static final Color CARD_BACKGROUND =
            Color.WHITE;

    private static final Color NAVY =
            new Color(11, 31, 58);

    private static final Color TEXT_MUTED =
            new Color(112, 123, 138);

    private static final Color BORDER =
            new Color(226, 232, 240);

    private static final Color ACCENT =
            new Color(51, 102, 153);

    private final User loggedInUser;

    private JLabel stepsValueLabel;
    private JLabel stepsSubtitleLabel;

    private JLabel workoutValueLabel;
    private JLabel workoutSubtitleLabel;

    private JLabel weightValueLabel;
    private JLabel weightSubtitleLabel;

    private JLabel calorieValueLabel;
    private JLabel calorieSubtitleLabel;

    private JLabel bodyFatValueLabel;
    private JLabel bodyFatSubtitleLabel;

    private JLabel fitnessStatusLabel;
    private JLabel nutritionStatusLabel;
    private JLabel healthStatusLabel;
    private JLabel measurementsStatusLabel;

    private final DateTimeFormatter shortDateFormat =
            DateTimeFormatter.ofPattern(
                    "MMM d"
            );

    public ContentPanel(
            User loggedInUser
    ) {

        this.loggedInUser =
                loggedInUser;

        setBackground(
                PAGE_BACKGROUND
        );

        setLayout(
                new BorderLayout(
                        0,
                        22
                )
        );

        setBorder(
                new EmptyBorder(
                        24,
                        28,
                        28,
                        28
                )
        );

        add(
                createSummarySection(),
                BorderLayout.NORTH
        );

        add(
                createMainSection(),
                BorderLayout.CENTER
        );

        refreshFromUser();

        Timer refreshTimer =
                new Timer(
                        750,
                        e -> refreshFromUser()
                );

        refreshTimer.start();
    }

    // =====================================================
    // SUMMARY
    // =====================================================

    private JPanel createSummarySection() {

        JPanel section =
                new JPanel(
                        new BorderLayout(
                                0,
                                14
                        )
                );

        section.setOpaque(false);

        JLabel sectionTitle =
                new JLabel(
                        "Health Summary"
                );

        sectionTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        sectionTitle.setForeground(
                NAVY
        );

        JPanel cards =
                new JPanel(
                        new GridLayout(
                                1,
                                3,
                                16,
                                0
                        )
                );

        cards.setOpaque(false);

        // STEPS

        stepsValueLabel =
                createValueLabel(
                        "—"
                );

        stepsSubtitleLabel =
                createSubtitleLabel(
                        "No entry yet"
                );

        cards.add(
                createMetricCard(
                        "Steps",
                        stepsValueLabel,
                        stepsSubtitleLabel
                )
        );

        // WEIGHT

        weightValueLabel =
                createValueLabel(
                        "—"
                );

        weightSubtitleLabel =
                createSubtitleLabel(
                        "No weight yet"
                );

        cards.add(
                createMetricCard(
                        "Weight",
                        weightValueLabel,
                        weightSubtitleLabel
                )
        );

        // WORKOUT

        workoutValueLabel =
                createValueLabel(
                        "—"
                );

        workoutSubtitleLabel =
                createSubtitleLabel(
                        "No workout yet"
                );

        cards.add(
                createMetricCard(
                        "Workout",
                        workoutValueLabel,
                        workoutSubtitleLabel
                )
        );

        section.add(
                sectionTitle,
                BorderLayout.NORTH
        );

        section.add(
                cards,
                BorderLayout.CENTER
        );

        return section;
    }

    // =====================================================
    // MAIN SECTION
    // =====================================================

    private JPanel createMainSection() {

        JPanel section =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                16,
                                0
                        )
                );

        section.setOpaque(false);

        JPanel leftColumn =
                new JPanel(
                        new GridLayout(
                                2,
                                1,
                                0,
                                16
                        )
                );

        leftColumn.setOpaque(false);

        // BODY FAT

        bodyFatValueLabel =
                createValueLabel(
                        "—"
                );

        bodyFatSubtitleLabel =
                createSubtitleLabel(
                        "No measurement yet"
                );

        leftColumn.add(
                createMetricCard(
                        "Body Fat",
                        bodyFatValueLabel,
                        bodyFatSubtitleLabel
                )
        );

        // CALORIES

        calorieValueLabel =
                createValueLabel(
                        "—"
                );

        calorieSubtitleLabel =
                createSubtitleLabel(
                        "No food logged yet"
                );

        leftColumn.add(
                createMetricCard(
                        "Calorie Intake",
                        calorieValueLabel,
                        calorieSubtitleLabel
                )
        );

        section.add(
                leftColumn
        );

        section.add(
                createOverviewCard()
        );

        return section;
    }

    // =====================================================
    // METRIC CARD
    // =====================================================

    private JPanel createMetricCard(
            String title,
            JLabel valueLabel,
            JLabel subtitleLabel
    ) {

        RoundedPanel card =
                new RoundedPanel(
                        20,
                        CARD_BACKGROUND
                );

        card.setLayout(
                new BorderLayout()
        );

        card.setBorder(
                new EmptyBorder(
                        22,
                        22,
                        22,
                        22
                )
        );

        JPanel textPanel =
                new JPanel();

        textPanel.setOpaque(false);

        textPanel.setBorder(
                new EmptyBorder(
                        0,
                        14,
                        0,
                        0
                )
        );

        textPanel.setLayout(
                new BoxLayout(
                        textPanel,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel titleLabel =
                new JLabel(
                        title
                );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        titleLabel.setForeground(
                TEXT_MUTED
        );

        titleLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        valueLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        subtitleLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        textPanel.add(
                titleLabel
        );

        textPanel.add(
                Box.createVerticalStrut(
                        12
                )
        );

        textPanel.add(
                valueLabel
        );

        textPanel.add(
                Box.createVerticalStrut(
                        6
                )
        );

        textPanel.add(
                subtitleLabel
        );

        JPanel accentBar =
                new JPanel();

        accentBar.setBackground(
                ACCENT
        );

        accentBar.setPreferredSize(
                new Dimension(
                        5,
                        0
                )
        );

        card.add(
                accentBar,
                BorderLayout.WEST
        );

        card.add(
                textPanel,
                BorderLayout.CENTER
        );

        return card;
    }

    // =====================================================
    // OVERVIEW
    // =====================================================

    private JPanel createOverviewCard() {

        RoundedPanel card =
                new RoundedPanel(
                        20,
                        CARD_BACKGROUND
                );

        card.setLayout(
                new BorderLayout(
                        0,
                        14
                )
        );

        card.setBorder(
                new EmptyBorder(
                        24,
                        24,
                        24,
                        24
                )
        );

        JPanel heading =
                new JPanel();

        heading.setOpaque(false);

        heading.setLayout(
                new BoxLayout(
                        heading,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel title =
                new JLabel(
                        "Today's Overview"
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        20
                )
        );

        title.setForeground(
                NAVY
        );

        JLabel subtitle =
                new JLabel(
                        "Your progress toward today's health and fitness goals."
                );

        subtitle.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        13
                )
        );

        subtitle.setForeground(
                TEXT_MUTED
        );

        heading.add(
                title
        );

        heading.add(
                Box.createVerticalStrut(
                        6
                )
        );

        heading.add(
                subtitle
        );

        JPanel statusList =
                new JPanel();

        statusList.setOpaque(false);

        statusList.setLayout(
                new BoxLayout(
                        statusList,
                        BoxLayout.Y_AXIS
                )
        );

        fitnessStatusLabel =
                createStatusValue(
                        "No fitness activity yet"
                );

        nutritionStatusLabel =
                createStatusValue(
                        "No food logged yet"
                );

        healthStatusLabel =
                createStatusValue(
                        "No health information yet"
                );

        measurementsStatusLabel =
                createStatusValue(
                        "No measurements yet"
                );

        statusList.add(
                createStatusRow(
                        "Fitness",
                        fitnessStatusLabel
                )
        );

        statusList.add(
                Box.createVerticalStrut(
                        10
                )
        );

        statusList.add(
                createStatusRow(
                        "Nutrition",
                        nutritionStatusLabel
                )
        );

        statusList.add(
                Box.createVerticalStrut(
                        10
                )
        );

        statusList.add(
                createStatusRow(
                        "Health",
                        healthStatusLabel
                )
        );

        statusList.add(
                Box.createVerticalStrut(
                        10
                )
        );

        statusList.add(
                createStatusRow(
                        "Latest Measurements",
                        measurementsStatusLabel
                )
        );

        JLabel hint =
                new JLabel(
                        "<html>"
                                +
                        "Use Quick Actions to log activity. "
                                +
                        "Your dashboard updates automatically."
                                +
                        "</html>"
                );

        hint.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        hint.setForeground(
                TEXT_MUTED
        );

        card.add(
                heading,
                BorderLayout.NORTH
        );

        card.add(
                statusList,
                BorderLayout.CENTER
        );

        card.add(
                hint,
                BorderLayout.SOUTH
        );

        return card;
    }

    // =====================================================
    // LIVE USER DATA
    // =====================================================

    public void refreshFromUser() {

        if (
                loggedInUser == null
        ) {

            return;
        }

        LocalDate todayDate =
                LocalDate.now();

        DailyRecord today =
                loggedInUser
                        .getDailyRecord(
                                todayDate
                        );

        Goal goal =
                loggedInUser
                        .getGoal();

        // =================================================
        // STEPS
        // =================================================

        int steps =
                today == null
                        ?
                0
                        :
                today.getSteps();

        stepsValueLabel.setText(
                String.format(
                        "%,d",
                        steps
                )
        );

        if (
                goal != null
                        &&
                goal.getDailyStepGoal() > 0
        ) {

            stepsSubtitleLabel.setText(
                    String.format(
                            "Today • %,d / %,d",
                            steps,
                            goal.getDailyStepGoal()
                    )
            );

        } else {

            stepsSubtitleLabel.setText(
                    "Today"
            );
        }

        // =================================================
        // WORKOUT FOCUS
        // =================================================

        String workoutFocus =
                getWorkoutFocus(
                        today
                );

        workoutValueLabel.setText(
                workoutFocus
        );

        if (
                today != null
                        &&
                !today.getExercises().isEmpty()
        ) {

            int count =
                    today
                            .getExercises()
                            .size();

            workoutSubtitleLabel.setText(
                    count
                            +
                    (
                            count == 1
                                    ?
                            " exercise today"
                                    :
                            " exercises today"
                    )
            );

        } else if (
                today != null
                        &&
                today.isWorkoutCompleted()
        ) {

            workoutSubtitleLabel.setText(
                    "Workout completed today"
            );

        } else {

            workoutSubtitleLabel.setText(
                    "No workout logged yet"
            );
        }

        // =================================================
        // WEIGHT
        // =================================================

        WeightInfo weightInfo =
                getLatestWeight();

        if (
                weightInfo.weight > 0
        ) {

            weightValueLabel.setText(
                    String.format(
                            "%.1f lb",
                            weightInfo.weight
                    )
            );

            weightSubtitleLabel.setText(
                    weightInfo.subtitle
            );

        } else {

            weightValueLabel.setText(
                    "—"
            );

            weightSubtitleLabel.setText(
                    "No weight recorded"
            );
        }

        // =================================================
        // CALORIES
        // =================================================

        int calories =
                today == null
                        ?
                0
                        :
                today.getCalories();

        calorieValueLabel.setText(
                String.format(
                        "%,d",
                        calories
                )
        );

        if (
                goal != null
                        &&
                goal.getDailyCalorieGoal() > 0
        ) {

            calorieSubtitleLabel.setText(
                    String.format(
                            "Today • %,d / %,d",
                            calories,
                            goal.getDailyCalorieGoal()
                    )
            );

        } else {

            calorieSubtitleLabel.setText(
                    "Calories today"
            );
        }

        // =================================================
        // BODY FAT
        // =================================================

        DailyRecord latestMeasurement =
                getLatestMeasurementRecord();

        if (
                latestMeasurement != null
                        &&
                latestMeasurement.getBodyFat() > 0
        ) {

            bodyFatValueLabel.setText(
                    String.format(
                            "%.1f%%",
                            latestMeasurement
                                    .getBodyFat()
                    )
            );

            bodyFatSubtitleLabel.setText(
                    "Latest • "
                            +
                    latestMeasurement
                            .getDate()
                            .format(
                                    shortDateFormat
                            )
            );

        } else {

            bodyFatValueLabel.setText(
                    "—"
            );

            bodyFatSubtitleLabel.setText(
                    "No measurement yet"
            );
        }

        updateOverview(
                today,
                goal,
                weightInfo,
                latestMeasurement
        );

        revalidate();
        repaint();
    }

    // =====================================================
    // OVERVIEW VALUES
    // =====================================================

    private void updateOverview(
            DailyRecord today,
            Goal goal,
            WeightInfo weightInfo,
            DailyRecord latestMeasurement
    ) {

        int steps =
                today == null
                        ?
                0
                        :
                today.getSteps();

        String workout =
                getWorkoutFocus(
                        today
                );

        int weeklyCompleted =
                countWorkoutsThisWeek();

        if (
                goal != null
                        &&
                goal.getDailyStepGoal() > 0
        ) {

            fitnessStatusLabel.setText(
                    String.format(
                            "%,d / %,d steps • %s • %d / %d workouts",
                            steps,
                            goal.getDailyStepGoal(),
                            workout,
                            weeklyCompleted,
                            goal.getWeeklyWorkoutGoal()
                    )
            );

        } else {

            fitnessStatusLabel.setText(
                    String.format(
                            "%,d steps • %s",
                            steps,
                            workout
                    )
            );
        }

        int calories =
                today == null
                        ?
                0
                        :
                today.getCalories();

        int protein =
                today == null
                        ?
                0
                        :
                today.getProtein();

        if (
                goal != null
                        &&
                goal.getDailyCalorieGoal() > 0
                        &&
                goal.getDailyProteinGoal() > 0
        ) {

            nutritionStatusLabel.setText(
                    String.format(
                            "%,d / %,d cal • %dg / %dg protein",
                            calories,
                            goal.getDailyCalorieGoal(),
                            protein,
                            goal.getDailyProteinGoal()
                    )
            );

        } else {

            nutritionStatusLabel.setText(
                    String.format(
                            "%,d cal • %dg protein",
                            calories,
                            protein
                    )
            );
        }

        double sleep =
                today == null
                        ?
                0
                        :
                today.getSleepHours();

        String sleepText =
                sleep > 0
                        ?
                String.format(
                        "%.1f hr sleep",
                        sleep
                )
                        :
                "Sleep not logged";

        String weightText =
                weightInfo.weight > 0
                        ?
                String.format(
                        "%.1f lb",
                        weightInfo.weight
                )
                        :
                "Weight not available";

        healthStatusLabel.setText(
                sleepText
                        +
                " • "
                        +
                weightText
        );

        if (
                latestMeasurement == null
        ) {

            measurementsStatusLabel.setText(
                    "No measurements yet"
            );

        } else {

            StringBuilder text =
                    new StringBuilder();

            if (
                    latestMeasurement.getBodyFat() > 0
            ) {

                text.append(
                        String.format(
                                "%.1f%% body fat",
                                latestMeasurement
                                        .getBodyFat()
                        )
                );
            }

            if (
                    latestMeasurement.getChest() > 0
            ) {

                if (
                        text.length() > 0
                ) {
                    text.append(
                            " • "
                    );
                }

                text.append(
                        String.format(
                                "Chest %.1f in",
                                latestMeasurement
                                        .getChest()
                        )
                );
            }

            if (
                    latestMeasurement.getAbdomen() > 0
            ) {

                if (
                        text.length() > 0
                ) {
                    text.append(
                            " • "
                    );
                }

                text.append(
                        String.format(
                                "Abdomen %.1f in",
                                latestMeasurement
                                        .getAbdomen()
                        )
                );
            }

            measurementsStatusLabel.setText(
                    text.toString()
            );
        }
    }

    // =====================================================
    // WORKOUT FOCUS
    // =====================================================

    private String getWorkoutFocus(
            DailyRecord record
    ) {

        if (
                record == null
        ) {

            return "No workout";
        }

        String primary =
                cleanFocus(
                        record.getPrimaryFocus()
                );

        String secondary =
                cleanFocus(
                        record.getSecondaryFocus()
                );

        if (
                primary == null
        ) {

            if (
                    record.isWorkoutCompleted()
            ) {

                return "Workout Complete";
            }

            return "No workout";
        }

        if (
                secondary != null
        ) {

            return primary
                    +
            " + "
                    +
            secondary;
        }

        return primary;
    }

    private String cleanFocus(
            String focus
    ) {

        if (
                focus == null
        ) {

            return null;
        }

        String cleaned =
                focus.trim();

        if (
                cleaned.isEmpty()
                        ||
                cleaned
                        .toLowerCase()
                        .startsWith(
                                "select"
                        )
                        ||
                cleaned.equalsIgnoreCase(
                        "None"
                )
        ) {

            return null;
        }

        return cleaned;
    }

    // =====================================================
    // WEIGHT
    // =====================================================

    private WeightInfo getLatestWeight() {

        DailyRecord latest =
                null;

        for (
                DailyRecord record
                :
                loggedInUser
                        .getDailyRecords()
        ) {

            if (
                    record.getWeight() <= 0
            ) {

                continue;
            }

            if (
                    latest == null
                            ||
                    record
                            .getDate()
                            .isAfter(
                                    latest.getDate()
                            )
            ) {

                latest =
                        record;
            }
        }

        if (
                latest != null
        ) {

            return new WeightInfo(
                    latest.getWeight(),
                    "Latest logged • "
                            +
                    latest
                            .getDate()
                            .format(
                                    shortDateFormat
                            )
            );
        }

        UserProfile profile =
                loggedInUser
                        .getProfile();

        if (
                profile != null
                        &&
                profile.getWeight() > 0
        ) {

            return new WeightInfo(
                    profile.getWeight(),
                    "Profile weight"
            );
        }

        return new WeightInfo(
                0,
                "No weight recorded"
        );
    }

    // =====================================================
    // MEASUREMENTS
    // =====================================================

    private DailyRecord getLatestMeasurementRecord() {

        DailyRecord latest =
                null;

        for (
                DailyRecord record
                :
                loggedInUser
                        .getDailyRecords()
        ) {

            boolean hasMeasurement =
                    record.getBodyFat() > 0
                            ||
                    record.getChest() > 0
                            ||
                    record.getAbdomen() > 0
                            ||
                    record.getThigh() > 0;

            if (
                    !hasMeasurement
            ) {

                continue;
            }

            if (
                    latest == null
                            ||
                    record
                            .getDate()
                            .isAfter(
                                    latest.getDate()
                            )
            ) {

                latest =
                        record;
            }
        }

        return latest;
    }

    // =====================================================
    // WEEKLY WORKOUTS
    // =====================================================

    private int countWorkoutsThisWeek() {

        LocalDate today =
                LocalDate.now();

        LocalDate monday =
                today.with(
                        DayOfWeek.MONDAY
                );

        LocalDate sunday =
                monday.plusDays(
                        6
                );

        int count =
                0;

        for (
                DailyRecord record
                :
                loggedInUser
                        .getDailyRecords()
        ) {

            LocalDate date =
                    record.getDate();

            if (
                    !date.isBefore(
                            monday
                    )
                            &&
                    !date.isAfter(
                            sunday
                    )
                            &&
                    record.isWorkoutCompleted()
            ) {

                count++;
            }
        }

        return count;
    }

    // =====================================================
    // OLD WINDOW UPDATE METHODS
    //
    // Keep these so existing forms do not break.
    // Dashboard now reads directly from User.
    // =====================================================

    public void updateFitnessData(
            String exercise,
            int reps,
            int sets,
            int steps
    ) {

        refreshFromUser();
    }

    public void updateHealthData(
            int calories,
            double sleep,
            double weight
    ) {

        refreshFromUser();
    }

    public void updateMeasurementsData(
            double bodyFat,
            double chest,
            double abdomen,
            double thigh
    ) {

        refreshFromUser();
    }

    // =====================================================
    // UI HELPERS
    // =====================================================

    private JLabel createValueLabel(
            String text
    ) {

        JLabel label =
                new JLabel(
                        text
                );

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                )
        );

        label.setForeground(
                NAVY
        );

        return label;
    }

    private JLabel createSubtitleLabel(
            String text
    ) {

        JLabel label =
                new JLabel(
                        text
                );

        label.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        label.setForeground(
                TEXT_MUTED
        );

        return label;
    }

    private JLabel createStatusValue(
            String text
    ) {

        JLabel label =
                new JLabel(
                        text
                );

        label.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        label.setForeground(
                TEXT_MUTED
        );

        return label;
    }

    private JPanel createStatusRow(
            String label,
            JLabel statusLabel
    ) {

        JPanel row =
                new JPanel(
                        new BorderLayout(
                                12,
                                0
                        )
                );

        row.setOpaque(false);

        row.setBorder(
                BorderFactory.createMatteBorder(
                        0,
                        0,
                        1,
                        0,
                        BORDER
                )
        );

        JLabel labelText =
                new JLabel(
                        label
                );

        labelText.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        labelText.setForeground(
                NAVY
        );

        row.add(
                labelText,
                BorderLayout.WEST
        );

        row.add(
                statusLabel,
                BorderLayout.EAST
        );

        return row;
    }

    // =====================================================
    // SMALL HELPER
    // =====================================================

    private static class WeightInfo {

        private final double weight;
        private final String subtitle;

        WeightInfo(
                double weight,
                String subtitle
        ) {

            this.weight =
                    weight;

            this.subtitle =
                    subtitle;
        }
    }

    // =====================================================
    // ROUNDED PANEL
    // =====================================================

    private static class RoundedPanel
            extends JPanel {

        private final int radius;
        private final Color backgroundColor;

        RoundedPanel(
                int radius,
                Color backgroundColor
        ) {

            this.radius =
                    radius;

            this.backgroundColor =
                    backgroundColor;

            setOpaque(false);
        }

        @Override
        protected void paintComponent(
                Graphics g
        ) {

            Graphics2D g2 =
                    (Graphics2D)
                            g.create();

            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            g2.setColor(
                    backgroundColor
            );

            g2.fillRoundRect(
                    0,
                    0,
                    getWidth(),
                    getHeight(),
                    radius,
                    radius
            );

            g2.dispose();

            super.paintComponent(
                    g
            );
        }
    }
}