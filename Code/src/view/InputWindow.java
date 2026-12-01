package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class InputWindow extends JFrame {

    private static final Color NAVY =
            new Color(11, 31, 58);

    private static final Color PAGE_BACKGROUND =
            new Color(244, 247, 251);

    private static final Color TEXT_MUTED =
            new Color(112, 123, 138);

    // FITNESS
    public InputWindow(ContentPanel contentPanel) {
        buildFitnessWindow(contentPanel);
    }

    // HEALTH OR MEASUREMENTS
    public InputWindow(
            ContentPanel contentPanel,
            String formType
    ) {

        if ("health".equalsIgnoreCase(formType)) {

            buildHealthWindow(contentPanel);

        } else if (
                "measurements"
                        .equalsIgnoreCase(formType)
        ) {

            buildMeasurementsWindow(
                    contentPanel
            );
        }
    }

    private String getToday() {

        return LocalDate.now().format(
                DateTimeFormatter.ofPattern(
                        "MMMM d, yyyy"
                )
        );
    }

    // =====================================================
    // FITNESS
    // =====================================================

    private void buildFitnessWindow(
            ContentPanel contentPanel
    ) {

        setupWindow(
                "Log Fitness",
                520,
                560
        );

        JPanel outer =
                createOuterPanel();

        JPanel header =
                createHeader(
                        "Log Fitness",
                        getToday()
                );

        JPanel form =
                createFormPanel();

        GridBagConstraints gbc =
                createConstraints();

        // Exercise
        form.add(
                createFieldLabel(
                        "Exercise"
                ),
                gbc
        );

        gbc.gridy++;

        String[] exercises = {
                "Bench Press",
                "Squat",
                "Deadlift",
                "Shoulder Press",
                "Lat Pulldown",
                "Seated Row",
                "Leg Press",
                "Lunges",
                "Bicep Curl",
                "Tricep Extension"
        };

        JComboBox<String> exerciseBox =
                new JComboBox<>(exercises);

        exerciseBox.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        exerciseBox.setPreferredSize(
                new Dimension(
                        440,
                        40
                )
        );

        gbc.insets =
                new Insets(
                        0,
                        0,
                        20,
                        0
                );

        form.add(
                exerciseBox,
                gbc
        );

        // Reps and Sets
        gbc.gridy++;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        7,
                        0
                );

        form.add(
                createFieldLabel(
                        "Workout Details"
                ),
                gbc
        );

        gbc.gridy++;

        JPanel workoutDetails =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.LEFT,
                                12,
                                0
                        )
                );

        workoutDetails.setOpaque(false);

        workoutDetails.add(
                new JLabel("Reps")
        );

        JSpinner repsSpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                10,
                                1,
                                100,
                                1
                        )
                );

        repsSpinner.setPreferredSize(
                new Dimension(
                        75,
                        38
                )
        );

        workoutDetails.add(
                repsSpinner
        );

        workoutDetails.add(
                Box.createHorizontalStrut(
                        10
                )
        );

        workoutDetails.add(
                new JLabel("Sets")
        );

        JSpinner setsSpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                3,
                                1,
                                20,
                                1
                        )
                );

        setsSpinner.setPreferredSize(
                new Dimension(
                        75,
                        38
                )
        );

        workoutDetails.add(
                setsSpinner
        );

        gbc.insets =
                new Insets(
                        0,
                        0,
                        20,
                        0
                );

        form.add(
                workoutDetails,
                gbc
        );

        // Steps
        gbc.gridy++;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        7,
                        0
                );

        form.add(
                createFieldLabel(
                        "Steps Today"
                ),
                gbc
        );

        gbc.gridy++;

        JTextField stepsField =
                new JTextField();

        stepsField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        stepsField.setPreferredSize(
                new Dimension(
                        440,
                        40
                )
        );

        gbc.insets =
                new Insets(
                        0,
                        0,
                        0,
                        0
                );

        form.add(
                stepsField,
                gbc
        );

        JPanel buttons =
                createButtonPanel();

        JButton cancelButton =
                createSecondaryButton(
                        "Cancel"
                );

        JButton saveButton =
                createPrimaryButton(
                        "Save Fitness"
                );

        cancelButton.addActionListener(
                e -> dispose()
        );

        saveButton.addActionListener(e -> {

            String stepsText =
                    stepsField
                            .getText()
                            .trim()
                            .replace(",", "");

            if (stepsText.isEmpty()) {

                showWarning(
                        "Please enter today's steps."
                );

                return;
            }

            int steps;

            try {

                steps =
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

            if (
                    steps < 0
                            ||
                    steps > 200000
            ) {

                showError(
                        "Enter a step count between 0 and 200,000."
                );

                return;
            }

            String exercise =
                    (String)
                            exerciseBox
                                    .getSelectedItem();

            int reps =
                    (Integer)
                            repsSpinner
                                    .getValue();

            int sets =
                    (Integer)
                            setsSpinner
                                    .getValue();

            contentPanel.updateFitnessData(
                    exercise,
                    reps,
                    sets,
                    steps
            );

            dispose();
        });

        buttons.add(
                cancelButton
        );

        buttons.add(
                saveButton
        );

        outer.add(
                header,
                BorderLayout.NORTH
        );

        outer.add(
                form,
                BorderLayout.CENTER
        );

        outer.add(
                buttons,
                BorderLayout.SOUTH
        );

        add(outer);

        getRootPane()
                .setDefaultButton(
                        saveButton
                );

        setVisible(true);
    }

    // =====================================================
    // HEALTH
    // =====================================================

    private void buildHealthWindow(
            ContentPanel contentPanel
    ) {

        setupWindow(
                "Log Health",
                520,
                540
        );

        JPanel outer =
                createOuterPanel();

        JPanel header =
                createHeader(
                        "Log Health",
                        getToday()
                );

        JPanel form =
                createFormPanel();

        GridBagConstraints gbc =
                createConstraints();

        // Calories
        form.add(
                createFieldLabel(
                        "Calorie Intake"
                ),
                gbc
        );

        gbc.gridy++;

        JSpinner caloriesSpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                2000,
                                0,
                                10000,
                                50
                        )
                );

        styleSpinner(
                caloriesSpinner
        );

        gbc.insets =
                new Insets(
                        0,
                        0,
                        20,
                        0
                );

        form.add(
                caloriesSpinner,
                gbc
        );

        // Sleep
        gbc.gridy++;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        7,
                        0
                );

        form.add(
                createFieldLabel(
                        "Sleep (hours)"
                ),
                gbc
        );

        gbc.gridy++;

        JSpinner sleepSpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                8.0,
                                0.0,
                                24.0,
                                0.5
                        )
                );

        styleSpinner(
                sleepSpinner
        );

        gbc.insets =
                new Insets(
                        0,
                        0,
                        20,
                        0
                );

        form.add(
                sleepSpinner,
                gbc
        );

        // Weight
        gbc.gridy++;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        7,
                        0
                );

        form.add(
                createFieldLabel(
                        "Weight (lbs)"
                ),
                gbc
        );

        gbc.gridy++;

        JSpinner weightSpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                150.0,
                                50.0,
                                1000.0,
                                0.5
                        )
                );

        styleSpinner(
                weightSpinner
        );

        gbc.insets =
                new Insets(
                        0,
                        0,
                        0,
                        0
                );

        form.add(
                weightSpinner,
                gbc
        );

        JPanel buttons =
                createButtonPanel();

        JButton cancelButton =
                createSecondaryButton(
                        "Cancel"
                );

        JButton saveButton =
                createPrimaryButton(
                        "Save Health"
                );

        cancelButton.addActionListener(
                e -> dispose()
        );

        saveButton.addActionListener(e -> {

            int calories =
                    ((Number)
                            caloriesSpinner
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

            contentPanel.updateHealthData(
                    calories,
                    sleep,
                    weight
            );

            dispose();
        });

        buttons.add(
                cancelButton
        );

        buttons.add(
                saveButton
        );

        outer.add(
                header,
                BorderLayout.NORTH
        );

        outer.add(
                form,
                BorderLayout.CENTER
        );

        outer.add(
                buttons,
                BorderLayout.SOUTH
        );

        add(outer);

        getRootPane()
                .setDefaultButton(
                        saveButton
                );

        setVisible(true);
    }

    // =====================================================
    // MEASUREMENTS
    // =====================================================

    private void buildMeasurementsWindow(
            ContentPanel contentPanel
    ) {

        setupWindow(
                "Log Measurements",
                520,
                610
        );

        JPanel outer =
                createOuterPanel();

        JPanel header =
                createHeader(
                        "Log Measurements",
                        getToday()
                );

        JPanel form =
                createFormPanel();

        GridBagConstraints gbc =
                createConstraints();

        // Body Fat
        form.add(
                createFieldLabel(
                        "Body Fat (%)"
                ),
                gbc
        );

        gbc.gridy++;

        JSpinner bodyFatSpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                20.0,
                                0.0,
                                70.0,
                                0.1
                        )
                );

        styleSpinner(
                bodyFatSpinner
        );

        gbc.insets =
                new Insets(
                        0,
                        0,
                        18,
                        0
                );

        form.add(
                bodyFatSpinner,
                gbc
        );

        // Chest
        gbc.gridy++;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        7,
                        0
                );

        form.add(
                createFieldLabel(
                        "Chest (in)"
                ),
                gbc
        );

        gbc.gridy++;

        JSpinner chestSpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                40.0,
                                20.0,
                                100.0,
                                0.1
                        )
                );

        styleSpinner(
                chestSpinner
        );

        gbc.insets =
                new Insets(
                        0,
                        0,
                        18,
                        0
                );

        form.add(
                chestSpinner,
                gbc
        );

        // Abdomen
        gbc.gridy++;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        7,
                        0
                );

        form.add(
                createFieldLabel(
                        "Abdomen (in)"
                ),
                gbc
        );

        gbc.gridy++;

        JSpinner abdomenSpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                35.0,
                                15.0,
                                100.0,
                                0.1
                        )
                );

        styleSpinner(
                abdomenSpinner
        );

        gbc.insets =
                new Insets(
                        0,
                        0,
                        18,
                        0
                );

        form.add(
                abdomenSpinner,
                gbc
        );

        // Thigh
        gbc.gridy++;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        7,
                        0
                );

        form.add(
                createFieldLabel(
                        "Thigh (in)"
                ),
                gbc
        );

        gbc.gridy++;

        JSpinner thighSpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                22.0,
                                10.0,
                                60.0,
                                0.1
                        )
                );

        styleSpinner(
                thighSpinner
        );

        JPanel buttons =
                createButtonPanel();

        JButton cancelButton =
                createSecondaryButton(
                        "Cancel"
                );

        JButton saveButton =
                createPrimaryButton(
                        "Save Measurements"
                );

        cancelButton.addActionListener(
                e -> dispose()
        );

        saveButton.addActionListener(e -> {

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

            contentPanel.updateMeasurementsData(
                    bodyFat,
                    chest,
                    abdomen,
                    thigh
            );

            dispose();
        });

        buttons.add(
                cancelButton
        );

        buttons.add(
                saveButton
        );

        outer.add(
                header,
                BorderLayout.NORTH
        );

        outer.add(
                form,
                BorderLayout.CENTER
        );

        outer.add(
                buttons,
                BorderLayout.SOUTH
        );

        add(outer);

        getRootPane()
                .setDefaultButton(
                        saveButton
                );

        setVisible(true);
    }

    // =====================================================
    // SHARED DESIGN
    // =====================================================

    private void setupWindow(
            String title,
            int width,
            int height
    ) {

        setTitle(title);

        setSize(
                width,
                height
        );

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setLocationRelativeTo(null);

        setResizable(false);
    }

    private JPanel createOuterPanel() {

        JPanel panel =
                new JPanel(
                        new BorderLayout()
                );

        panel.setBackground(
                PAGE_BACKGROUND
        );

        panel.setBorder(
                new EmptyBorder(
                        28,
                        32,
                        30,
                        32
                )
        );

        return panel;
    }

    private JPanel createHeader(
            String titleText,
            String date
    ) {

        JPanel panel =
                new JPanel();

        panel.setOpaque(false);

        panel.setLayout(
                new BoxLayout(
                        panel,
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

        title.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel dateLabel =
                new JLabel(date);

        dateLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        13
                )
        );

        dateLabel.setForeground(
                TEXT_MUTED
        );

        dateLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        panel.add(title);

        panel.add(
                Box.createVerticalStrut(5)
        );

        panel.add(dateLabel);

        return panel;
    }

    private JPanel createFormPanel() {

        JPanel panel =
                new JPanel(
                        new GridBagLayout()
                );

        panel.setOpaque(false);

        panel.setBorder(
                new EmptyBorder(
                        22,
                        0,
                        10,
                        0
                )
        );

        return panel;
    }

    private GridBagConstraints createConstraints() {

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;

        gbc.weightx = 1.0;

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.anchor =
                GridBagConstraints.WEST;

        gbc.insets =
                new Insets(
                        0,
                        0,
                        7,
                        0
                );

        return gbc;
    }

    private JLabel createFieldLabel(
            String text
    ) {

        JLabel label =
                new JLabel(text);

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

    private void styleSpinner(
            JSpinner spinner
    ) {

        spinner.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        spinner.setPreferredSize(
                new Dimension(
                        440,
                        40
                )
        );
    }

    private JPanel createButtonPanel() {

        JPanel panel =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                12,
                                0
                        )
                );

        panel.setOpaque(false);

        return panel;
    }

    private JButton createPrimaryButton(
            String text
    ) {

        JButton button =
                new JButton(text);

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        button.setForeground(
                Color.WHITE
        );

        button.setBackground(
                NAVY
        );

        button.setOpaque(true);

        button.setBorderPainted(false);

        button.setFocusPainted(false);

        button.setPreferredSize(
                new Dimension(
                        0,
                        44
                )
        );

        button.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        return button;
    }

    private JButton createSecondaryButton(
            String text
    ) {

        JButton button =
                new JButton(text);

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        button.setForeground(
                NAVY
        );

        button.setBackground(
                Color.WHITE
        );

        button.setOpaque(true);

        button.setFocusPainted(false);

        button.setBorder(
                BorderFactory.createLineBorder(
                        new Color(
                                200,
                                208,
                                218
                        )
                )
        );

        button.setPreferredSize(
                new Dimension(
                        0,
                        44
                )
        );

        button.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        return button;
    }

    private void showWarning(
            String message
    ) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Missing Information",
                JOptionPane.WARNING_MESSAGE
        );
    }

    private void showError(
            String message
    ) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Invalid Information",
                JOptionPane.ERROR_MESSAGE
        );
    }
}