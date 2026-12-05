package view;

import model.DailyRecord;
import model.Goal;
import model.User;
import dao.UserDAO;
import model.UserProfile;

import service.RecommendationService;
import service.RecommendationService.GoalRecommendation;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.time.DayOfWeek;
import java.time.LocalDate;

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

    private final RecommendationService recommendationService;

    private JComboBox<String> fitnessGoalBox;
    private JComboBox<Integer> weeklyWorkoutBox;

    private JTextField targetWeightField;
    private JTextField stepsField;
    private JTextField caloriesField;
    private JTextField proteinField;

    private JLabel recommendationInfoLabel;
    private JLabel weeklyProgressLabel;
    private JLabel weeklyRemainingLabel;

    private JButton completedWorkoutButton;

    public GoalWindow(
            User loggedInUser
    ) {

        this.loggedInUser =
                loggedInUser;

        this.recommendationService =
                new RecommendationService();

        buildWindow();

        loadExistingGoals();

        updateWeeklyProgress();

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

        page.add(
                createHeader(),
                BorderLayout.NORTH
        );

        JScrollPane scrollPane =
                new JScrollPane(
                        createContent()
                );

        scrollPane.setBorder(null);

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
                        "Choose your fitness goal and target weight to generate suggested targets."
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

        content.add(
                createGoalCard()
        );

        content.add(
                Box.createVerticalStrut(
                        12
                )
        );

        content.add(
                createTargetWeightCard()
        );

        content.add(
                Box.createVerticalStrut(
                        12
                )
        );

        content.add(
                createRecommendationCard()
        );

        content.add(
                Box.createVerticalStrut(
                        12
                )
        );

        content.add(
                createDailyTargetsCard()
        );

        content.add(
                Box.createVerticalStrut(
                        12
                )
        );

        content.add(
                createWeeklyWorkoutCard()
        );

        content.add(
                Box.createVerticalStrut(
                        10
                )
        );

        return content;
    }

    // =====================================================
    // MAIN GOAL
    // =====================================================

    private JPanel createGoalCard() {

        JPanel card =
                createCard();

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel label =
                createFieldLabel(
                        "Main Fitness Goal"
                );

        label.setAlignmentX(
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

        fitnessGoalBox.addActionListener(
                e -> {

                    if (
                            recommendationInfoLabel != null
                                    &&
                            fitnessGoalBox.getSelectedIndex() > 0
                    ) {

                        recommendationInfoLabel.setText(
                                "<html>"
                                        +
                                "<b>Ready to calculate</b><br>"
                                        +
                                "Enter your target weight and click Generate Recommendations."
                                        +
                                "</html>"
                        );
                    }
                }
        );

        card.add(label);

        card.add(
                Box.createVerticalStrut(
                        8
                )
        );

        card.add(
                fitnessGoalBox
        );

        return card;
    }

    // =====================================================
    // TARGET WEIGHT
    // =====================================================

    private JPanel createTargetWeightCard() {

        JPanel card =
                createCard();

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel title =
                createSectionTitle(
                        "Your Target"
                );

        title.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel currentWeight =
                new JLabel(
                        getCurrentWeightText()
                );

        currentWeight.setForeground(
                TEXT_MUTED
        );

        currentWeight.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        currentWeight.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel help =
                new JLabel(
                        "<html>"
                                +
                        "Your target weight is used when calculating "
                                +
                        "your calorie and protein recommendations."
                                +
                        "</html>"
                );

        help.setForeground(
                TEXT_MUTED
        );

        help.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        help.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        targetWeightField =
                createTextField();

        JButton generateButton =
                createPrimaryButton(
                        "Generate Recommendations"
                );

        generateButton.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        generateButton.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        42
                )
        );

        generateButton.addActionListener(
                e -> calculateRecommendations()
        );

        card.add(title);

        card.add(
                Box.createVerticalStrut(
                        5
                )
        );

        card.add(currentWeight);

        card.add(
                Box.createVerticalStrut(
                        4
                )
        );

        card.add(help);

        card.add(
                Box.createVerticalStrut(
                        12
                )
        );

        card.add(
                createFieldGroup(
                        "Target Weight (lbs)",
                        targetWeightField
                )
        );

        card.add(
                Box.createVerticalStrut(
                        12
                )
        );

        card.add(
                generateButton
        );

        return card;
    }

    // =====================================================
    // RECOMMENDATION INFO
    // =====================================================

    private JPanel createRecommendationCard() {

        JPanel card =
                new JPanel(
                        new BorderLayout()
                );

        card.setBackground(
                LIGHT_BLUE
        );

        card.setBorder(
                new EmptyBorder(
                        14,
                        16,
                        14,
                        16
                )
        );

        card.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        95
                )
        );

        card.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        recommendationInfoLabel =
                new JLabel(
                        "<html>"
                                +
                        "<b>Personalized Recommendations</b><br>"
                                +
                        "Choose a goal and target weight to calculate suggested targets."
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

        card.add(
                recommendationInfoLabel,
                BorderLayout.CENTER
        );

        return card;
    }

    // =====================================================
    // DAILY TARGETS
    // =====================================================

    private JPanel createDailyTargetsCard() {

        JPanel card =
                createCard();

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel title =
                createSectionTitle(
                        "Recommended Daily Targets"
                );

        title.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel help =
                new JLabel(
                        "These are suggested starting targets. You can edit them before saving."
                );

        help.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        11
                )
        );

        help.setForeground(
                TEXT_MUTED
        );

        help.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        stepsField =
                createTextField();

        caloriesField =
                createTextField();

        proteinField =
                createTextField();

        card.add(title);

        card.add(
                Box.createVerticalStrut(
                        4
                )
        );

        card.add(help);

        card.add(
                Box.createVerticalStrut(
                        14
                )
        );

        card.add(
                createFieldGroup(
                        "Daily Step Goal",
                        stepsField
                )
        );

        card.add(
                Box.createVerticalStrut(
                        10
                )
        );

        card.add(
                createFieldGroup(
                        "Daily Calorie Goal",
                        caloriesField
                )
        );

        card.add(
                Box.createVerticalStrut(
                        10
                )
        );

        card.add(
                createFieldGroup(
                        "Daily Protein Goal (grams)",
                        proteinField
                )
        );

        return card;
    }

    // =====================================================
    // WEEKLY WORKOUTS
    // =====================================================

    private JPanel createWeeklyWorkoutCard() {

        JPanel card =
                createCard();

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel title =
                createSectionTitle(
                        "Weekly Workouts"
                );

        title.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel goalLabel =
                createFieldLabel(
                        "How many times do you want to work out each week?"
                );

        goalLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        Integer[] workoutOptions = {
                1,
                2,
                3,
                4,
                5,
                6,
                7
        };

        weeklyWorkoutBox =
                new JComboBox<>(
                        workoutOptions
                );

        weeklyWorkoutBox.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        38
                )
        );

        weeklyWorkoutBox.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        weeklyWorkoutBox.addActionListener(
                e -> updateWeeklyProgress()
        );

        JPanel progressBox =
                new JPanel();

        progressBox.setBackground(
                LIGHT_BLUE
        );

        progressBox.setBorder(
                new EmptyBorder(
                        12,
                        14,
                        12,
                        14
                )
        );

        progressBox.setLayout(
                new BoxLayout(
                        progressBox,
                        BoxLayout.Y_AXIS
                )
        );

        progressBox.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        progressBox.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        95
                )
        );

        weeklyProgressLabel =
                new JLabel(
                        "0 / 0 workouts"
                );

        weeklyProgressLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        20
                )
        );

        weeklyProgressLabel.setForeground(
                NAVY
        );

        weeklyRemainingLabel =
                new JLabel(
                        ""
                );

        weeklyRemainingLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        weeklyRemainingLabel.setForeground(
                TEXT_MUTED
        );

        progressBox.add(
                weeklyProgressLabel
        );

        progressBox.add(
                Box.createVerticalStrut(
                        4
                )
        );

        progressBox.add(
                weeklyRemainingLabel
        );

        completedWorkoutButton =
                createPrimaryButton(
                        "✓ Workout Completed Today"
                );

        completedWorkoutButton.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        completedWorkoutButton.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        42
                )
        );

        completedWorkoutButton.addActionListener(
                e -> markWorkoutCompleted()
        );

        card.add(title);

        card.add(
                Box.createVerticalStrut(
                        12
                )
        );

        card.add(goalLabel);

        card.add(
                Box.createVerticalStrut(
                        7
                )
        );

        card.add(
                weeklyWorkoutBox
        );

        card.add(
                Box.createVerticalStrut(
                        14
                )
        );

        card.add(
                progressBox
        );

        card.add(
                Box.createVerticalStrut(
                        12
                )
        );

        card.add(
                completedWorkoutButton
        );

        return card;
    }

    // =====================================================
    // CALCULATE RECOMMENDATIONS
    // =====================================================

    private void calculateRecommendations() {

        UserProfile profile =
                loggedInUser
                        .getProfile();

        if (
                profile == null
        ) {

            showError(
                    "Complete your profile before generating recommendations."
            );

            return;
        }

        if (
                fitnessGoalBox.getSelectedIndex()
                        ==
                0
        ) {

            showError(
                    "Choose your main fitness goal first."
            );

            return;
        }

        String targetText =
                targetWeightField
                        .getText()
                        .trim();

        if (
                targetText.isEmpty()
        ) {

            showError(
                    "Enter your target weight."
            );

            return;
        }

        try {

            double targetWeight =
                    Double.parseDouble(
                            targetText
                    );

            if (
                    targetWeight <= 0
            ) {

                showError(
                        "Target weight must be greater than zero."
                );

                return;
            }

            String fitnessGoal =
                    (String)
                            fitnessGoalBox
                                    .getSelectedItem();

            double currentWeight =
                    profile.getWeight();

            // ---------------------------------------------
            // VALIDATE GOAL VS TARGET
            // ---------------------------------------------

            if (
                    "Lose Weight".equalsIgnoreCase(
                            fitnessGoal
                    )
                            &&
                    targetWeight >= currentWeight
            ) {

                showError(
                        "For Lose Weight, choose a target below your current weight of "
                                +
                        String.format(
                                "%.1f lbs.",
                                currentWeight
                        )
                );

                return;
            }

            if (
                    "Build Muscle".equalsIgnoreCase(
                            fitnessGoal
                    )
                            &&
                    targetWeight <= currentWeight
            ) {

                showError(
                        "For Build Muscle, choose a target above your current weight of "
                                +
                        String.format(
                                "%.1f lbs.",
                                currentWeight
                        )
                );

                return;
            }

            GoalRecommendation recommendation =
                    recommendationService
                            .calculateGoals(
                                    profile,
                                    fitnessGoal,
                                    targetWeight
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

            int workoutRecommendation =
                    Math.max(
                            1,
                            Math.min(
                                    7,
                                    recommendation
                                            .getWeeklyWorkouts()
                            )
                    );

            weeklyWorkoutBox.setSelectedItem(
                    workoutRecommendation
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
                    "Current weight: "
                            +
                    String.format(
                            "%.1f lbs",
                            currentWeight
                    )
                            +
                    " → Target weight: "
                            +
                    String.format(
                            "%.1f lbs",
                            targetWeight
                    )
                            +
                    "."
                            +
                    "</html>"
            );

        } catch (
                NumberFormatException ex
        ) {

            showError(
                    "Enter a valid target weight."
            );
        }
    }

    // =====================================================
    // WORKOUT COMPLETED
    // =====================================================

    private void markWorkoutCompleted() {

        LocalDate today =
                LocalDate.now();

        DailyRecord todayRecord =
                loggedInUser
                        .getOrCreateDailyRecord(
                                today
                        );

        if (
                todayRecord.isWorkoutCompleted()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Today's workout is already counted.",
                    "Workout Already Counted",
                    JOptionPane.INFORMATION_MESSAGE
            );

            updateWeeklyProgress();

            return;
        }

        todayRecord.setWorkoutCompleted(
                true
        );

        updateWeeklyProgress();

        JOptionPane.showMessageDialog(
                this,
                "Workout counted for today.",
                "Workout Completed",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // =====================================================
    // WEEKLY WORKOUT PROGRESS
    // =====================================================

    private void updateWeeklyProgress() {

        if (
                weeklyWorkoutBox == null
                        ||
                weeklyProgressLabel == null
                        ||
                weeklyRemainingLabel == null
                        ||
                completedWorkoutButton == null
        ) {

            return;
        }

        Integer selected =
                (Integer)
                        weeklyWorkoutBox
                                .getSelectedItem();

        if (
                selected == null
        ) {

            return;
        }

        int goal =
                selected;

        int completed =
                countWorkoutsThisWeek();

        weeklyProgressLabel.setText(
                completed
                        +
                " / "
                        +
                goal
                        +
                " workouts"
        );

        int remaining =
                Math.max(
                        0,
                        goal - completed
                );

        if (
                remaining == 0
        ) {

            weeklyRemainingLabel.setText(
                    "Weekly workout goal reached!"
            );

        } else if (
                remaining == 1
        ) {

            weeklyRemainingLabel.setText(
                    "1 workout remaining this week"
            );

        } else {

            weeklyRemainingLabel.setText(
                    remaining
                            +
                    " workouts remaining this week"
            );
        }

        DailyRecord today =
                loggedInUser
                        .getDailyRecord(
                                LocalDate.now()
                        );

        if (
                today != null
                        &&
                today.isWorkoutCompleted()
        ) {

            completedWorkoutButton.setText(
                    "✓ Today's Workout Counted"
            );

        } else {

            completedWorkoutButton.setText(
                    "✓ Workout Completed Today"
            );
        }
    }

    private int countWorkoutsThisWeek() {

        LocalDate today =
                LocalDate.now();

        LocalDate startOfWeek =
                today.with(
                        DayOfWeek.MONDAY
                );

        LocalDate endOfWeek =
                startOfWeek.plusDays(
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

            boolean inThisWeek =
                    !date.isBefore(
                            startOfWeek
                    )
                            &&
                    !date.isAfter(
                            endOfWeek
                    );

            if (
                    inThisWeek
                            &&
                    record.isWorkoutCompleted()
            ) {

                count++;
            }
        }

        return count;
    }

    // =====================================================
    // LOAD SAVED GOALS
    // =====================================================

    private void loadExistingGoals() {

        Goal goal =
                loggedInUser
                        .getGoal();

        if (
                goal == null
        ) {

            weeklyWorkoutBox.setSelectedItem(
                    4
            );

            return;
        }

        if (
                goal.getFitnessGoal() != null
        ) {

            fitnessGoalBox.setSelectedItem(
                    goal.getFitnessGoal()
            );
        }

        if (
                goal.getTargetWeight() > 0
        ) {

            targetWeightField.setText(
                    String.valueOf(
                            goal.getTargetWeight()
                    )
            );
        }

        if (
                goal.getDailyStepGoal() > 0
        ) {

            stepsField.setText(
                    String.valueOf(
                            goal.getDailyStepGoal()
                    )
            );
        }

        if (
                goal.getDailyCalorieGoal() > 0
        ) {

            caloriesField.setText(
                    String.valueOf(
                            goal.getDailyCalorieGoal()
                    )
            );
        }

        if (
                goal.getDailyProteinGoal() > 0
        ) {

            proteinField.setText(
                    String.valueOf(
                            goal.getDailyProteinGoal()
                    )
            );
        }

        if (
                goal.getWeeklyWorkoutGoal() >= 1
                        &&
                goal.getWeeklyWorkoutGoal() <= 7
        ) {

            weeklyWorkoutBox.setSelectedItem(
                    goal.getWeeklyWorkoutGoal()
            );

        } else {

            weeklyWorkoutBox.setSelectedItem(
                    4
            );
        }
    }

    // =====================================================
    // SAVE GOALS
    // =====================================================

    private void saveGoals() {

        if (
                fitnessGoalBox.getSelectedIndex()
                        ==
                0
        ) {

            showError(
                    "Choose your main fitness goal."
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
                    (Integer)
                            weeklyWorkoutBox
                                    .getSelectedItem();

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
                        "Generate recommendations first and make sure all values are greater than zero."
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

            goal.setTargetWeight(
                    targetWeight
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

            goal.setWeeklyWorkoutGoal(
                    weeklyWorkouts
            );

            new UserDAO().updateUser(loggedInUser);
            updateWeeklyProgress();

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
                new JButton(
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
    // UI HELPERS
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

    private JLabel createSectionTitle(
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
                        18
                )
        );

        label.setForeground(
                NAVY
        );

        return label;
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

    private JPanel createFieldGroup(
            String text,
            JComponent field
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

        panel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        panel.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        70
                )
        );

        JLabel label =
                createFieldLabel(
                        text
                );

        label.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        field.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        panel.add(label);

        panel.add(
                Box.createVerticalStrut(
                        5
                )
        );

        panel.add(field);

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

        button.setOpaque(true);

        button.setBorderPainted(false);

        button.setFocusPainted(false);

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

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