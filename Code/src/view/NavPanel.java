package view;

import model.DailyRecord;
import model.FoodEntry;
import model.Goal;
import model.User;

import service.DailyRecommendationService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import java.time.LocalDate;

import java.util.ArrayList;
import java.util.List;

public class NavPanel extends JPanel {

    private static final Color NAVY =
            new Color(11, 31, 58);

    private static final Color NAVY_LIGHT =
            new Color(24, 49, 82);

    private static final Color NAVY_HOVER =
            new Color(34, 65, 104);

    private static final Color TEXT_MUTED =
            new Color(176, 190, 208);

    // Sized so Quick Actions and Graphs both fit above the recommendation card.
    private static final int NAV_BUTTON_HEIGHT = 40;
    private static final int BUTTON_GAP = 8;

    private final ContentPanel contentPanel;
    private final User loggedInUser;

    private final DailyRecommendationService
            recommendationService;

    private final List<String>
            recommendations =
            new ArrayList<>();

    private int recommendationIndex =
            0;

    private JLabel recommendationMessage;
    private JLabel recommendationCounter;

    private JButton previousRecommendationButton;
    private JButton nextRecommendationButton;

    public NavPanel(
            ContentPanel contentPanel,
            User loggedInUser
    ) {

        this.contentPanel =
                contentPanel;

        this.loggedInUser =
                loggedInUser;

        this.recommendationService =
                new DailyRecommendationService();

        setPreferredSize(
                new Dimension(
                        245,
                        800
                )
        );

        setBackground(
                NAVY
        );

        setLayout(
                new BorderLayout()
        );

        setBorder(
                new EmptyBorder(
                        28,
                        22,
                        24,
                        22
                )
        );

        add(
                createBrandSection(),
                BorderLayout.NORTH
        );

        add(
                createActionSection(),
                BorderLayout.CENTER
        );

        add(
                createRecommendationCard(),
                BorderLayout.SOUTH
        );

        refreshRecommendations();

        Timer timer =
                new Timer(
                        1000,
                        e -> refreshRecommendations()
                );

        timer.start();
    }

    // =====================================================
    // BRAND
    // =====================================================

    private JPanel createBrandSection() {

        JPanel panel =
                new JPanel();

        panel.setOpaque(false);

        panel.setLayout(
                new BoxLayout(
                        panel,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel brand =
                new JLabel(
                        "H&F TRACKER"
                );

        brand.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );

        brand.setForeground(
                Color.WHITE
        );

        JLabel subtitle =
                new JLabel(
                        "Health made simple"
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

        panel.add(
                brand
        );

        panel.add(
                Box.createVerticalStrut(
                        5
                )
        );

        panel.add(
                subtitle
        );

        return panel;
    }

    // =====================================================
    // QUICK ACTIONS
    // =====================================================

    private JPanel createActionSection() {

        JPanel wrapper =
                new JPanel();

        wrapper.setOpaque(false);

        wrapper.setLayout(
                new BoxLayout(
                        wrapper,
                        BoxLayout.Y_AXIS
                )
        );

        wrapper.setBorder(
                new EmptyBorder(
                        32,
                        0,
                        0,
                        0
                )
        );

        JLabel sectionLabel =
                new JLabel(
                        "QUICK ACTIONS"
                );

        sectionLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        11
                )
        );

        sectionLabel.setForeground(
                TEXT_MUTED
        );

        JButton fitnessButton =
                createNavButton(
                        "Edit Fitness"
                );

        JButton healthButton =
                createNavButton(
                        "Edit Health"
                );

        JButton measurementsButton =
                createNavButton(
                        "Edit Measurements"
                );

        JButton goalsButton =
                createNavButton(
                        "Edit Goals"
                );

        JButton oneRepMaxButton =
                createNavButton(
                        "Log One Rep Max"
                );

        JButton stepsGraphButton =
                createGraphButton(
                        "Steps"
                );

        JButton bodyFatGraphButton =
                createGraphButton(
                        "Body Fat"
                );

        JButton caloriesGraphButton =
                createGraphButton(
                        "Calories"
                );

        JButton bodyweightGraphButton =
                createGraphButton(
                        "Bodyweight"
                );

        JButton oneRepMaxGraphButton =
                createGraphButton(
                        "One Rep Max"
                );

        JLabel graphsLabel =
                new JLabel(
                        "GRAPHS"
                );

        graphsLabel.setFont(
                sectionLabel.getFont()
        );

        graphsLabel.setForeground(
                TEXT_MUTED
        );

        fitnessButton.addActionListener(
                e -> new InputWindow(
                        contentPanel,
                        loggedInUser
                )
        );

        healthButton.addActionListener(
                e -> new HealthWindow(
                        contentPanel,
                        loggedInUser
                )
        );

        measurementsButton.addActionListener(
                e -> new MeasurementWindow(
                        contentPanel,
                        loggedInUser
                )
        );

        goalsButton.addActionListener(
                e -> new GoalWindow(
                        loggedInUser
                )
        );

        oneRepMaxButton.addActionListener(
                e -> new OneRepMaxWindow(
                        loggedInUser
                )
        );

        oneRepMaxGraphButton.addActionListener(
                e -> new OneRepMaxTrendWindow(
                        loggedInUser
                )
        );

        stepsGraphButton.addActionListener(
                e -> new StepsTrendWindow(
                        loggedInUser
                )
        );

        bodyFatGraphButton.addActionListener(
                e -> new BodyFatTrendWindow(
                        loggedInUser
                )
        );

        caloriesGraphButton.addActionListener(
                e -> new CaloriesTrendWindow(
                        loggedInUser
                )
        );

        bodyweightGraphButton.addActionListener(
                e -> new BodyweightTrendWindow(
                        loggedInUser
                )
        );

        wrapper.add(
                sectionLabel
        );

        wrapper.add(
                Box.createVerticalStrut(
                        10
                )
        );

        wrapper.add(
                fitnessButton
        );

        wrapper.add(
                Box.createVerticalStrut(
                        BUTTON_GAP
                )
        );

        wrapper.add(
                healthButton
        );

        wrapper.add(
                Box.createVerticalStrut(
                        BUTTON_GAP
                )
        );

        wrapper.add(
                measurementsButton
        );

        wrapper.add(
                Box.createVerticalStrut(
                        BUTTON_GAP
                )
        );

        wrapper.add(
                goalsButton
        );

        wrapper.add(
                Box.createVerticalStrut(
                        BUTTON_GAP
                )
        );

        wrapper.add(
                oneRepMaxButton
        );

        // ---------------- GRAPHS ----------------
        // Two columns so all the graphs fit above the recommendation card.

        JPanel graphGrid =
                new JPanel(
                        new GridLayout(
                                0,
                                2,
                                BUTTON_GAP,
                                BUTTON_GAP
                        )
                );

        graphGrid.setOpaque(false);

        graphGrid.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        graphGrid.add(
                stepsGraphButton
        );

        graphGrid.add(
                bodyFatGraphButton
        );

        graphGrid.add(
                caloriesGraphButton
        );

        graphGrid.add(
                bodyweightGraphButton
        );

        graphGrid.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        NAV_BUTTON_HEIGHT * 2 + BUTTON_GAP
                )
        );

        oneRepMaxGraphButton.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        wrapper.add(
                Box.createVerticalStrut(
                        22
                )
        );

        wrapper.add(
                graphsLabel
        );

        wrapper.add(
                Box.createVerticalStrut(
                        10
                )
        );

        wrapper.add(
                graphGrid
        );

        wrapper.add(
                Box.createVerticalStrut(
                        BUTTON_GAP
                )
        );

        wrapper.add(
                oneRepMaxGraphButton
        );

        return wrapper;
    }

    // =====================================================
    // NAV BUTTON
    // =====================================================

    private JButton createNavButton(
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
                NAVY_LIGHT
        );

        button.setFocusPainted(false);

        button.setBorderPainted(false);

        button.setOpaque(true);

        button.setHorizontalAlignment(
                SwingConstants.LEFT
        );

        button.setBorder(
                new EmptyBorder(
                        0,
                        16,
                        0,
                        16
                )
        );

        button.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        NAV_BUTTON_HEIGHT
                )
        );

        button.setPreferredSize(
                new Dimension(
                        200,
                        NAV_BUTTON_HEIGHT
                )
        );

        button.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        button.addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseEntered(
                            MouseEvent e
                    ) {

                        button.setBackground(
                                NAVY_HOVER
                        );
                    }

                    @Override
                    public void mouseExited(
                            MouseEvent e
                    ) {

                        button.setBackground(
                                NAVY_LIGHT
                        );
                    }
                }
        );

        return button;
    }

    /** Smaller, centred nav button that fits two to a row in the Graphs grid. */
    private JButton createGraphButton(
            String text
    ) {

        JButton button =
                createNavButton(
                        text
                );

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        button.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        button.setBorder(
                new EmptyBorder(
                        0,
                        6,
                        0,
                        6
                )
        );

        button.setPreferredSize(
                new Dimension(
                        96,
                        NAV_BUTTON_HEIGHT
                )
        );

        return button;
    }

    // =====================================================
    // RECOMMENDATION CARD
    // =====================================================

    private JPanel createRecommendationCard() {

        RoundedPanel card =
                new RoundedPanel(
                        18,
                        NAVY_LIGHT
                );

        card.setLayout(
                new BorderLayout(
                        0,
                        8
                )
        );

        card.setBorder(
                new EmptyBorder(
                        14,
                        14,
                        14,
                        14
                )
        );

        card.setPreferredSize(
                new Dimension(
                        200,
                        175
                )
        );

        JPanel titleRow =
                new JPanel(
                        new BorderLayout()
                );

        titleRow.setOpaque(false);

        JLabel title =
                new JLabel(
                        "Recommendation"
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        title.setForeground(
                Color.WHITE
        );

        JPanel arrowPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT,
                                2,
                                0
                        )
                );

        arrowPanel.setOpaque(false);

        previousRecommendationButton =
                createArrowButton(
                        "‹"
                );

        nextRecommendationButton =
                createArrowButton(
                        "›"
                );

        previousRecommendationButton.addActionListener(
                e -> previousRecommendation()
        );

        nextRecommendationButton.addActionListener(
                e -> nextRecommendation()
        );

        arrowPanel.add(
                previousRecommendationButton
        );

        arrowPanel.add(
                nextRecommendationButton
        );

        titleRow.add(
                title,
                BorderLayout.WEST
        );

        titleRow.add(
                arrowPanel,
                BorderLayout.EAST
        );

        recommendationMessage =
                new JLabel();

        recommendationMessage.setVerticalAlignment(
                SwingConstants.TOP
        );

        recommendationMessage.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        11
                )
        );

        recommendationMessage.setForeground(
                TEXT_MUTED
        );

        recommendationCounter =
                new JLabel(
                        "",
                        SwingConstants.CENTER
                );

        recommendationCounter.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        9
                )
        );

        recommendationCounter.setForeground(
                TEXT_MUTED
        );

        card.add(
                titleRow,
                BorderLayout.NORTH
        );

        card.add(
                recommendationMessage,
                BorderLayout.CENTER
        );

        card.add(
                recommendationCounter,
                BorderLayout.SOUTH
        );

        return card;
    }

    private JButton createArrowButton(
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
                NAVY_LIGHT
        );

        button.setBorderPainted(false);

        button.setFocusPainted(false);

        button.setContentAreaFilled(false);

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        button.setMargin(
                new Insets(
                        0,
                        4,
                        0,
                        4
                )
        );

        button.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        return button;
    }

    // =====================================================
    // RECOMMENDATION CAROUSEL
    // =====================================================

    private void refreshRecommendations() {

        List<String> updated =
                buildRecommendations();

        if (
                updated.isEmpty()
        ) {

            updated.add(
                    "<html>"
                            +
                    "Complete your profile and goals "
                            +
                    "to receive personalized recommendations."
                            +
                    "</html>"
            );
        }

        boolean changed =
                !updated.equals(
                        recommendations
                );

        if (
                changed
        ) {

            recommendations.clear();

            recommendations.addAll(
                    updated
            );

            if (
                    recommendationIndex
                            >=
                    recommendations.size()
            ) {

                recommendationIndex =
                        0;
            }
        }

        showCurrentRecommendation();
    }

    private List<String> buildRecommendations() {

        List<String> items =
                new ArrayList<>();

        if (
                loggedInUser.getProfile()
                        ==
                null
        ) {

            items.add(
                    "<html>"
                            +
                    "<b>Complete your profile</b><br><br>"
                            +
                    "Add your age, height, weight and activity level "
                            +
                    "to unlock personalized targets."
                            +
                    "</html>"
            );

            return items;
        }

        Goal goal =
                loggedInUser
                        .getGoal();

        if (
                goal == null
                        ||
                goal.getDailyStepGoal() <= 0
                        ||
                goal.getDailyCalorieGoal() <= 0
                        ||
                goal.getDailyProteinGoal() <= 0
        ) {

            items.add(
                    "<html>"
                            +
                    "<b>Set your fitness goals</b><br><br>"
                            +
                    "Choose a fitness goal and target weight "
                            +
                    "to receive daily recommendations."
                            +
                    "</html>"
            );

            return items;
        }

        LocalDate today =
                LocalDate.now();

        DailyRecommendationService.DailyProgress progress =
                recommendationService
                        .getDailyProgress(
                                loggedInUser,
                                today
                        );

        // =================================================
        // FOOD / PROTEIN
        // =================================================

        if (
                progress.getProteinRemaining()
                        >
                0
        ) {

            List<FoodEntry> foods =
                    recommendationService
                            .getFoodSuggestions(
                                    loggedInUser,
                                    today,
                                    1
                            );

            if (
                    !foods.isEmpty()
            ) {

                FoodEntry food =
                        foods.get(0);

                double proteinEach =
                        food.getProteinPerServing();

                int servings =
                        Math.max(
                                1,
                                (int)
                                        Math.ceil(
                                                progress
                                                        .getProteinRemaining()
                                                        /
                                                proteinEach
                                        )
                        );

                double proteinProvided =
                        proteinEach
                                *
                        servings;

                int caloriesProvided =
                        food.getCaloriesPerServing()
                                *
                        servings;

                String servingWord =
                        servings == 1
                                ?
                        "serving"
                                :
                        "servings";

                items.add(
                        "<html>"
                                +
                        "<b>"
                                +
                        progress.getProteinRemaining()
                                +
                        "g protein left today</b>"
                                +
                        "<br><br>"
                                +
                        "Try "
                                +
                        servings
                                +
                        " "
                                +
                        servingWord
                                +
                        " of "
                                +
                        food.getName()
                                +
                        "."
                                +
                        "<br>"
                                +
                        String.format(
                                "%.0fg protein",
                                proteinProvided
                        )
                                +
                        " • "
                                +
                        caloriesProvided
                                +
                        " cal"
                                +
                        "<br><br>"
                                +
                        "That would cover your remaining protein target."
                                +
                        "</html>"
                );
            }

        } else {

            items.add(
                    "<html>"
                            +
                    "<b>Protein goal reached ✓</b>"
                            +
                    "<br><br>"
                            +
                    "You've reached today's protein target."
                            +
                    "</html>"
            );
        }

        // =================================================
        // WORKOUT REMINDER
        // =================================================

        DailyRecord todayRecord =
                loggedInUser
                        .getDailyRecord(
                                today
                        );

        boolean workoutCompleted =
                todayRecord != null
                        &&
                todayRecord
                        .isWorkoutCompleted();

        if (
                !workoutCompleted
        ) {

            items.add(
                    "<html>"
                            +
                    "<b>Haven't worked out today?</b>"
                            +
                    "<br><br>"
                            +
                    "Don't worry — you still have time."
                            +
                    "<br>"
                            +
                    progress.getWorkoutsRemaining()
                            +
                    " workout"
                            +
                    (
                            progress.getWorkoutsRemaining() == 1
                                    ?
                            ""
                                    :
                            "s"
                    )
                            +
                    " remaining this week."
                            +
                    "</html>"
            );

        } else {

            items.add(
                    "<html>"
                            +
                    "<b>Workout complete ✓</b>"
                            +
                    "<br><br>"
                            +
                    "Today's workout is counted."
                            +
                    "<br>"
                            +
                    progress.getWorkoutsRemaining()
                            +
                    " remaining this week."
                            +
                    "</html>"
            );
        }

        // =================================================
        // SUGGESTED WORKOUT
        // =================================================

        String currentFocus =
                getTodayFocus();

        if (
                currentFocus == null
        ) {

            String suggested =
                    suggestWorkout();

            items.add(
                    "<html>"
                            +
                    "<b>Not sure what to hit today?</b>"
                            +
                    "<br><br>"
                            +
                    "Suggested workout:"
                            +
                    "<br>"
                            +
                    "<b>"
                            +
                    suggested
                            +
                    "</b>"
                            +
                    "<br><br>"
                            +
                    "Open Edit Fitness when you're ready."
                            +
                    "</html>"
            );

        } else {

            items.add(
                    "<html>"
                            +
                    "<b>Today's workout</b>"
                            +
                    "<br><br>"
                            +
                    currentFocus
                            +
                    "<br><br>"
                            +
                    "Keep building on today's session."
                            +
                    "</html>"
            );
        }

        // =================================================
        // STEPS
        // =================================================

        if (
                progress.getStepsRemaining()
                        >
                0
        ) {

            items.add(
                    "<html>"
                            +
                    "<b>"
                            +
                    String.format(
                            "%,d",
                            progress.getStepsRemaining()
                    )
                            +
                    " steps left</b>"
                            +
                    "<br><br>"
                            +
                    String.format(
                            "%,d / %,d completed today.",
                            progress.getStepsCompleted(),
                            progress.getStepGoal()
                    )
                            +
                    "<br><br>"
                            +
                    "A short walk can help close the gap."
                            +
                    "</html>"
            );

        } else {

            items.add(
                    "<html>"
                            +
                    "<b>Step goal reached ✓</b>"
                            +
                    "<br><br>"
                            +
                    "You've completed today's step goal."
                            +
                    "</html>"
            );
        }

        return items;
    }

    // =====================================================
    // WORKOUT SUGGESTION
    // =====================================================

    private String getTodayFocus() {

        DailyRecord record =
                loggedInUser
                        .getDailyRecord(
                                LocalDate.now()
                        );

        if (
                record == null
        ) {

            return null;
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

            return null;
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

    private String suggestWorkout() {

        String[] rotation = {
                "Back + Biceps",
                "Chest + Triceps",
                "Legs",
                "Shoulders + Core"
        };

        for (
                String option
                :
                rotation
        ) {

            if (
                    !wasRecentlyTrained(
                            option
                    )
            ) {

                return option;
            }
        }

        return "Full Body";
    }

    private boolean wasRecentlyTrained(
            String option
    ) {

        LocalDate today =
                LocalDate.now();

        String lowerOption =
                option.toLowerCase();

        for (
                DailyRecord record
                :
                loggedInUser
                        .getDailyRecords()
        ) {

            if (
                    record
                            .getDate()
                            .isBefore(
                                    today.minusDays(
                                            4
                                    )
                            )
            ) {

                continue;
            }

            String primary =
                    cleanFocus(
                            record.getPrimaryFocus()
                    );

            String secondary =
                    cleanFocus(
                            record.getSecondaryFocus()
                    );

            String combined =
                    (
                            primary == null
                                    ?
                            ""
                                    :
                            primary
                    )
                            +
                    " "
                            +
                    (
                            secondary == null
                                    ?
                            ""
                                    :
                            secondary
                    );

            String lowerCombined =
                    combined.toLowerCase();

            String[] pieces =
                    lowerOption.split(
                            "\\+"
                    );

            boolean matches =
                    true;

            for (
                    String piece
                    :
                    pieces
            ) {

                if (
                        !lowerCombined.contains(
                                piece.trim()
                        )
                ) {

                    matches =
                            false;

                    break;
                }
            }

            if (
                    matches
            ) {

                return true;
            }
        }

        return false;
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
    // CAROUSEL NAVIGATION
    // =====================================================

    private void previousRecommendation() {

        if (
                recommendations.isEmpty()
        ) {

            return;
        }

        recommendationIndex--;

        if (
                recommendationIndex < 0
        ) {

            recommendationIndex =
                    recommendations.size()
                            -
                    1;
        }

        showCurrentRecommendation();
    }

    private void nextRecommendation() {

        if (
                recommendations.isEmpty()
        ) {

            return;
        }

        recommendationIndex =
                (
                        recommendationIndex
                                +
                        1
                )
                        %
                recommendations.size();

        showCurrentRecommendation();
    }

    private void showCurrentRecommendation() {

        if (
                recommendationMessage == null
                        ||
                recommendations.isEmpty()
        ) {

            return;
        }

        recommendationMessage.setText(
                recommendations.get(
                        recommendationIndex
                )
        );

        recommendationCounter.setText(
                (
                        recommendationIndex
                                +
                        1
                )
                        +
                " / "
                        +
                recommendations.size()
        );

        boolean hasMultiple =
                recommendations.size()
                        >
                1;

        previousRecommendationButton.setEnabled(
                hasMultiple
        );

        nextRecommendationButton.setEnabled(
                hasMultiple
        );

        revalidate();
        repaint();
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