package view;

import dao.DailyRecordDAO;

import model.DailyRecord;
import model.FoodEntry;
import model.Goal;
import model.User;

import service.DailyRecommendationService;
import service.FoodCatalogService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class HealthWindow extends JFrame {

    private static final Color NAVY =
            new Color(11, 31, 58);

    private static final Color PAGE_BACKGROUND =
            new Color(244, 247, 251);

    private static final Color TEXT_MUTED =
            new Color(112, 123, 138);

    private static final Color LIGHT_BLUE =
            new Color(235, 242, 250);

    private static final Color BORDER =
            new Color(225, 230, 238);

    private final ContentPanel contentPanel;
    private final User loggedInUser;

    private final FoodCatalogService foodCatalogService;
    private final DailyRecommendationService recommendationService;

    private LocalDate selectedDate =
            LocalDate.now();

    private final DateTimeFormatter dateFormat =
            DateTimeFormatter.ofPattern(
                    "EEEE, MMMM d"
            );

    // =====================================================
    // DATE
    // =====================================================

    private JLabel dateLabel;

    // =====================================================
    // FOOD SEARCH
    // =====================================================

    private JTextField searchField;

    private DefaultListModel<FoodEntry>
            searchResultsModel;

    private JList<FoodEntry>
            searchResultsList;

    private JLabel selectedFoodNameLabel;
    private JLabel servingLabel;

    private JTextField caloriesField;
    private JTextField proteinField;

    private JSpinner quantitySpinner;

    // =====================================================
    // TODAY'S FOOD
    // =====================================================

    private DefaultListModel<FoodEntry>
            todayFoodsModel;

    private JList<FoodEntry>
            todayFoodsList;

    // =====================================================
    // NUTRITION SUMMARY
    // =====================================================

    private JLabel calorieTotalLabel;
    private JLabel proteinTotalLabel;

    private JLabel calorieRemainingLabel;
    private JLabel proteinRemainingLabel;

    // =====================================================
    // FOOD SUGGESTIONS
    // =====================================================

    private JPanel suggestionListPanel;
    private JLabel suggestionMessageLabel;

    // =====================================================
    // HEALTH
    // =====================================================

    private JTextField sleepField;
    private JTextField weightField;

    private JLabel latestWeightLabel;

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public HealthWindow(
            ContentPanel contentPanel,
            User loggedInUser
    ) {

        this.contentPanel =
                contentPanel;

        this.loggedInUser =
                loggedInUser;

        this.foodCatalogService =
                new FoodCatalogService();

        this.recommendationService =
                new DailyRecommendationService();

        buildWindow();

        loadDay();

        setVisible(true);
    }

    // =====================================================
    // WINDOW
    // =====================================================

    private void buildWindow() {

        setTitle(
                "Health & Nutrition"
        );

        setSize(
                780,
                800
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
                                12
                        )
                );

        page.setBackground(
                PAGE_BACKGROUND
        );

        page.setBorder(
                new EmptyBorder(
                        18,
                        22,
                        18,
                        22
                )
        );

        page.add(
                createHeader(),
                BorderLayout.NORTH
        );

        JPanel content =
                createContent();

        JScrollPane scrollPane =
                new JScrollPane(
                        content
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
                createBottomButtons(),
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
                        "Health & Nutrition"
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
                        "Log foods, track nutrition, sleep, and weight."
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
                                10,
                                0
                        )
                );

        dateRow.setOpaque(false);

        JButton previousButton =
                new JButton(
                        "←"
                );

        JButton nextButton =
                new JButton(
                        "→"
                );

        dateLabel =
                new JLabel(
                        "",
                        SwingConstants.CENTER
                );

        dateLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        dateLabel.setForeground(
                NAVY
        );

        previousButton.addActionListener(
                e -> {

                    selectedDate =
                            selectedDate.minusDays(
                                    1
                            );

                    loadDay();
                }
        );

        nextButton.addActionListener(
                e -> {

                    selectedDate =
                            selectedDate.plusDays(
                                    1
                            );

                    loadDay();
                }
        );

        JPanel arrows =
                new JPanel(
                        new BorderLayout(
                                8,
                                0
                        )
                );

        arrows.setOpaque(false);

        arrows.add(
                previousButton,
                BorderLayout.WEST
        );

        arrows.add(
                dateLabel,
                BorderLayout.CENTER
        );

        arrows.add(
                nextButton,
                BorderLayout.EAST
        );

        JButton weekButton =
                new JButton(
                        "View This Week"
                );

        weekButton.addActionListener(
                e -> new WeeklyHistoryWindow(
                        loggedInUser,
                        selectedDate
                )
        );

        dateRow.add(
                arrows,
                BorderLayout.CENTER
        );

        dateRow.add(
                weekButton,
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
                createFoodSearchCard()
        );

        content.add(
                Box.createVerticalStrut(
                        12
                )
        );

        content.add(
                createTodayFoodsCard()
        );

        content.add(
                Box.createVerticalStrut(
                        12
                )
        );

        content.add(
                createTotalsCard()
        );

        content.add(
                Box.createVerticalStrut(
                        12
                )
        );

        content.add(
                createSuggestionCard()
        );

        content.add(
                Box.createVerticalStrut(
                        12
                )
        );

        content.add(
                createHealthCard()
        );

        content.add(
                Box.createVerticalStrut(
                        10
                )
        );

        return content;
    }

    // =====================================================
    // FOOD SEARCH
    // =====================================================

    private JPanel createFoodSearchCard() {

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
                        "Add Food"
                );

        title.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel help =
                new JLabel(
                        "Search our food list. Calories and protein fill automatically."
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

        searchField =
                new JTextField();

        JButton searchButton =
                new JButton(
                        "Search"
                );

        JPanel searchRow =
                new JPanel(
                        new BorderLayout(
                                8,
                                0
                        )
                );

        searchRow.setOpaque(false);

        searchRow.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        searchRow.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        40
                )
        );

        searchRow.add(
                searchField,
                BorderLayout.CENTER
        );

        searchRow.add(
                searchButton,
                BorderLayout.EAST
        );

        searchResultsModel =
                new DefaultListModel<>();

        searchResultsList =
                new JList<>(
                        searchResultsModel
                );

        searchResultsList.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane resultsScroll =
                new JScrollPane(
                        searchResultsList
                );

        resultsScroll.setPreferredSize(
                new Dimension(
                        650,
                        120
                )
        );

        resultsScroll.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        120
                )
        );

        resultsScroll.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        selectedFoodNameLabel =
                new JLabel(
                        "Select a food"
                );

        selectedFoodNameLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        selectedFoodNameLabel.setForeground(
                NAVY
        );

        selectedFoodNameLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        servingLabel =
                new JLabel(
                        "Serving: —"
                );

        servingLabel.setForeground(
                TEXT_MUTED
        );

        servingLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        caloriesField =
                new JTextField();

        proteinField =
                new JTextField();

        quantitySpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                1.0,
                                0.25,
                                20.0,
                                0.25
                        )
                );

        JPanel details =
                new JPanel(
                        new GridLayout(
                                3,
                                2,
                                10,
                                8
                        )
                );

        details.setOpaque(false);

        details.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        details.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        120
                )
        );

        details.add(
                createFieldLabel(
                        "Calories per serving"
                )
        );

        details.add(
                caloriesField
        );

        details.add(
                createFieldLabel(
                        "Protein per serving (g)"
                )
        );

        details.add(
                proteinField
        );

        details.add(
                createFieldLabel(
                        "Quantity"
                )
        );

        details.add(
                quantitySpinner
        );

        JButton addFoodButton =
                createPrimaryButton(
                        "Add Food"
                );

        JButton customFoodButton =
                new JButton(
                        "Add Custom Food"
                );

        JPanel buttons =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                10,
                                0
                        )
                );

        buttons.setOpaque(false);

        buttons.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        buttons.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        42
                )
        );

        buttons.add(
                customFoodButton
        );

        buttons.add(
                addFoodButton
        );

        searchButton.addActionListener(
                e -> searchFoods()
        );

        searchField.addActionListener(
                e -> searchFoods()
        );

        searchResultsList
                .addListSelectionListener(
                        e -> {

                            if (
                                    !e.getValueIsAdjusting()
                            ) {

                                loadSelectedFood();
                            }
                        }
                );

        addFoodButton.addActionListener(
                e -> addSelectedFood()
        );

        customFoodButton.addActionListener(
                e -> addCustomFood()
        );

        card.add(
                title
        );

        card.add(
                Box.createVerticalStrut(
                        4
                )
        );

        card.add(
                help
        );

        card.add(
                Box.createVerticalStrut(
                        10
                )
        );

        card.add(
                searchRow
        );

        card.add(
                Box.createVerticalStrut(
                        10
                )
        );

        card.add(
                resultsScroll
        );

        card.add(
                Box.createVerticalStrut(
                        10
                )
        );

        card.add(
                selectedFoodNameLabel
        );

        card.add(
                Box.createVerticalStrut(
                        3
                )
        );

        card.add(
                servingLabel
        );

        card.add(
                Box.createVerticalStrut(
                        10
                )
        );

        card.add(
                details
        );

        card.add(
                Box.createVerticalStrut(
                        12
                )
        );

        card.add(
                buttons
        );

        return card;
    }

    // =====================================================
    // TODAY'S FOOD
    // =====================================================

    private JPanel createTodayFoodsCard() {

        JPanel card =
                createCard();

        card.setLayout(
                new BorderLayout(
                        0,
                        10
                )
        );

        JLabel title =
                createSectionTitle(
                        "Today's Food"
                );

        todayFoodsModel =
                new DefaultListModel<>();

        todayFoodsList =
                new JList<>(
                        todayFoodsModel
                );

        todayFoodsList.setCellRenderer(
                new FoodEntryRenderer()
        );

        todayFoodsList.setFixedCellHeight(
                62
        );

        todayFoodsList.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane =
                new JScrollPane(
                        todayFoodsList
                );

        scrollPane.setPreferredSize(
                new Dimension(
                        650,
                        190
                )
        );

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        BORDER
                )
        );

        JButton removeButton =
                new JButton(
                        "Remove Selected"
                );

        removeButton.addActionListener(
                e -> removeSelectedFood()
        );

        card.add(
                title,
                BorderLayout.NORTH
        );

        card.add(
                scrollPane,
                BorderLayout.CENTER
        );

        card.add(
                removeButton,
                BorderLayout.SOUTH
        );

        return card;
    }

    // =====================================================
    // NUTRITION SUMMARY
    // =====================================================

    private JPanel createTotalsCard() {

        JPanel card =
                createCard();

        card.setLayout(
                new BorderLayout(
                        0,
                        12
                )
        );

        JLabel title =
                createSectionTitle(
                        "Nutrition Summary"
                );

        JPanel totals =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                12,
                                0
                        )
                );

        totals.setOpaque(false);

        calorieTotalLabel =
                createLargeValue(
                        "0 calories"
                );

        proteinTotalLabel =
                createLargeValue(
                        "0g protein"
                );

        calorieRemainingLabel =
                new JLabel(
                        "Goal not set"
                );

        proteinRemainingLabel =
                new JLabel(
                        "Goal not set"
                );

        totals.add(
                createSummaryBox(
                        "Calories",
                        calorieTotalLabel,
                        calorieRemainingLabel
                )
        );

        totals.add(
                createSummaryBox(
                        "Protein",
                        proteinTotalLabel,
                        proteinRemainingLabel
                )
        );

        card.add(
                title,
                BorderLayout.NORTH
        );

        card.add(
                totals,
                BorderLayout.CENTER
        );

        return card;
    }

    // =====================================================
    // FOOD SUGGESTIONS
    // =====================================================

    private JPanel createSuggestionCard() {

        JPanel card =
                createCard();

        card.setLayout(
                new BorderLayout(
                        0,
                        12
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
                createSectionTitle(
                        "Suggested Foods"
                );

        suggestionMessageLabel =
                new JLabel(
                        "Set your fitness goals to receive food suggestions."
                );

        suggestionMessageLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        suggestionMessageLabel.setForeground(
                TEXT_MUTED
        );

        heading.add(
                title
        );

        heading.add(
                Box.createVerticalStrut(
                        4
                )
        );

        heading.add(
                suggestionMessageLabel
        );

        suggestionListPanel =
                new JPanel();

        suggestionListPanel.setOpaque(false);

        suggestionListPanel.setLayout(
                new BoxLayout(
                        suggestionListPanel,
                        BoxLayout.Y_AXIS
                )
        );

        card.add(
                heading,
                BorderLayout.NORTH
        );

        card.add(
                suggestionListPanel,
                BorderLayout.CENTER
        );

        return card;
    }

    private void updateFoodSuggestions() {

        if (
                suggestionListPanel == null
        ) {

            return;
        }

        suggestionListPanel.removeAll();

        Goal goal =
                loggedInUser
                        .getGoal();

        if (
                goal == null
                        ||
                goal.getDailyCalorieGoal() <= 0
                        ||
                goal.getDailyProteinGoal() <= 0
        ) {

            suggestionMessageLabel.setText(
                    "Set your fitness goals to receive food suggestions."
            );

            refreshSuggestionPanel();

            return;
        }

        DailyRecommendationService.DailyProgress progress =
                recommendationService
                        .getDailyProgress(
                                loggedInUser,
                                selectedDate
                        );

        if (
                progress.getCaloriesRemaining() <= 0
                        &&
                progress.getProteinRemaining() <= 0
        ) {

            suggestionMessageLabel.setText(
                    "You've reached today's calorie and protein targets."
            );

            JLabel complete =
                    new JLabel(
                            "✓ Nutrition goals reached for this day."
                    );

            complete.setFont(
                    new Font(
                            "Arial",
                            Font.BOLD,
                            13
                    )
            );

            complete.setForeground(
                    NAVY
            );

            suggestionListPanel.add(
                    complete
            );

            refreshSuggestionPanel();

            return;
        }

        String message =
                "You have ";

        if (
                progress.getProteinRemaining() > 0
        ) {

            message +=
                    progress.getProteinRemaining()
                            +
                    "g protein remaining";

            if (
                    progress.getCaloriesRemaining() > 0
            ) {

                message +=
                        " and "
                                +
                        progress.getCaloriesRemaining()
                                +
                        " calories remaining";
            }

        } else {

            message +=
                    progress.getCaloriesRemaining()
                            +
                    " calories remaining";
        }

        message += ".";

        suggestionMessageLabel.setText(
                message
        );

        List<FoodEntry> suggestions =
                recommendationService
                        .getFoodSuggestions(
                                loggedInUser,
                                selectedDate,
                                3
                        );

        if (
                suggestions.isEmpty()
        ) {

            JLabel none =
                    new JLabel(
                            "No food suggestions available."
                    );

            none.setForeground(
                    TEXT_MUTED
            );

            suggestionListPanel.add(
                    none
            );

            refreshSuggestionPanel();

            return;
        }

        for (
                FoodEntry food
                :
                suggestions
        ) {

            suggestionListPanel.add(
                    createSuggestionRow(
                            food
                    )
            );

            suggestionListPanel.add(
                    Box.createVerticalStrut(
                            8
                    )
            );
        }

        refreshSuggestionPanel();
    }

    private JPanel createSuggestionRow(
            FoodEntry food
    ) {

        JPanel row =
                new JPanel(
                        new BorderLayout(
                                12,
                                0
                        )
                );

        row.setBackground(
                LIGHT_BLUE
        );

        row.setBorder(
                new EmptyBorder(
                        10,
                        12,
                        10,
                        12
                )
        );

        row.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        72
                )
        );

        JPanel text =
                new JPanel();

        text.setOpaque(false);

        text.setLayout(
                new BoxLayout(
                        text,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel name =
                new JLabel(
                        food.getName()
                );

        name.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        name.setForeground(
                NAVY
        );

        JLabel nutrition =
                new JLabel(
                        food.getServing()
                                +
                        " • "
                                +
                        food.getCaloriesPerServing()
                                +
                        " calories • "
                                +
                        String.format(
                                "%.1fg protein",
                                food.getProteinPerServing()
                        )
                );

        nutrition.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        11
                )
        );

        nutrition.setForeground(
                TEXT_MUTED
        );

        text.add(
                name
        );

        text.add(
                Box.createVerticalStrut(
                        4
                )
        );

        text.add(
                nutrition
        );

        JButton addButton =
                createPrimaryButton(
                        "Add to Today"
                );

        addButton.addActionListener(
                e -> addSuggestedFood(
                        food
                )
        );

        row.add(
                text,
                BorderLayout.CENTER
        );

        row.add(
                addButton,
                BorderLayout.EAST
        );

        return row;
    }

    private void addSuggestedFood(
            FoodEntry suggestion
    ) {

        FoodEntry food =
                new FoodEntry(
                        suggestion.getName(),
                        suggestion.getServing(),
                        suggestion.getCaloriesPerServing(),
                        suggestion.getProteinPerServing(),
                        1.0,
                        false
                );

        DailyRecord record =
                loggedInUser
                        .getOrCreateDailyRecord(
                                selectedDate
                        );

        record.addFood(
                food
        );
        new DailyRecordDAO().save(loggedInUser.getUserId(), record);

        loadFoodList();

        updateNutritionSummary();

        syncDashboardIfToday();

        JOptionPane.showMessageDialog(
                this,
                food.getName()
                        +
                " added to "
                        +
                selectedDate.format(
                        dateFormat
                )
                        +
                ".",
                "Food Added",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    private void refreshSuggestionPanel() {

        suggestionListPanel.revalidate();

        suggestionListPanel.repaint();
    }

    // =====================================================
    // DAILY HEALTH
    // =====================================================

    private JPanel createHealthCard() {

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
                        "Daily Health"
                );

        title.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel help =
                new JLabel(
                        "Sleep can be logged daily. Weight is optional."
                );

        help.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        help.setForeground(
                TEXT_MUTED
        );

        help.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        latestWeightLabel =
                new JLabel(
                        ""
                );

        latestWeightLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        11
                )
        );

        latestWeightLabel.setForeground(
                TEXT_MUTED
        );

        latestWeightLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        sleepField =
                new JTextField();

        weightField =
                new JTextField();

        JPanel fields =
                new JPanel(
                        new GridLayout(
                                2,
                                2,
                                10,
                                10
                        )
                );

        fields.setOpaque(false);

        fields.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        90
                )
        );

        fields.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        fields.add(
                createFieldLabel(
                        "Sleep (hours)"
                )
        );

        fields.add(
                sleepField
        );

        fields.add(
                createFieldLabel(
                        "Weight (lbs)"
                )
        );

        fields.add(
                weightField
        );

        card.add(
                title
        );

        card.add(
                Box.createVerticalStrut(
                        4
                )
        );

        card.add(
                help
        );

        card.add(
                Box.createVerticalStrut(
                        3
                )
        );

        card.add(
                latestWeightLabel
        );

        card.add(
                Box.createVerticalStrut(
                        12
                )
        );

        card.add(
                fields
        );

        return card;
    }

    // =====================================================
    // SEARCH FOOD
    // =====================================================

    private void searchFoods() {

        String searchText =
                searchField
                        .getText()
                        .trim();

        List<FoodEntry> results =
                foodCatalogService
                        .searchFoods(
                                searchText
                        );

        searchResultsModel.clear();

        for (
                FoodEntry food
                :
                results
        ) {

            searchResultsModel.addElement(
                    food
            );
        }

        if (
                !searchResultsModel.isEmpty()
        ) {

            searchResultsList.setSelectedIndex(
                    0
            );
        }
    }

    private void loadSelectedFood() {

        FoodEntry food =
                searchResultsList
                        .getSelectedValue();

        if (
                food == null
        ) {

            return;
        }

        selectedFoodNameLabel.setText(
                food.getName()
        );

        servingLabel.setText(
                "Serving: "
                        +
                food.getServing()
        );

        caloriesField.setText(
                String.valueOf(
                        food.getCaloriesPerServing()
                )
        );

        proteinField.setText(
                String.valueOf(
                        food.getProteinPerServing()
                )
        );

        quantitySpinner.setValue(
                1.0
        );
    }

    // =====================================================
    // ADD FOOD
    // =====================================================

    private void addSelectedFood() {

        FoodEntry selected =
                searchResultsList
                        .getSelectedValue();

        if (
                selected == null
        ) {

            showWarning(
                    "Select a food first."
            );

            return;
        }

        try {

            int calories =
                    Integer.parseInt(
                            caloriesField
                                    .getText()
                                    .trim()
                    );

            double protein =
                    Double.parseDouble(
                            proteinField
                                    .getText()
                                    .trim()
                    );

            double quantity =
                    ((Number)
                            quantitySpinner
                                    .getValue())
                            .doubleValue();

            FoodEntry food =
                    new FoodEntry(
                            selected.getName(),
                            selected.getServing(),
                            calories,
                            protein,
                            quantity,
                            false
                    );

            DailyRecord record =
                    loggedInUser
                            .getOrCreateDailyRecord(
                                    selectedDate
                            );

            record.addFood(
                    food
            );
            new DailyRecordDAO().save(loggedInUser.getUserId(), record);

            loadFoodList();

            updateNutritionSummary();

            syncDashboardIfToday();

        } catch (
                NumberFormatException ex
        ) {

            showError(
                    "Enter valid calories and protein."
            );
        }
    }

    // =====================================================
    // CUSTOM FOOD
    // =====================================================

    private void addCustomFood() {

        JTextField nameField =
                new JTextField();

        JTextField servingField =
                new JTextField();

        JTextField caloriesInput =
                new JTextField();

        JTextField proteinInput =
                new JTextField();

        JSpinner quantityInput =
                new JSpinner(
                        new SpinnerNumberModel(
                                1.0,
                                0.25,
                                20.0,
                                0.25
                        )
                );

        JPanel panel =
                new JPanel(
                        new GridLayout(
                                5,
                                2,
                                8,
                                8
                        )
                );

        panel.add(
                new JLabel(
                        "Food Name"
                )
        );

        panel.add(
                nameField
        );

        panel.add(
                new JLabel(
                        "Serving"
                )
        );

        panel.add(
                servingField
        );

        panel.add(
                new JLabel(
                        "Calories"
                )
        );

        panel.add(
                caloriesInput
        );

        panel.add(
                new JLabel(
                        "Protein (g)"
                )
        );

        panel.add(
                proteinInput
        );

        panel.add(
                new JLabel(
                        "Quantity"
                )
        );

        panel.add(
                quantityInput
        );

        int result =
                JOptionPane.showConfirmDialog(
                        this,
                        panel,
                        "Add Custom Food",
                        JOptionPane.OK_CANCEL_OPTION,
                        JOptionPane.PLAIN_MESSAGE
                );

        if (
                result != JOptionPane.OK_OPTION
        ) {

            return;
        }

        try {

            String name =
                    nameField
                            .getText()
                            .trim();

            String serving =
                    servingField
                            .getText()
                            .trim();

            int calories =
                    Integer.parseInt(
                            caloriesInput
                                    .getText()
                                    .trim()
                    );

            double protein =
                    Double.parseDouble(
                            proteinInput
                                    .getText()
                                    .trim()
                    );

            double quantity =
                    ((Number)
                            quantityInput
                                    .getValue())
                            .doubleValue();

            if (
                    name.isEmpty()
            ) {

                showWarning(
                        "Enter a food name."
                );

                return;
            }

            if (
                    serving.isEmpty()
            ) {

                serving =
                        "1 serving";
            }

            FoodEntry food =
                    new FoodEntry(
                            name,
                            serving,
                            calories,
                            protein,
                            quantity,
                            true
                    );

            loggedInUser
                    .getOrCreateDailyRecord(
                            selectedDate
                    )
                    .addFood(
                            food
                    );
            new DailyRecordDAO().save(loggedInUser.getUserId(),
                    loggedInUser.getDailyRecord(selectedDate));

            loadFoodList();

            updateNutritionSummary();

            syncDashboardIfToday();

        } catch (
                NumberFormatException ex
        ) {

            showError(
                    "Enter valid calories and protein."
            );
        }
    }

    // =====================================================
    // REMOVE FOOD
    // =====================================================

    private void removeSelectedFood() {

        FoodEntry selected =
                todayFoodsList
                        .getSelectedValue();

        if (
                selected == null
        ) {

            showWarning(
                    "Select a food to remove."
            );

            return;
        }

        DailyRecord record =
                loggedInUser
                        .getDailyRecord(
                                selectedDate
                        );

        if (
                record != null
        ) {

            record.removeFood(
                    selected
            );
            new DailyRecordDAO().save(loggedInUser.getUserId(), record);
        }

        loadFoodList();

        updateNutritionSummary();

        syncDashboardIfToday();
    }

    // =====================================================
    // LOAD DAY
    // =====================================================

    private void loadDay() {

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
                record == null
        ) {

            sleepField.setText(
                    ""
            );

            weightField.setText(
                    ""
            );

        } else {

            if (
                    record.getSleepHours() > 0
            ) {

                sleepField.setText(
                        String.valueOf(
                                record.getSleepHours()
                        )
                );

            } else {

                sleepField.setText(
                        ""
                );
            }

            if (
                    record.getWeight() > 0
            ) {

                weightField.setText(
                        String.valueOf(
                                record.getWeight()
                        )
                );

            } else {

                weightField.setText(
                        ""
                );
            }
        }

        updateLatestWeightLabel();

        loadFoodList();

        updateNutritionSummary();

        syncDashboardIfToday();
    }

    // =====================================================
    // LOAD FOOD LIST
    // =====================================================

    private void loadFoodList() {

        todayFoodsModel.clear();

        DailyRecord record =
                loggedInUser
                        .getDailyRecord(
                                selectedDate
                        );

        if (
                record == null
        ) {

            return;
        }

        for (
                FoodEntry food
                :
                record.getFoods()
        ) {

            todayFoodsModel.addElement(
                    food
            );
        }
    }

    // =====================================================
    // NUTRITION SUMMARY
    // =====================================================

    private void updateNutritionSummary() {

        DailyRecord record =
                loggedInUser
                        .getDailyRecord(
                                selectedDate
                        );

        int calories =
                0;

        int protein =
                0;

        if (
                record != null
        ) {

            calories =
                    record.getCalories();

            protein =
                    record.getProtein();
        }

        calorieTotalLabel.setText(
                String.format(
                        "%,d calories",
                        calories
                )
        );

        proteinTotalLabel.setText(
                protein
                        +
                "g protein"
        );

        Goal goal =
                loggedInUser
                        .getGoal();

        if (
                goal == null
                        ||
                goal.getDailyCalorieGoal() <= 0
        ) {

            calorieRemainingLabel.setText(
                    "Set a calorie goal"
            );

        } else {

            int remaining =
                    Math.max(
                            0,
                            goal.getDailyCalorieGoal()
                                    -
                            calories
                    );

            calorieRemainingLabel.setText(
                    String.format(
                            "%,d / %,d • %,d remaining",
                            calories,
                            goal.getDailyCalorieGoal(),
                            remaining
                    )
            );
        }

        if (
                goal == null
                        ||
                goal.getDailyProteinGoal() <= 0
        ) {

            proteinRemainingLabel.setText(
                    "Set a protein goal"
            );

        } else {

            int remaining =
                    Math.max(
                            0,
                            goal.getDailyProteinGoal()
                                    -
                            protein
                    );

            proteinRemainingLabel.setText(
                    protein
                            +
                    " / "
                            +
                    goal.getDailyProteinGoal()
                            +
                    "g • "
                            +
                    remaining
                            +
                    "g remaining"
            );
        }

        updateFoodSuggestions();
    }

    // =====================================================
    // WEIGHT
    // =====================================================

    private double getLatestKnownWeight() {

        DailyRecord latest =
                null;

        for (
                DailyRecord record
                :
                loggedInUser
                        .getDailyRecords()
        ) {

            if (
                    record.getWeight()
                            <=
                    0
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

            return latest.getWeight();
        }

        if (
                loggedInUser.getProfile()
                        !=
                null
                        &&
                loggedInUser
                        .getProfile()
                        .getWeight()
                        >
                0
        ) {

            return loggedInUser
                    .getProfile()
                    .getWeight();
        }

        return 0;
    }

    private void updateLatestWeightLabel() {

        double latestWeight =
                getLatestKnownWeight();

        if (
                latestWeight > 0
        ) {

            latestWeightLabel.setText(
                    String.format(
                            "Last known weight: %.1f lbs",
                            latestWeight
                    )
            );

        } else {

            latestWeightLabel.setText(
                    "No weight recorded yet."
            );
        }
    }

    // =====================================================
    // SAVE HEALTH
    // =====================================================

    private void saveHealth() {

        try {

            String sleepText =
                    sleepField
                            .getText()
                            .trim();

            String weightText =
                    weightField
                            .getText()
                            .trim();

            double sleep =
                    sleepText.isEmpty()
                            ?
                    0
                            :
                    Double.parseDouble(
                            sleepText
                    );

            Double enteredWeight =
                    weightText.isEmpty()
                            ?
                    null
                            :
                    Double.parseDouble(
                            weightText
                    );

            if (
                    sleep < 0
                            ||
                    sleep > 24
            ) {

                showWarning(
                        "Sleep must be between 0 and 24 hours."
                );

                return;
            }

            if (
                    enteredWeight != null
                            &&
                    enteredWeight <= 0
            ) {

                showWarning(
                        "Weight must be greater than zero."
                );

                return;
            }

            DailyRecord record =
                    loggedInUser
                            .getOrCreateDailyRecord(
                                    selectedDate
                            );

            record.setSleepHours(
                    sleep
            );

            // IMPORTANT:
            // Only update weight if user actually entered one.
            if (
                    enteredWeight != null
            ) {

                record.setWeight(
                        enteredWeight
                );
            }

            new DailyRecordDAO().save(loggedInUser.getUserId(), record);
            updateLatestWeightLabel();

            syncDashboardIfToday();

            JOptionPane.showMessageDialog(
                    this,
                    "Saved "
                            +
                    selectedDate.format(
                            dateFormat
                    )
                            +
                    ".",
                    "Health Saved",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (
                NumberFormatException ex
        ) {

            showError(
                    "Enter valid numbers for sleep and weight."
            );
        }
    }

    // =====================================================
    // DASHBOARD SYNC
    // =====================================================

    private void syncDashboardIfToday() {

        if (
                !selectedDate.equals(
                        LocalDate.now()
                )
        ) {

            return;
        }

        DailyRecord today =
                loggedInUser
                        .getDailyRecord(
                                LocalDate.now()
                        );

        int calories =
                today == null
                        ?
                0
                        :
                today.getCalories();

        double sleep =
                today == null
                        ?
                0
                        :
                today.getSleepHours();

        double weight =
                getLatestKnownWeight();

        contentPanel.updateHealthData(
                calories,
                sleep,
                weight
        );
    }

    // =====================================================
    // BOTTOM BUTTONS
    // =====================================================

    private JPanel createBottomButtons() {

        JPanel panel =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                10,
                                0
                        )
                );

        panel.setOpaque(false);

        JButton closeButton =
                new JButton(
                        "Close"
                );

        JButton saveButton =
                createPrimaryButton(
                        "Save Health"
                );

        closeButton.addActionListener(
                e -> dispose()
        );

        saveButton.addActionListener(
                e -> saveHealth()
        );

        panel.add(
                closeButton
        );

        panel.add(
                saveButton
        );

        return panel;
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
                        15,
                        16,
                        15,
                        16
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

    private JLabel createLargeValue(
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
                        20
                )
        );

        label.setForeground(
                NAVY
        );

        return label;
    }

    private JPanel createSummaryBox(
            String title,
            JLabel value,
            JLabel subtitle
    ) {

        JPanel panel =
                new JPanel();

        panel.setBackground(
                LIGHT_BLUE
        );

        panel.setBorder(
                new EmptyBorder(
                        12,
                        12,
                        12,
                        12
                )
        );

        panel.setLayout(
                new BoxLayout(
                        panel,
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
                        12
                )
        );

        titleLabel.setForeground(
                TEXT_MUTED
        );

        subtitle.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        11
                )
        );

        subtitle.setForeground(
                TEXT_MUTED
        );

        panel.add(
                titleLabel
        );

        panel.add(
                Box.createVerticalStrut(
                        5
                )
        );

        panel.add(
                value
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

        button.setFocusPainted(
                false
        );

        button.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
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