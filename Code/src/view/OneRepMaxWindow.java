package view;

import dao.OneRepMaxDAO;

import model.OneRepMaxEntry;
import model.User;

import service.OneRepMaxCalculator;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Quick action window: log a one rep max for an exercise on a date.
 *
 * The user either enters a set (weight and reps) and the 1RM is estimated with
 * the Epley formula, or enters a 1RM they already know.
 */
public class OneRepMaxWindow extends JFrame {

    private static final Color NAVY = new Color(11, 31, 58);
    private static final Color PAGE_BACKGROUND = new Color(244, 247, 251);
    private static final Color TEXT_MUTED = new Color(112, 123, 138);
    private static final Color LIGHT_BLUE = new Color(235, 242, 250);
    private static final Color WARNING = new Color(176, 106, 0);

    /** Common lifts offered in the picker. The box is editable for anything else. */
    public static final String[] EXERCISES = {
            "Bench Press",
            "Back Squat",
            "Deadlift",
            "Overhead Press",
            "Barbell Row",
            "Front Squat",
            "Incline Bench Press",
            "Romanian Deadlift",
            "Pull-Up (added weight)",
            "Dip (added weight)",
            "Leg Press",
            "Hip Thrust"
    };

    private final User loggedInUser;
    private final OneRepMaxDAO dao = new OneRepMaxDAO();
    private final DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("MMMM d, yyyy");

    private LocalDate selectedDate = LocalDate.now();

    private JLabel dateLabel;
    private JLabel latestLabel;
    private JComboBox<String> exerciseBox;
    private JRadioButton estimateOption;
    private JRadioButton knownOption;
    private JTextField weightField;
    private JTextField repsField;
    private JTextField knownField;
    private JPanel estimateFields;
    private JPanel knownFields;
    private JLabel resultLabel;
    private JLabel noteLabel;

    public OneRepMaxWindow(User loggedInUser) {

        this.loggedInUser = loggedInUser;

        setTitle("Log One Rep Max");
        setSize(620, 640);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);
        setLocationRelativeTo(null);

        JPanel page = new JPanel(new BorderLayout(0, 16));
        page.setBackground(PAGE_BACKGROUND);
        page.setBorder(new EmptyBorder(24, 28, 24, 28));

        page.add(createHeader(), BorderLayout.NORTH);
        page.add(createContent(), BorderLayout.CENTER);
        page.add(createButtons(), BorderLayout.SOUTH);

        add(page);

        updateDateLabel();
        updateLatest();
        updateMode();
        setVisible(true);
    }

    // =====================================================
    // LAYOUT
    // =====================================================

    private JPanel createHeader() {

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Log One Rep Max");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(NAVY);

        JLabel subtitle = new JLabel(
                "Estimate your 1RM from a set, or enter it directly if you already know it.");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(TEXT_MUTED);

        header.add(title);
        header.add(Box.createVerticalStrut(6));
        header.add(subtitle);
        return header;
    }

    private JPanel createContent() {

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        content.add(fixedHeight(createLatestCard()));
        content.add(Box.createVerticalStrut(12));
        content.add(fixedHeight(createDateCard()));
        content.add(Box.createVerticalStrut(12));
        content.add(fixedHeight(createLiftCard()));
        content.add(Box.createVerticalGlue());
        return content;
    }

    private JPanel createLatestCard() {

        JPanel card = createCard();
        card.setBackground(LIGHT_BLUE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("Latest For This Exercise");
        title.setFont(new Font("Arial", Font.BOLD, 13));
        title.setForeground(NAVY);

        latestLabel = new JLabel(" ");
        latestLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        latestLabel.setForeground(TEXT_MUTED);

        card.add(title);
        card.add(Box.createVerticalStrut(4));
        card.add(latestLabel);
        return card;
    }

    private JPanel createDateCard() {

        JPanel card = createCard();
        card.setLayout(new BorderLayout(10, 6));

        JLabel title = new JLabel("Date");
        title.setFont(new Font("Arial", Font.BOLD, 13));
        title.setForeground(NAVY);

        JButton previousButton = new JButton("←");
        JButton nextButton = new JButton("→");

        dateLabel = new JLabel("", SwingConstants.CENTER);
        dateLabel.setFont(new Font("Arial", Font.BOLD, 15));
        dateLabel.setForeground(NAVY);

        previousButton.addActionListener(e -> {
            selectedDate = selectedDate.minusDays(1);
            updateDateLabel();
        });
        nextButton.addActionListener(e -> {
            selectedDate = selectedDate.plusDays(1);
            updateDateLabel();
        });

        JPanel navigator = new JPanel(new BorderLayout(8, 0));
        navigator.setOpaque(false);
        navigator.add(previousButton, BorderLayout.WEST);
        navigator.add(dateLabel, BorderLayout.CENTER);
        navigator.add(nextButton, BorderLayout.EAST);

        card.add(title, BorderLayout.NORTH);
        card.add(navigator, BorderLayout.CENTER);
        return card;
    }

    private JPanel createLiftCard() {

        JPanel card = createCard();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        exerciseBox = new JComboBox<>(EXERCISES);
        exerciseBox.setEditable(true);
        exerciseBox.addActionListener(e -> updateLatest());

        estimateOption = new JRadioButton("Estimate from a set", true);
        knownOption = new JRadioButton("I know my 1RM");
        for (JRadioButton option : new JRadioButton[]{estimateOption, knownOption}) {
            option.setOpaque(false);
            option.setFont(new Font("Arial", Font.BOLD, 13));
            option.setForeground(NAVY);
            option.addActionListener(e -> updateMode());
        }
        ButtonGroup modes = new ButtonGroup();
        modes.add(estimateOption);
        modes.add(knownOption);

        weightField = new JTextField();
        repsField = new JTextField();
        knownField = new JTextField();

        DocumentListener recalculate = new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { updateResult(); }
            public void removeUpdate(DocumentEvent e) { updateResult(); }
            public void changedUpdate(DocumentEvent e) { updateResult(); }
        };
        weightField.getDocument().addDocumentListener(recalculate);
        repsField.getDocument().addDocumentListener(recalculate);
        knownField.getDocument().addDocumentListener(recalculate);

        JPanel exerciseRow = formRow("Exercise", exerciseBox);

        JPanel modeRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        modeRow.setOpaque(false);
        modeRow.add(estimateOption);
        modeRow.add(Box.createHorizontalStrut(18));
        modeRow.add(knownOption);

        estimateFields = new JPanel(new GridLayout(2, 2, 12, 10));
        estimateFields.setOpaque(false);
        estimateFields.add(createFieldLabel("Weight lifted (lbs)"));
        estimateFields.add(weightField);
        estimateFields.add(createFieldLabel("Reps completed"));
        estimateFields.add(repsField);

        knownFields = new JPanel(new GridLayout(1, 2, 12, 10));
        knownFields.setOpaque(false);
        knownFields.add(createFieldLabel("One rep max (lbs)"));
        knownFields.add(knownField);

        resultLabel = new JLabel("—");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 20));
        resultLabel.setForeground(NAVY);

        JPanel resultRow = formRow("One Rep Max", resultLabel);

        noteLabel = new JLabel(" ");
        noteLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        noteLabel.setForeground(TEXT_MUTED);

        for (JComponent component : new JComponent[]{
                exerciseRow, modeRow, estimateFields, knownFields, resultRow, noteLabel}) {
            component.setAlignmentX(Component.LEFT_ALIGNMENT);
        }

        card.add(exerciseRow);
        card.add(Box.createVerticalStrut(14));
        card.add(modeRow);
        card.add(Box.createVerticalStrut(10));
        card.add(estimateFields);
        card.add(knownFields);
        card.add(Box.createVerticalStrut(14));
        card.add(resultRow);
        card.add(Box.createVerticalStrut(4));
        card.add(noteLabel);
        return card;
    }

    private JPanel createButtons() {

        JPanel panel = new JPanel(new GridLayout(1, 2, 10, 0));
        panel.setOpaque(false);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> dispose());

        JButton saveButton = new JButton("Save One Rep Max");
        saveButton.setForeground(Color.WHITE);
        saveButton.setBackground(NAVY);
        saveButton.setOpaque(true);
        saveButton.setBorderPainted(false);
        saveButton.setFocusPainted(false);
        saveButton.setFont(new Font("Arial", Font.BOLD, 14));
        saveButton.addActionListener(e -> save());

        panel.add(closeButton);
        panel.add(saveButton);
        return panel;
    }

    // =====================================================
    // BEHAVIOUR
    // =====================================================

    private void updateDateLabel() {
        dateLabel.setText(selectedDate.format(dateFormat));
    }

    private void updateMode() {
        boolean estimate = estimateOption.isSelected();
        estimateFields.setVisible(estimate);
        knownFields.setVisible(!estimate);
        updateResult();
        revalidate();
        repaint();
    }

    /** Live preview of the 1RM while the user types. */
    private void updateResult() {

        noteLabel.setForeground(TEXT_MUTED);
        try {
            double oneRepMax = calculateOneRepMax();
            if (oneRepMax > 0) {
                resultLabel.setText(String.format("%.1f lbs", oneRepMax));
                int reps = estimateOption.isSelected() ? parseReps() : 0;
                if (reps > OneRepMaxCalculator.RELIABLE_REP_LIMIT) {
                    noteLabel.setForeground(WARNING);
                    noteLabel.setText("Estimates are less accurate above "
                            + OneRepMaxCalculator.RELIABLE_REP_LIMIT + " reps. A heavier set gives a better estimate.");
                } else {
                    noteLabel.setText(estimateOption.isSelected()
                            ? "Estimated with the Epley formula: weight × (1 + reps ÷ 30)."
                            : "Logged exactly as entered.");
                }
                return;
            }
        } catch (NumberFormatException ignored) {
            // Show the placeholder until the input is valid.
        }
        resultLabel.setText("—");
        noteLabel.setText(" ");
    }

    /** The 1RM from the current inputs, or 0 if they are incomplete. */
    private double calculateOneRepMax() {
        if (estimateOption.isSelected()) {
            double weight = parseDouble(weightField);
            int reps = parseReps();
            if (weight <= 0 || reps <= 0) {
                return 0;
            }
            return OneRepMaxCalculator.estimate(weight, reps);
        }
        double known = parseDouble(knownField);
        return known > 0 ? Math.round(known * 10.0) / 10.0 : 0;
    }

    private void save() {

        String exercise = getSelectedExercise();
        if (exercise.isEmpty()) {
            showWarning("Choose or type an exercise.");
            return;
        }

        try {
            double oneRepMax = calculateOneRepMax();
            if (oneRepMax <= 0) {
                showWarning(estimateOption.isSelected()
                        ? "Enter the weight you lifted and how many reps you completed."
                        : "Enter your one rep max.");
                return;
            }

            boolean estimated = estimateOption.isSelected();
            OneRepMaxEntry entry = new OneRepMaxEntry(
                    selectedDate,
                    exercise,
                    estimated ? parseDouble(weightField) : 0,
                    estimated ? parseReps() : 0,
                    oneRepMax,
                    estimated);

            dao.save(loggedInUser.getUserId(), entry);
            updateLatest();

            JOptionPane.showMessageDialog(
                    this,
                    String.format("%s one rep max: %.1f lbs%s.%nLogged for %s.",
                            exercise,
                            oneRepMax,
                            estimated ? " (estimated)" : "",
                            selectedDate.format(dateFormat)),
                    "One Rep Max Saved",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException ex) {
            showError("Enter valid numbers. Reps must be a whole number.");
        } catch (IllegalStateException ex) {
            showError("Could not save your one rep max. " + ex.getMessage());
        }
    }

    private void updateLatest() {

        if (latestLabel == null) {
            return;
        }

        String exercise = getSelectedExercise();
        OneRepMaxEntry latest = null;
        OneRepMaxEntry best = null;
        try {
            List<OneRepMaxEntry> entries = dao.findAllForUser(loggedInUser.getUserId());
            for (OneRepMaxEntry entry : entries) {
                if (!entry.getExercise().equalsIgnoreCase(exercise)) {
                    continue;
                }
                if (latest == null || !entry.getDate().isBefore(latest.getDate())) {
                    latest = entry;
                }
                if (best == null || entry.getOneRepMax() > best.getOneRepMax()) {
                    best = entry;
                }
            }
        } catch (IllegalStateException ex) {
            latestLabel.setText("Could not load your saved one rep maxes.");
            return;
        }

        if (latest == null) {
            latestLabel.setText("No " + exercise + " one rep max logged yet");
            return;
        }

        latestLabel.setText(String.format("%s  •  %.1f lbs  •  Best %.1f lbs",
                latest.getDate().format(dateFormat), latest.getOneRepMax(), best.getOneRepMax()));
    }

    // =====================================================
    // HELPERS
    // =====================================================

    private String getSelectedExercise() {
        Object selected = exerciseBox.isEditable()
                ? exerciseBox.getEditor().getItem()
                : exerciseBox.getSelectedItem();
        return selected == null ? "" : selected.toString().trim();
    }

    private int parseReps() {
        String text = repsField.getText().trim();
        return text.isEmpty() ? 0 : Integer.parseInt(text);
    }

    private static double parseDouble(JTextField field) {
        String text = field.getText().trim();
        return text.isEmpty() ? 0 : Double.parseDouble(text);
    }

    private JPanel formRow(String label, JComponent field) {
        JPanel row = new JPanel(new GridLayout(1, 2, 12, 0));
        row.setOpaque(false);
        row.add(createFieldLabel(label));
        row.add(field);
        return row;
    }

    /** Stop BoxLayout from stretching a card taller than it needs to be. */
    private static JPanel fixedHeight(JPanel card) {
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, card.getPreferredSize().height));
        return card;
    }

    private JPanel createCard() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(15, 16, 15, 16));
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1000));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        return panel;
    }

    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(NAVY);
        return label;
    }

    private void showWarning(String message) {
        JOptionPane.showMessageDialog(this, message, "Missing Information", JOptionPane.WARNING_MESSAGE);
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Invalid Information", JOptionPane.ERROR_MESSAGE);
    }
}
