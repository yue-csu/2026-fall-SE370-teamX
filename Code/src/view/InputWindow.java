package view;

import dao.DailyRecordDAO;

import model.DailyRecord;
import model.User;
import model.WorkoutExercise;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class InputWindow extends JFrame {

    private static final Color NAVY =
            new Color(11, 31, 58);

    private static final Color PAGE_BACKGROUND =
            new Color(244, 247, 251);

    private static final Color TEXT_MUTED =
            new Color(112, 123, 138);

    private static final Color CARD_BACKGROUND =
            Color.WHITE;

    private final User loggedInUser;

    private LocalDate selectedDate =
            LocalDate.now();

    private final DateTimeFormatter dateFormat =
            DateTimeFormatter.ofPattern(
                    "EEEE, MMMM d"
            );

    // =====================================================
    // CONSTRUCTORS
    // =====================================================

    public InputWindow(
            ContentPanel contentPanel,
            User loggedInUser
    ) {

        this.loggedInUser =
                loggedInUser;

        buildFitnessWindow(
                contentPanel
        );
    }

    public InputWindow(
            ContentPanel contentPanel,
            User loggedInUser,
            String formType
    ) {

        this.loggedInUser =
                loggedInUser;

        if (
                "health".equalsIgnoreCase(
                        formType
                )
        ) {

            buildHealthWindow(
                    contentPanel
            );

        } else if (
                "measurements"
                        .equalsIgnoreCase(
                                formType
                        )
        ) {

            buildMeasurementsWindow(
                    contentPanel
            );
        }
    }

    // =====================================================
    // FITNESS
    // =====================================================

    private void buildFitnessWindow(
            ContentPanel contentPanel
    ) {

        setupWindow(
                "Log Fitness",
                760,
                760
        );

        JPanel page =
                createPage();

        JLabel dateLabel =
                createDateLabel();

        JPanel dateNavigator =
                createDateNavigator(
                        dateLabel
                );

        JButton viewWeekButton =
                createSmallButton(
                        "View This Week"
                );

        JPanel header =
                createHeader(
                        "Log Fitness",
                        "Record workouts and steps for each day.",
                        dateNavigator,
                        viewWeekButton
                );

        JPanel form =
                new JPanel();

        form.setOpaque(false);

        form.setLayout(
                new BoxLayout(
                        form,
                        BoxLayout.Y_AXIS
                )
        );

        // =================================================
        // WORKOUT FOCUS CARD
        // =================================================

        JPanel focusCard =
                createCard();

        focusCard.setLayout(
                new GridLayout(
                        2,
                        2,
                        12,
                        8
                )
        );

        String[] primaryOptions = {
                "Select primary focus...",
                "Back",
                "Chest",
                "Legs",
                "Shoulders",
                "Biceps",
                "Triceps",
                "Arms",
                "Core",
                "Cardio",
                "Full Body"
        };

        JComboBox<String> primaryBox =
                new JComboBox<>(
                        primaryOptions
                );

        String[] secondaryOptions = {
                "None",
                "Back",
                "Chest",
                "Legs",
                "Shoulders",
                "Biceps",
                "Triceps",
                "Arms",
                "Core",
                "Cardio"
        };

        JComboBox<String> secondaryBox =
                new JComboBox<>(
                        secondaryOptions
                );

        focusCard.add(
                createFieldLabel(
                        "Primary Focus"
                )
        );

        focusCard.add(
                createFieldLabel(
                        "Secondary Focus (Optional)"
                )
        );

        focusCard.add(
                primaryBox
        );

        focusCard.add(
                secondaryBox
        );

        form.add(
                focusCard
        );

        form.add(
                Box.createVerticalStrut(
                        10
                )
        );

        // =================================================
        // DAILY DETAILS
        // =================================================

        JPanel detailsCard =
                createCard();

        detailsCard.setLayout(
                new GridLayout(
                        2,
                        2,
                        12,
                        8
                )
        );

        JTextField stepsField =
                new JTextField();

        JSpinner exerciseCountSpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                1,
                                1,
                                12,
                                1
                        )
                );

        detailsCard.add(
                createFieldLabel(
                        "Steps"
                )
        );

        detailsCard.add(
                createFieldLabel(
                        "How Many Exercises Did You Do?"
                )
        );

        detailsCard.add(
                stepsField
        );

        detailsCard.add(
                exerciseCountSpinner
        );

        form.add(
                detailsCard
        );

        form.add(
                Box.createVerticalStrut(
                        10
                )
        );

        // =================================================
        // EXERCISES
        // =================================================

        JPanel exerciseCard =
                createCard();

        exerciseCard.setLayout(
                new BorderLayout(
                        0,
                        8
                )
        );

        JLabel exerciseTitle =
                new JLabel(
                        "Exercises"
                );

        exerciseTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        exerciseTitle.setForeground(
                NAVY
        );

        JPanel exerciseRowsPanel =
                new JPanel();

        exerciseRowsPanel.setOpaque(
                false
        );

        exerciseRowsPanel.setLayout(
                new BoxLayout(
                        exerciseRowsPanel,
                        BoxLayout.Y_AXIS
                )
        );

        JScrollPane exerciseScroll =
                new JScrollPane(
                        exerciseRowsPanel
                );

        exerciseScroll.setBorder(
                null
        );

        exerciseScroll.setPreferredSize(
                new Dimension(
                        650,
                        245
                )
        );

        exerciseScroll
                .getVerticalScrollBar()
                .setUnitIncrement(
                        12
                );

        exerciseCard.add(
                exerciseTitle,
                BorderLayout.NORTH
        );

        exerciseCard.add(
                exerciseScroll,
                BorderLayout.CENTER
        );

        form.add(
                exerciseCard
        );

        List<ExerciseRow> exerciseRows =
                new ArrayList<>();

        Runnable rebuildExerciseRows =
                () -> {

                    int count =
                            ((Number)
                                    exerciseCountSpinner
                                            .getValue())
                                    .intValue();

                    while (
                            exerciseRows.size()
                                    <
                            count
                    ) {

                        ExerciseRow row =
                                new ExerciseRow(
                                        exerciseRows
                                                .size()
                                                +
                                        1
                                );

                        exerciseRows.add(
                                row
                        );

                        exerciseRowsPanel.add(
                                row.panel
                        );

                        exerciseRowsPanel.add(
                                Box.createVerticalStrut(
                                        6
                                )
                        );
                    }

                    while (
                            exerciseRows.size()
                                    >
                            count
                    ) {

                        exerciseRows.remove(
                                exerciseRows.size()
                                        -
                                1
                        );
                    }

                    exerciseRowsPanel.removeAll();

                    for (
                            ExerciseRow row
                            :
                            exerciseRows
                    ) {

                        exerciseRowsPanel.add(
                                row.panel
                        );

                        exerciseRowsPanel.add(
                                Box.createVerticalStrut(
                                        6
                                )
                        );
                    }

                    refreshExerciseOptions(
                            exerciseRows,
                            (String)
                                    primaryBox
                                            .getSelectedItem(),
                            (String)
                                    secondaryBox
                                            .getSelectedItem()
                    );

                    exerciseRowsPanel
                            .revalidate();

                    exerciseRowsPanel
                            .repaint();
                };

        exerciseCountSpinner
                .addChangeListener(
                        e -> rebuildExerciseRows
                                .run()
                );

        primaryBox.addActionListener(
                e -> refreshExerciseOptions(
                        exerciseRows,
                        (String)
                                primaryBox
                                        .getSelectedItem(),
                        (String)
                                secondaryBox
                                        .getSelectedItem()
                )
        );

        secondaryBox.addActionListener(
                e -> refreshExerciseOptions(
                        exerciseRows,
                        (String)
                                primaryBox
                                        .getSelectedItem(),
                        (String)
                                secondaryBox
                                        .getSelectedItem()
                )
        );

        rebuildExerciseRows.run();

        // =================================================
        // LOAD DAY
        // =================================================

        Runnable loadDay =
                () -> {

                    dateLabel.setText(
                            selectedDate.format(
                                    dateFormat
                            )
                    );

                    DailyRecord record =
                            loggedInUser
                                    .getDailyRecord(
                                            selectedDate
                                    );

                    if (
                            record
                                    ==
                            null
                    ) {

                        primaryBox
                                .setSelectedIndex(
                                        0
                                );

                        secondaryBox
                                .setSelectedItem(
                                        "None"
                                );

                        stepsField
                                .setText(
                                        ""
                                );

                        exerciseCountSpinner
                                .setValue(
                                        1
                                );

                        rebuildExerciseRows
                                .run();

                        clearExerciseRows(
                                exerciseRows
                        );

                        return;
                    }

                    if (
                            record.getPrimaryFocus()
                                    !=
                            null
                    ) {

                        primaryBox
                                .setSelectedItem(
                                        record
                                                .getPrimaryFocus()
                                );

                    } else {

                        primaryBox
                                .setSelectedIndex(
                                        0
                                );
                    }

                    if (
                            record.getSecondaryFocus()
                                    !=
                            null
                    ) {

                        secondaryBox
                                .setSelectedItem(
                                        record
                                                .getSecondaryFocus()
                                );

                    } else {

                        secondaryBox
                                .setSelectedItem(
                                        "None"
                                );
                    }

                    stepsField.setText(
                            String.valueOf(
                                    record
                                            .getSteps()
                            )
                    );

                    int exerciseCount =
                            Math.max(
                                    1,
                                    record
                                            .getExercises()
                                            .size()
                            );

                    exerciseCountSpinner
                            .setValue(
                                    exerciseCount
                            );

                    rebuildExerciseRows
                            .run();

                    clearExerciseRows(
                            exerciseRows
                    );

                    for (
                            int i = 0;
                            i
                                    <
                            record
                                    .getExercises()
                                    .size();
                            i++
                    ) {

                        WorkoutExercise exercise =
                                record
                                        .getExercises()
                                        .get(i);

                        ExerciseRow row =
                                exerciseRows
                                        .get(i);

                        row.exerciseBox
                                .setSelectedItem(
                                        exercise
                                                .getName()
                                );

                        row.setsSpinner
                                .setValue(
                                        exercise
                                                .getSets()
                                );

                        row.repsSpinner
                                .setValue(
                                        exercise
                                                .getReps()
                                );

                        row.weightSpinner
                                .setValue(
                                        exercise
                                                .getWeight()
                                );
                    }
                };

        // =================================================
        // DATE NAVIGATION
        // =================================================

        JButton previousDayButton =
                (JButton)
                        dateNavigator
                                .getComponent(
                                        0
                                );

        JButton nextDayButton =
                (JButton)
                        dateNavigator
                                .getComponent(
                                        2
                                );

        previousDayButton
                .addActionListener(
                        e -> {

                            selectedDate =
                                    selectedDate
                                            .minusDays(
                                                    1
                                            );

                            loadDay.run();
                        }
                );

        nextDayButton
                .addActionListener(
                        e -> {

                            selectedDate =
                                    selectedDate
                                            .plusDays(
                                                    1
                                            );

                            loadDay.run();
                        }
                );

        viewWeekButton.addActionListener(
                e -> new WeeklyHistoryWindow(
                        loggedInUser,
                        selectedDate
                )
        );

        // =================================================
        // SAVE
        // =================================================

        JButton saveButton =
                createPrimaryButton(
                        "Save Day"
                );

        JButton closeButton =
                createSecondaryButton(
                        "Close"
                );

        saveButton.addActionListener(
                e -> {

                    String primary =
                            (String)
                                    primaryBox
                                            .getSelectedItem();

                    if (
                            primary
                                    ==
                            null
                                    ||
                            primary.startsWith(
                                    "Select"
                            )
                    ) {

                        showWarning(
                                "Choose the primary workout focus."
                        );

                        return;
                    }

                    int steps;

                    String stepsText =
                            stepsField
                                    .getText()
                                    .trim()
                                    .replace(
                                            ",",
                                            ""
                                    );

                    try {

                        steps =
                                stepsText.isEmpty()
                                        ?
                                0
                                        :
                                Integer.parseInt(
                                        stepsText
                                );

                    } catch (
                            NumberFormatException ex
                    ) {

                        showError(
                                "Steps must be a whole number."
                        );

                        return;
                    }

                    DailyRecord record =
                            loggedInUser
                                    .getOrCreateDailyRecord(
                                            selectedDate
                                    );

                    record.setPrimaryFocus(
                            primary
                    );

                    String secondary =
                            (String)
                                    secondaryBox
                                            .getSelectedItem();

                    if (
                            "None".equals(
                                    secondary
                            )
                    ) {

                        secondary =
                                null;
                    }

                    record.setSecondaryFocus(
                            secondary
                    );

                    record.setSteps(
                            steps
                    );

                    record.clearExercises();

                    for (
                            ExerciseRow row
                            :
                            exerciseRows
                    ) {

                        String exercise =
                                (String)
                                        row.exerciseBox
                                                .getSelectedItem();

                        if (
                                exercise
                                        ==
                                null
                                    ||
                                exercise.startsWith(
                                        "Select"
                                )
                        ) {

                            showWarning(
                                    "Choose an exercise for every exercise row."
                            );

                            return;
                        }

                        int sets =
                                ((Number)
                                        row.setsSpinner
                                                .getValue())
                                        .intValue();

                        int reps =
                                ((Number)
                                        row.repsSpinner
                                                .getValue())
                                        .intValue();

                        double exerciseWeight =
                                ((Number)
                                        row.weightSpinner
                                                .getValue())
                                        .doubleValue();

                        record.addExercise(
                                new WorkoutExercise(
                                        exercise,
                                        sets,
                                        reps,
                                        exerciseWeight
                                )
                        );
                    }

                    if (
                            selectedDate.equals(
                                    LocalDate.now()
                            )
                                    &&
                            !record
                                    .getExercises()
                                    .isEmpty()
                    ) {

                        WorkoutExercise first =
                                record
                                        .getExercises()
                                        .get(0);

                        contentPanel
                                .updateFitnessData(
                                        first.getName(),
                                        first.getReps(),
                                        first.getSets(),
                                        steps
                                );
                    }

                    new DailyRecordDAO().save(loggedInUser.getUserId(), record);
                    showSaved(
                            selectedDate
                    );
                }
        );

        closeButton.addActionListener(
                e -> dispose()
        );

        JPanel buttons =
                createButtonPanel();

        buttons.add(
                closeButton
        );

        buttons.add(
                saveButton
        );

        page.add(
                header,
                BorderLayout.NORTH
        );

        JScrollPane pageScroll =
                new JScrollPane(
                        form
                );

        pageScroll.setBorder(
                null
        );

        pageScroll
                .getVerticalScrollBar()
                .setUnitIncrement(
                        14
                );

        page.add(
                pageScroll,
                BorderLayout.CENTER
        );

        page.add(
                buttons,
                BorderLayout.SOUTH
        );

        add(
                page
        );

        loadDay.run();

        setVisible(
                true
        );
    }

    // =====================================================
    // HEALTH
    // =====================================================

    private void buildHealthWindow(
            ContentPanel contentPanel
    ) {

        setupWindow(
                "Log Health",
                650,
                560
        );

        JPanel page =
                createPage();

        JLabel dateLabel =
                createDateLabel();

        JPanel navigator =
                createDateNavigator(
                        dateLabel
                );

        JButton viewWeekButton =
                createSmallButton(
                        "View This Week"
                );

        JPanel header =
                createHeader(
                        "Log Health",
                        "Record daily nutrition, sleep, and weight.",
                        navigator,
                        viewWeekButton
                );

        JPanel card =
                createCard();

        card.setLayout(
                new GridLayout(
                        4,
                        2,
                        12,
                        10
                )
        );

        JSpinner caloriesSpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                2000,
                                0,
                                10000,
                                50
                        )
                );

        JSpinner proteinSpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                100,
                                0,
                                500,
                                5
                        )
                );

        JSpinner sleepSpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                8.0,
                                0.0,
                                24.0,
                                0.5
                        )
                );

        JSpinner weightSpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                150.0,
                                50.0,
                                1000.0,
                                0.5
                        )
                );

        card.add(
                createFieldLabel(
                        "Calories"
                )
        );

        card.add(
                caloriesSpinner
        );

        card.add(
                createFieldLabel(
                        "Protein (grams)"
                )
        );

        card.add(
                proteinSpinner
        );

        card.add(
                createFieldLabel(
                        "Sleep (hours)"
                )
        );

        card.add(
                sleepSpinner
        );

        card.add(
                createFieldLabel(
                        "Weight (lbs)"
                )
        );

        card.add(
                weightSpinner
        );

        Runnable loadDay =
                () -> {

                    dateLabel.setText(
                            selectedDate.format(
                                    dateFormat
                            )
                    );

                    DailyRecord record =
                            loggedInUser
                                    .getDailyRecord(
                                            selectedDate
                                    );

                    if (
                            record
                                    ==
                            null
                    ) {

                        caloriesSpinner
                                .setValue(
                                        2000
                                );

                        proteinSpinner
                                .setValue(
                                        100
                                );

                        sleepSpinner
                                .setValue(
                                        8.0
                                );

                        weightSpinner
                                .setValue(
                                        150.0
                                );

                        return;
                    }

                    caloriesSpinner
                            .setValue(
                                    record
                                            .getCalories()
                            );

                    proteinSpinner
                            .setValue(
                                    record
                                            .getProtein()
                            );

                    if (
                            record.getSleepHours()
                                    >
                            0
                    ) {

                        sleepSpinner
                                .setValue(
                                        record
                                                .getSleepHours()
                                );
                    }

                    if (
                            record.getWeight()
                                    >=
                            50
                    ) {

                        weightSpinner
                                .setValue(
                                        record
                                                .getWeight()
                                );
                    }
                };

        attachDateNavigation(
                navigator,
                loadDay
        );

        viewWeekButton.addActionListener(
                e -> new WeeklyHistoryWindow(
                        loggedInUser,
                        selectedDate
                )
        );

        JButton closeButton =
                createSecondaryButton(
                        "Close"
                );

        JButton saveButton =
                createPrimaryButton(
                        "Save Day"
                );

        closeButton.addActionListener(
                e -> dispose()
        );

        saveButton.addActionListener(
                e -> {

                    DailyRecord record =
                            loggedInUser
                                    .getOrCreateDailyRecord(
                                            selectedDate
                                    );

                    int calories =
                            ((Number)
                                    caloriesSpinner
                                            .getValue())
                                    .intValue();

                    int protein =
                            ((Number)
                                    proteinSpinner
                                            .getValue())
                                    .intValue();

                    double sleep =
                            ((Number)
                                    sleepSpinner
                                            .getValue())
                                    .doubleValue();

                    double weight =
                            ((Number)
                                    weightSpinner
                                            .getValue())
                                    .doubleValue();

                    record.setCalories(
                            calories
                    );

                    record.setProtein(
                            protein
                    );

                    record.setSleepHours(
                            sleep
                    );

                    record.setWeight(
                            weight
                    );

                    if (
                            selectedDate.equals(
                                    LocalDate.now()
                            )
                    ) {

                        contentPanel
                                .updateHealthData(
                                        calories,
                                        sleep,
                                        weight
                                );
                    }

                    new DailyRecordDAO().save(loggedInUser.getUserId(), record);
                    showSaved(
                            selectedDate
                    );
                }
        );

        JPanel buttons =
                createButtonPanel();

        buttons.add(
                closeButton
        );

        buttons.add(
                saveButton
        );

        page.add(
                header,
                BorderLayout.NORTH
        );

        JPanel center =
                new JPanel(
                        new BorderLayout()
                );

        center.setOpaque(
                false
        );

        center.setBorder(
                new EmptyBorder(
                        12,
                        0,
                        12,
                        0
                )
        );

        center.add(
                card,
                BorderLayout.NORTH
        );

        page.add(
                center,
                BorderLayout.CENTER
        );

        page.add(
                buttons,
                BorderLayout.SOUTH
        );

        add(
                page
        );

        loadDay.run();

        setVisible(
                true
        );
    }

    // =====================================================
    // MEASUREMENTS
    // =====================================================

    private void buildMeasurementsWindow(
            ContentPanel contentPanel
    ) {

        setupWindow(
                "Log Measurements",
                650,
                560
        );

        JPanel page =
                createPage();

        JLabel dateLabel =
                createDateLabel();

        JPanel navigator =
                createDateNavigator(
                        dateLabel
                );

        JButton viewWeekButton =
                createSmallButton(
                        "View This Week"
                );

        JPanel header =
                createHeader(
                        "Log Measurements",
                        "Record body measurements for each day.",
                        navigator,
                        viewWeekButton
                );

        JPanel card =
                createCard();

        card.setLayout(
                new GridLayout(
                        4,
                        2,
                        12,
                        10
                )
        );

        JSpinner bodyFatSpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                20.0,
                                0.0,
                                70.0,
                                0.1
                        )
                );

        JSpinner chestSpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                40.0,
                                20.0,
                                100.0,
                                0.1
                        )
                );

        JSpinner abdomenSpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                35.0,
                                15.0,
                                100.0,
                                0.1
                        )
                );

        JSpinner thighSpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                22.0,
                                10.0,
                                60.0,
                                0.1
                        )
                );

        card.add(
                createFieldLabel(
                        "Body Fat (%)"
                )
        );

        card.add(
                bodyFatSpinner
        );

        card.add(
                createFieldLabel(
                        "Chest (in)"
                )
        );

        card.add(
                chestSpinner
        );

        card.add(
                createFieldLabel(
                        "Abdomen (in)"
                )
        );

        card.add(
                abdomenSpinner
        );

        card.add(
                createFieldLabel(
                        "Thigh (in)"
                )
        );

        card.add(
                thighSpinner
        );

        Runnable loadDay =
                () -> {

                    dateLabel.setText(
                            selectedDate.format(
                                    dateFormat
                            )
                    );

                    DailyRecord record =
                            loggedInUser
                                    .getDailyRecord(
                                            selectedDate
                                    );

                    if (
                            record
                                    ==
                            null
                    ) {

                        bodyFatSpinner
                                .setValue(
                                        20.0
                                );

                        chestSpinner
                                .setValue(
                                        40.0
                                );

                        abdomenSpinner
                                .setValue(
                                        35.0
                                );

                        thighSpinner
                                .setValue(
                                        22.0
                                );

                        return;
                    }

                    if (
                            record.getBodyFat()
                                    >
                            0
                    ) {

                        bodyFatSpinner
                                .setValue(
                                        record
                                                .getBodyFat()
                                );
                    }

                    if (
                            record.getChest()
                                    >=
                            20
                    ) {

                        chestSpinner
                                .setValue(
                                        record
                                                .getChest()
                                );
                    }

                    if (
                            record.getAbdomen()
                                    >=
                            15
                    ) {

                        abdomenSpinner
                                .setValue(
                                        record
                                                .getAbdomen()
                                );
                    }

                    if (
                            record.getThigh()
                                    >=
                            10
                    ) {

                        thighSpinner
                                .setValue(
                                        record
                                                .getThigh()
                                );
                    }
                };

        attachDateNavigation(
                navigator,
                loadDay
        );

        viewWeekButton.addActionListener(
                e -> new WeeklyHistoryWindow(
                        loggedInUser,
                        selectedDate
                )
        );

        JButton closeButton =
                createSecondaryButton(
                        "Close"
                );

        JButton saveButton =
                createPrimaryButton(
                        "Save Day"
                );

        closeButton.addActionListener(
                e -> dispose()
        );

        saveButton.addActionListener(
                e -> {

                    DailyRecord record =
                            loggedInUser
                                    .getOrCreateDailyRecord(
                                            selectedDate
                                    );

                    double bodyFat =
                            ((Number)
                                    bodyFatSpinner
                                            .getValue())
                                    .doubleValue();

                    double chest =
                            ((Number)
                                    chestSpinner
                                            .getValue())
                                    .doubleValue();

                    double abdomen =
                            ((Number)
                                    abdomenSpinner
                                            .getValue())
                                    .doubleValue();

                    double thigh =
                            ((Number)
                                    thighSpinner
                                            .getValue())
                                    .doubleValue();

                    record.setBodyFat(
                            bodyFat
                    );

                    record.setChest(
                            chest
                    );

                    record.setAbdomen(
                            abdomen
                    );

                    record.setThigh(
                            thigh
                    );

                    if (
                            selectedDate.equals(
                                    LocalDate.now()
                            )
                    ) {

                        contentPanel
                                .updateMeasurementsData(
                                        bodyFat,
                                        chest,
                                        abdomen,
                                        thigh
                                );
                    }

                    new DailyRecordDAO().save(loggedInUser.getUserId(), record);
                    showSaved(
                            selectedDate
                    );
                }
        );

        JPanel buttons =
                createButtonPanel();

        buttons.add(
                closeButton
        );

        buttons.add(
                saveButton
        );

        page.add(
                header,
                BorderLayout.NORTH
        );

        JPanel center =
                new JPanel(
                        new BorderLayout()
                );

        center.setOpaque(
                false
        );

        center.setBorder(
                new EmptyBorder(
                        12,
                        0,
                        12,
                        0
                )
        );

        center.add(
                card,
                BorderLayout.NORTH
        );

        page.add(
                center,
                BorderLayout.CENTER
        );

        page.add(
                buttons,
                BorderLayout.SOUTH
        );

        add(
                page
        );

        loadDay.run();

        setVisible(
                true
        );
    }

    // =====================================================
    // EXERCISE OPTIONS
    // =====================================================

    private void refreshExerciseOptions(
            List<ExerciseRow> rows,
            String primary,
            String secondary
    ) {

        Set<String> exercises =
                new LinkedHashSet<>();

        exercises.add(
                "Select exercise..."
        );

        exercises.addAll(
                getExercisesForFocus(
                        primary
                )
        );

        if (
                secondary
                        !=
                null
                        &&
                !"None".equals(
                        secondary
                )
        ) {

            exercises.addAll(
                    getExercisesForFocus(
                            secondary
                    )
            );
        }

        List<String> options =
                new ArrayList<>(
                        exercises
                );

        for (
                ExerciseRow row
                :
                rows
        ) {

            row.setOptions(
                    options
            );
        }
    }

    private List<String>
    getExercisesForFocus(
            String focus
    ) {

        List<String> result =
                new ArrayList<>();

        if (
                focus
                        ==
                null
                        ||
                focus.startsWith(
                        "Select"
                )
        ) {

            return result;
        }

        switch (
                focus
        ) {

            case "Back":
                result.add(
                        "Lat Pulldown"
                );
                result.add(
                        "Seated Cable Row"
                );
                result.add(
                        "Barbell Row"
                );
                result.add(
                        "Dumbbell Row"
                );
                result.add(
                        "Pull Ups"
                );
                result.add(
                        "T-Bar Row"
                );
                break;

            case "Chest":
                result.add(
                        "Bench Press"
                );
                result.add(
                        "Incline Bench Press"
                );
                result.add(
                        "Chest Press"
                );
                result.add(
                        "Chest Fly"
                );
                result.add(
                        "Push Ups"
                );
                break;

            case "Legs":
                result.add(
                        "Squat"
                );
                result.add(
                        "Leg Press"
                );
                result.add(
                        "Romanian Deadlift"
                );
                result.add(
                        "Lunges"
                );
                result.add(
                        "Leg Extension"
                );
                result.add(
                        "Leg Curl"
                );
                result.add(
                        "Calf Raises"
                );
                break;

            case "Shoulders":
                result.add(
                        "Shoulder Press"
                );
                result.add(
                        "Lateral Raise"
                );
                result.add(
                        "Front Raise"
                );
                result.add(
                        "Rear Delt Fly"
                );
                result.add(
                        "Upright Row"
                );
                break;

            case "Biceps":
                result.add(
                        "Bicep Curl"
                );
                result.add(
                        "Hammer Curl"
                );
                result.add(
                        "Preacher Curl"
                );
                result.add(
                        "Cable Curl"
                );
                result.add(
                        "Incline Dumbbell Curl"
                );
                break;

            case "Triceps":
                result.add(
                        "Tricep Pushdown"
                );
                result.add(
                        "Tricep Extension"
                );
                result.add(
                        "Skull Crushers"
                );
                result.add(
                        "Close Grip Bench Press"
                );
                result.add(
                        "Dips"
                );
                break;

            case "Arms":
                result.addAll(
                        getExercisesForFocus(
                                "Biceps"
                        )
                );

                result.addAll(
                        getExercisesForFocus(
                                "Triceps"
                        )
                );
                break;

            case "Core":
                result.add(
                        "Crunches"
                );
                result.add(
                        "Plank"
                );
                result.add(
                        "Leg Raises"
                );
                result.add(
                        "Russian Twists"
                );
                result.add(
                        "Cable Crunch"
                );
                break;

            case "Cardio":
                result.add(
                        "Walking"
                );
                result.add(
                        "Running"
                );
                result.add(
                        "Cycling"
                );
                result.add(
                        "Stair Climber"
                );
                result.add(
                        "Elliptical"
                );
                break;

            case "Full Body":
                result.add(
                        "Squat"
                );
                result.add(
                        "Deadlift"
                );
                result.add(
                        "Bench Press"
                );
                result.add(
                        "Shoulder Press"
                );
                result.add(
                        "Lat Pulldown"
                );
                result.add(
                        "Walking"
                );
                break;
        }

        return result;
    }

    private void clearExerciseRows(
            List<ExerciseRow> rows
    ) {

        for (
                ExerciseRow row
                :
                rows
        ) {

            row.exerciseBox
                    .setSelectedIndex(
                            0
                    );

            row.setsSpinner
                    .setValue(
                            3
                    );

            row.repsSpinner
                    .setValue(
                            10
                    );

            row.weightSpinner
                    .setValue(
                            0.0
                    );
        }
    }

    // =====================================================
    // DATE NAVIGATION
    // =====================================================

    private JPanel createDateNavigator(
            JLabel dateLabel
    ) {

        JPanel panel =
                new JPanel(
                        new BorderLayout(
                                8,
                                0
                        )
                );

        panel.setOpaque(
                false
        );

        JButton previous =
                createArrowButton(
                        "←"
                );

        JButton next =
                createArrowButton(
                        "→"
                );

        panel.add(
                previous,
                BorderLayout.WEST
        );

        panel.add(
                dateLabel,
                BorderLayout.CENTER
        );

        panel.add(
                next,
                BorderLayout.EAST
        );

        return panel;
    }

    private void attachDateNavigation(
            JPanel navigator,
            Runnable loadDay
    ) {

        JButton previous =
                (JButton)
                        navigator
                                .getComponent(
                                        0
                                );

        JButton next =
                (JButton)
                        navigator
                                .getComponent(
                                        2
                                );

        previous.addActionListener(
                e -> {

                    selectedDate =
                            selectedDate
                                    .minusDays(
                                            1
                                    );

                    loadDay.run();
                }
        );

        next.addActionListener(
                e -> {

                    selectedDate =
                            selectedDate
                                    .plusDays(
                                            1
                                    );

                    loadDay.run();
                }
        );
    }

    private JLabel createDateLabel() {

        JLabel label =
                new JLabel(
                        selectedDate.format(
                                dateFormat
                        ),
                        SwingConstants.CENTER
                );

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        label.setForeground(
                NAVY
        );

        return label;
    }

    // =====================================================
    // UI HELPERS
    // =====================================================

    private JPanel createPage() {

        JPanel panel =
                new JPanel(
                        new BorderLayout(
                                0,
                                10
                        )
                );

        panel.setBackground(
                PAGE_BACKGROUND
        );

        panel.setBorder(
                new EmptyBorder(
                        18,
                        22,
                        18,
                        22
                )
        );

        return panel;
    }

    private JPanel createHeader(
            String titleText,
            String subtitleText,
            JPanel navigator,
            JButton historyButton
    ) {

        JPanel header =
                new JPanel();

        header.setOpaque(
                false
        );

        header.setLayout(
                new BoxLayout(
                        header,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel title =
                new JLabel(
                        titleText
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        25
                )
        );

        title.setForeground(
                NAVY
        );

        JLabel subtitle =
                new JLabel(
                        subtitleText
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

        JPanel dateRow =
                new JPanel(
                        new BorderLayout(
                                12,
                                0
                        )
                );

        dateRow.setOpaque(
                false
        );

        dateRow.add(
                navigator,
                BorderLayout.CENTER
        );

        dateRow.add(
                historyButton,
                BorderLayout.EAST
        );

        header.add(
                title
        );

        header.add(
                Box.createVerticalStrut(
                        3
                )
        );

        header.add(
                subtitle
        );

        header.add(
                Box.createVerticalStrut(
                        12
                )
        );

        header.add(
                dateRow
        );

        return header;
    }

    private JPanel createCard() {

        JPanel panel =
                new JPanel();

        panel.setBackground(
                CARD_BACKGROUND
        );

        panel.setBorder(
                new EmptyBorder(
                        14,
                        14,
                        14,
                        14
                )
        );

        return panel;
    }

    private JLabel createFieldLabel(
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
                        13
                )
        );

        label.setForeground(
                NAVY
        );

        return label;
    }

    private JButton createArrowButton(
            String text
    ) {

        JButton button =
                new JButton(
                        text
                );

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        button.setFocusPainted(
                false
        );

        return button;
    }

    private JButton createSmallButton(
            String text
    ) {

        JButton button =
                new JButton(
                        text
                );

        button.setFocusPainted(
                false
        );

        return button;
    }

    private JPanel createButtonPanel() {

        JPanel panel =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                10,
                                0
                        )
                );

        panel.setOpaque(
                false
        );

        return panel;
    }

    private JButton createPrimaryButton(
            String text
    ) {

        JButton button =
                new JButton(
                        text
                );

        button.setForeground(
                Color.WHITE
        );

        button.setBackground(
                NAVY
        );

        button.setOpaque(
                true
        );

        button.setBorderPainted(
                false
        );

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        button.setPreferredSize(
                new Dimension(
                        0,
                        42
                )
        );

        return button;
    }

    private JButton createSecondaryButton(
            String text
    ) {

        JButton button =
                new JButton(
                        text
                );

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        button.setPreferredSize(
                new Dimension(
                        0,
                        42
                )
        );

        return button;
    }

    private void setupWindow(
            String title,
            int width,
            int height
    ) {

        setTitle(
                title
        );

        setSize(
                width,
                height
        );

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setResizable(
                false
        );

        setLocationRelativeTo(
                null
        );
    }

    private void showSaved(
            LocalDate date
    ) {

        JOptionPane.showMessageDialog(
                this,
                "Saved "
                        +
                date.format(
                        dateFormat
                )
                        +
                ".",
                "Daily Record Saved",
                JOptionPane
                        .INFORMATION_MESSAGE
        );
    }

    private void showWarning(
            String message
    ) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Missing Information",
                JOptionPane
                        .WARNING_MESSAGE
        );
    }

    private void showError(
            String message
    ) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Invalid Information",
                JOptionPane
                        .ERROR_MESSAGE
        );
    }

    // =====================================================
    // EXERCISE ROW
    // =====================================================

    private static class ExerciseRow {

        private final JPanel panel;

        private final JLabel numberLabel;

        private final JComboBox<String>
                exerciseBox;

        private final JSpinner
                setsSpinner;

        private final JSpinner
                repsSpinner;

        private final JSpinner
                weightSpinner;

        ExerciseRow(
                int number
        ) {

            panel =
                    new JPanel(
                            new FlowLayout(
                                    FlowLayout.LEFT,
                                    8,
                                    4
                            )
                    );

            panel.setOpaque(
                    false
            );

            numberLabel =
                    new JLabel(
                            number
                                    +
                            "."
                    );

            exerciseBox =
                    new JComboBox<>();

            exerciseBox
                    .setPreferredSize(
                            new Dimension(
                                    240,
                                    34
                            )
                    );

            setsSpinner =
                    new JSpinner(
                            new SpinnerNumberModel(
                                    3,
                                    1,
                                    20,
                                    1
                            )
                    );

            repsSpinner =
                    new JSpinner(
                            new SpinnerNumberModel(
                                    10,
                                    1,
                                    100,
                                    1
                            )
                    );

            weightSpinner =
                    new JSpinner(
                            new SpinnerNumberModel(
                                    0.0,
                                    0.0,
                                    2000.0,
                                    5.0
                            )
                    );

            setsSpinner
                    .setPreferredSize(
                            new Dimension(
                                    55,
                                    34
                            )
                    );

            repsSpinner
                    .setPreferredSize(
                            new Dimension(
                                    55,
                                    34
                            )
                    );

            weightSpinner
                    .setPreferredSize(
                            new Dimension(
                                    70,
                                    34
                            )
                    );

            panel.add(
                    numberLabel
            );

            panel.add(
                    exerciseBox
            );

            panel.add(
                    new JLabel(
                            "Sets"
                    )
            );

            panel.add(
                    setsSpinner
            );

            panel.add(
                    new JLabel(
                            "Reps"
                    )
            );

            panel.add(
                    repsSpinner
            );

            panel.add(
                    new JLabel(
                            "Wt"
                    )
            );

            panel.add(
                    weightSpinner
            );
        }

        void setOptions(
                List<String> options
        ) {

            Object previous =
                    exerciseBox
                            .getSelectedItem();

            exerciseBox
                    .removeAllItems();

            for (
                    String option
                    :
                    options
            ) {

                exerciseBox
                        .addItem(
                                option
                        );
            }

            if (
                    previous
                            !=
                    null
                            &&
                    options.contains(
                            previous
                                    .toString()
                    )
            ) {

                exerciseBox
                        .setSelectedItem(
                                previous
                        );

            } else {

                exerciseBox
                        .setSelectedIndex(
                                0
                        );
            }
        }
    }
}