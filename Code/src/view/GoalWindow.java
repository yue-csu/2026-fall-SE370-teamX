package view;

import model.Goal;
import model.User;
import model.UserProfile;

import service.RecommendationService;
import service.RecommendationService.GoalRecommendation;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class GoalWindow extends JFrame {

    private static final Color NAVY =
            new Color(11, 31, 58);

    private static final Color PAGE_BACKGROUND =
            new Color(244, 247, 251);

    private static final Color TEXT_MUTED =
            new Color(112, 123, 138);

    private static final Color LIGHT_BLUE =
            new Color(235, 242, 250);

    private final User loggedInUser;

    private final RecommendationService
            recommendationService;

    private JComboBox<String> fitnessGoalBox;

    private JTextField stepsField;
    private JTextField caloriesField;
    private JTextField proteinField;
    private JTextField targetWeightField;

    private JSpinner weeklyWorkoutSpinner;

    private JLabel recommendationInfoLabel;
    private JLabel currentWeightLabel;

    public GoalWindow(
            User loggedInUser
    ) {

        this.loggedInUser =
                loggedInUser;

        recommendationService =
                new RecommendationService();

        buildWindow();

        loadExistingGoals();

        addGoalListener();

        setVisible(true);
    }

    // =====================================================
    // WINDOW
    // =====================================================

    private void buildWindow() {

        setTitle(
                "Fitness Goals"
        );

        setSize(
                660,
                720
        );

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setResizable(false);

        setLocationRelativeTo(null);

        JPanel page =
                new JPanel(
                        new BorderLayout(
                                0,
                                14
                        )
                );

        page.setBackground(
                PAGE_BACKGROUND
        );

        page.setBorder(
                new EmptyBorder(
                        22,
                        28,
                        22,
                        28
                )
        );

        // HEADER

        page.add(
                createHeader(),
                BorderLayout.NORTH
        );

        // SCROLLABLE CONTENT

        JPanel content =
                createContent();

        JScrollPane scrollPane =
                new JScrollPane(
                        content
                );

        scrollPane.setBorder(null);

        scrollPane.setBackground(
                PAGE_BACKGROUND
        );

        scrollPane
                .getViewport()
                .setBackground(
                        PAGE_BACKGROUND
                );

        scrollPane
                .getVerticalScrollBar()
                .setUnitIncrement(
                        14
                );

        scrollPane.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );

        page.add(
                scrollPane,
                BorderLayout.CENTER
        );

        // BUTTONS

        page.add(
                createButtons(),
                BorderLayout.SOUTH
        );

        add(page);
    }

    // =====================================================
    // HEADER
    // =====================================================

    private JPanel createHeader() {

        JPanel header =
                new JPanel();

        header.setOpaque(false);

        header.setLayout(
                new BoxLayout(
                        header,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel title =
                new JLabel(
                        "Your Fitness Goals"
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        26
                )
        );

        title.setForeground(
                NAVY
        );

        JLabel subtitle =
                new JLabel(
                        "Choose your main goal and we'll suggest personalized daily targets."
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

        header.add(title);

        header.add(
                Box.createVerticalStrut(
                        4
                )
        );

        header.add(subtitle);

        return header;
    }

    // =====================================================
    // CONTENT
    // =====================================================

    private JPanel createContent() {

        JPanel content =
                new JPanel();

        content.setOpaque(false);

        content.setLayout(
                new BoxLayout(
                        content,
                        BoxLayout.Y_AXIS
                )
        );

        // =================================================
        // MAIN FITNESS GOAL
        // =================================================

        JPanel goalCard =
                createCard();

        goalCard.setLayout(
                new BoxLayout(
                        goalCard,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel goalLabel =
                createFieldLabel(
                        "Main Fitness Goal"
                );

        goalLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        String[] goals = {
                "Select goal...",
                "Lose Weight",
                "Build Muscle",
                "Maintain Weight"
        };

        fitnessGoalBox =
                new JComboBox<>(
                        goals
                );

        fitnessGoalBox.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        40
                )
        );

        fitnessGoalBox.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        goalCard.add(
                goalLabel
        );

        goalCard.add(
                Box.createVerticalStrut(
                        8
                )
        );

        goalCard.add(
                fitnessGoalBox
        );

        content.add(
                goalCard
        );

        content.add(
                Box.createVerticalStrut(
                        12
                )
        );

        // =================================================
        // RECOMMENDATION INFO
        // =================================================

        JPanel recommendationCard =
                new JPanel(
                        new BorderLayout()
                );

        recommendationCard.setBackground(
                LIGHT_BLUE
        );

        recommendationCard.setBorder(
                new EmptyBorder(
                        14,
                        16,
                        14,
                        16
                )
        );

        recommendationCard.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        90
                )
        );

        recommendationCard.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        recommendationInfoLabel =
                new JLabel(
                        "<html>"
                                +
                        "<b>Personalized Recommendations</b><br>"
                                +
                        "Choose a fitness goal to calculate suggested targets."
                                +
                        "</html>"
                );

        recommendationInfoLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        recommendationInfoLabel.setForeground(
                NAVY
        );

        recommendationCard.add(
                recommendationInfoLabel,
                BorderLayout.CENTER
        );

        content.add(
                recommendationCard
        );

        content.add(
                Box.createVerticalStrut(
                        12
                )
        );

        // =================================================
        // RECOMMENDED TARGETS
        // =================================================

        JPanel targetsCard =
                createCard();

        targetsCard.setLayout(
                new BoxLayout(
                        targetsCard,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel targetsTitle =
                new JLabel(
                        "Recommended Daily Targets"
                );

        targetsTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        targetsTitle.setForeground(
                NAVY
        );

        targetsTitle.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        targetsCard.add(
                targetsTitle
        );

        targetsCard.add(
                Box.createVerticalStrut(
                        15
                )
        );

        stepsField =
                createTextField();

        targetsCard.add(
                createFieldGroup(
                        "Daily Step Goal",
                        stepsField
                )
        );

        targetsCard.add(
                Box.createVerticalStrut(
                        12
                )
        );

        caloriesField =
                createTextField();

        targetsCard.add(
                createFieldGroup(
                        "Daily Calorie Goal",
                        caloriesField
                )
        );

        targetsCard.add(
                Box.createVerticalStrut(
                        12
                )
        );

        proteinField =
                createTextField();

        targetsCard.add(
                createFieldGroup(
                        "Daily Protein Goal (grams)",
                        proteinField
                )
        );

        targetsCard.add(
                Box.createVerticalStrut(
                        12
                )
        );

        weeklyWorkoutSpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                4,
                                1,
                                14,
                                1
                        )
                );

        weeklyWorkoutSpinner.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        38
                )
        );

        targetsCard.add(
                createFieldGroup(
                        "Weekly Workout Goal",
                        weeklyWorkoutSpinner
                )
        );

        content.add(
                targetsCard
        );

        content.add(
                Box.createVerticalStrut(
                        12
                )
        );

        // =================================================
        // TARGET WEIGHT
        // =================================================

        JPanel targetCard =
                createCard();

        targetCard.setLayout(
                new BoxLayout(
                        targetCard,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel targetTitle =
                new JLabel(
                        "Target Weight"
                );

        targetTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        targetTitle.setForeground(
                NAVY
        );

        targetTitle.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        currentWeightLabel =
                new JLabel(
                        getCurrentWeightText()
                );

        currentWeightLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        currentWeightLabel.setForeground(
                TEXT_MUTED
        );

        currentWeightLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel targetHelp =
                new JLabel(
                        "<html>"
                                +
                        "Choose the weight you want to work toward. "
                                +
                        "The app will recommend daily targets based on "
                                +
                        "your main fitness goal."
                                +
                        "</html>"
                );

        targetHelp.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        targetHelp.setForeground(
                TEXT_MUTED
        );

        targetHelp.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        targetWeightField =
                createTextField();

        targetCard.add(
                targetTitle
        );

        targetCard.add(
                Box.createVerticalStrut(
                        5
                )
        );

        targetCard.add(
                currentWeightLabel
        );

        targetCard.add(
                Box.createVerticalStrut(
                        5
                )
        );

        targetCard.add(
                targetHelp
        );

        targetCard.add(
                Box.createVerticalStrut(
                        12
                )
        );

        targetCard.add(
                createFieldGroup(
                        "Target Weight (lbs)",
                        targetWeightField
                )
        );

        content.add(
                targetCard
        );

        content.add(
                Box.createVerticalStrut(
                        10
                )
        );

        return content;
    }

    // =====================================================
    // FIELD GROUP
    // =====================================================

    private JPanel createFieldGroup(
            String labelText,
            JComponent component
    ) {

        JPanel group =
                new JPanel();

        group.setOpaque(false);

        group.setLayout(
                new BoxLayout(
                        group,
                        BoxLayout.Y_AXIS
                )
        );

        group.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        group.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        75
                )
        );

        JLabel label =
                createFieldLabel(
                        labelText
                );

        label.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        component.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        group.add(
                label
        );

        group.add(
                Box.createVerticalStrut(
                        6
                )
        );

        group.add(
                component
        );

        return group;
    }

    // =====================================================
    // RECOMMENDATION LISTENER
    // =====================================================

    private void addGoalListener() {

        fitnessGoalBox.addActionListener(
                e -> {

                    if (
                            fitnessGoalBox
                                    .getSelectedIndex()
                                    ==
                            0
                    ) {

                        return;
                    }

                    calculateRecommendations();
                }
        );
    }

    // =====================================================
    // CALCULATE
    // =====================================================

    private void calculateRecommendations() {

        UserProfile profile =
                loggedInUser
                        .getProfile();

        if (
                profile == null
        ) {

            recommendationInfoLabel.setText(
                    "<html>"
                            +
                    "<b>Profile Required</b><br>"
                            +
                    "Complete your profile before generating personalized targets."
                            +
                    "</html>"
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Complete your profile first using the settings menu.",
                    "Profile Required",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String fitnessGoal =
                (String)
                        fitnessGoalBox
                                .getSelectedItem();

        GoalRecommendation recommendation =
                recommendationService
                        .calculateGoals(
                                profile,
                                fitnessGoal
                        );

        stepsField.setText(
                String.valueOf(
                        recommendation
                                .getDailySteps()
                )
        );

        caloriesField.setText(
                String.valueOf(
                        recommendation
                                .getDailyCalories()
                )
        );

        proteinField.setText(
                String.valueOf(
                        recommendation
                                .getDailyProtein()
                )
        );

        weeklyWorkoutSpinner.setValue(
                recommendation
                        .getWeeklyWorkouts()
        );

        recommendationInfoLabel.setText(
                "<html>"
                        +
                "<b>"
                        +
                fitnessGoal
                        +
                " recommendations generated.</b><br>"
                        +
                "These are suggested starting targets based on "
                        +
                "your profile and activity level. You can edit them."
                        +
                "</html>"
        );
    }

    // =====================================================
    // CURRENT WEIGHT
    // =====================================================

    private String getCurrentWeightText() {

        UserProfile profile =
                loggedInUser
                        .getProfile();

        if (
                profile == null
        ) {

            return "Current weight: profile not completed";
        }

        return String.format(
                "Current weight: %.1f lbs",
                profile.getWeight()
        );
    }

    // =====================================================
    // LOAD GOALS
    // =====================================================

    private void loadExistingGoals() {

        Goal goal =
                loggedInUser
                        .getGoal();

        if (
                goal == null
        ) {

            return;
        }

        if (
                goal.getFitnessGoal()
                        !=
                null
        ) {

            fitnessGoalBox.setSelectedItem(
                    goal.getFitnessGoal()
            );
        }

        if (
                goal.getDailyStepGoal()
                        >
                0
        ) {

            stepsField.setText(
                    String.valueOf(
                            goal.getDailyStepGoal()
                    )
            );
        }

        if (
                goal.getDailyCalorieGoal()
                        >
                0
        ) {

            caloriesField.setText(
                    String.valueOf(
                            goal.getDailyCalorieGoal()
                    )
            );
        }

        if (
                goal.getDailyProteinGoal()
                        >
                0
        ) {

            proteinField.setText(
                    String.valueOf(
                            goal.getDailyProteinGoal()
                    )
            );
        }

        if (
                goal.getTargetWeight()
                        >
                0
        ) {

            targetWeightField.setText(
                    String.valueOf(
                            goal.getTargetWeight()
                    )
            );
        }

        if (
                goal.getWeeklyWorkoutGoal()
                        >
                0
        ) {

            weeklyWorkoutSpinner.setValue(
                    goal.getWeeklyWorkoutGoal()
            );
        }
    }

    // =====================================================
    // SAVE
    // =====================================================

    private void saveGoals() {

        if (
                fitnessGoalBox
                        .getSelectedIndex()
                        ==
                0
        ) {

            showError(
                    "Choose your main fitness goal."
            );

            return;
        }

        if (
                loggedInUser
                        .getProfile()
                        ==
                null
        ) {

            showError(
                    "Complete your profile first."
            );

            return;
        }

        try {

            int steps =
                    Integer.parseInt(
                            stepsField
                                    .getText()
                                    .trim()
                                    .replace(
                                            ",",
                                            ""
                                    )
                    );

            int calories =
                    Integer.parseInt(
                            caloriesField
                                    .getText()
                                    .trim()
                                    .replace(
                                            ",",
                                            ""
                                    )
                    );

            int protein =
                    Integer.parseInt(
                            proteinField
                                    .getText()
                                    .trim()
                                    .replace(
                                            ",",
                                            ""
                                    )
                    );

            double targetWeight =
                    Double.parseDouble(
                            targetWeightField
                                    .getText()
                                    .trim()
                    );

            int weeklyWorkouts =
                    ((Number)
                            weeklyWorkoutSpinner
                                    .getValue())
                            .intValue();

            if (
                    steps <= 0
                            ||
                    calories <= 0
                            ||
                    protein <= 0
                            ||
                    targetWeight <= 0
            ) {

                showError(
                        "All goal values must be greater than zero."
                );

                return;
            }

            Goal goal =
                    loggedInUser
                            .getGoal();

            if (
                    goal == null
            ) {

                goal =
                        new Goal(
                                loggedInUser
                                        .getUserId()
                        );

                loggedInUser.setGoal(
                        goal
                );
            }

            goal.setFitnessGoal(
                    (String)
                            fitnessGoalBox
                                    .getSelectedItem()
            );

            goal.setDailyStepGoal(
                    steps
            );

            goal.setDailyCalorieGoal(
                    calories
            );

            goal.setDailyProteinGoal(
                    protein
            );

            goal.setTargetWeight(
                    targetWeight
            );

            goal.setWeeklyWorkoutGoal(
                    weeklyWorkouts
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Your fitness goals were saved.",
                    "Goals Saved",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (
                NumberFormatException ex
        ) {

            showError(
                    "Enter valid numbers for all goal fields."
            );
        }
    }

    // =====================================================
    // BUTTONS
    // =====================================================

    private JPanel createButtons() {

        JPanel buttons =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                12,
                                0
                        )
                );

        buttons.setOpaque(false);

        JButton closeButton =
                createSecondaryButton(
                        "Close"
                );

        JButton saveButton =
                createPrimaryButton(
                        "Save Goals"
                );

        closeButton.addActionListener(
                e -> dispose()
        );

        saveButton.addActionListener(
                e -> saveGoals()
        );

        buttons.add(
                closeButton
        );

        buttons.add(
                saveButton
        );

        return buttons;
    }

    // =====================================================
    // HELPERS
    // =====================================================

    private JPanel createCard() {

        JPanel panel =
                new JPanel();

        panel.setBackground(
                Color.WHITE
        );

        panel.setBorder(
                new EmptyBorder(
                        16,
                        18,
                        16,
                        18
                )
        );

        panel.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        1000
                )
        );

        panel.setAlignmentX(
                Component.LEFT_ALIGNMENT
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

    private JTextField createTextField() {

        JTextField field =
                new JTextField();

        field.setPreferredSize(
                new Dimension(
                        520,
                        38
                )
        );

        field.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        38
                )
        );

        field.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        return field;
    }

    private JButton createPrimaryButton(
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

        button.setFocusPainted(false);

        return button;
    }

    private void showError(
            String message
    ) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Invalid Goals",
                JOptionPane.ERROR_MESSAGE
        );
    }
}