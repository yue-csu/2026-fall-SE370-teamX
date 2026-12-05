package view;

import dao.DailyRecordDAO;

import model.DailyRecord;
import model.User;
import model.UserProfile;

import service.BodyFatCalculator;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MeasurementWindow extends JFrame {

    private static final Color NAVY =
            new Color(11, 31, 58);

    private static final Color PAGE_BACKGROUND =
            new Color(244, 247, 251);

    private static final Color TEXT_MUTED =
            new Color(112, 123, 138);

    private static final Color LIGHT_BLUE =
            new Color(235, 242, 250);

    private final ContentPanel contentPanel;
    private final User loggedInUser;

    private LocalDate selectedDate =
            LocalDate.now();

    private final DateTimeFormatter dateFormat =
            DateTimeFormatter.ofPattern(
                    "MMMM d, yyyy"
            );

    private JLabel dateLabel;
    private JLabel lastRecordedLabel;

    private JTextField ageField;
    private JLabel bodyFatResultLabel;
    private JTextField chestField;
    private JTextField abdomenField;
    private JTextField thighField;

    public MeasurementWindow(
            ContentPanel contentPanel,
            User loggedInUser
    ) {

        this.contentPanel =
                contentPanel;

        this.loggedInUser =
                loggedInUser;

        buildWindow();

        loadSelectedDate();

        updateLastRecorded();

        setVisible(true);
    }

    // =====================================================
    // WINDOW
    // =====================================================

    private void buildWindow() {

        setTitle(
                "Body Measurement Check-In"
        );

        setSize(
                620,
                700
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
                                16
                        )
                );

        page.setBackground(
                PAGE_BACKGROUND
        );

        page.setBorder(
                new EmptyBorder(
                        24,
                        28,
                        24,
                        28
                )
        );

        page.add(
                createHeader(),
                BorderLayout.NORTH
        );

        page.add(
                createContent(),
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
                        "Body Measurement Check-In"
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
                        "<html>"
                                +
                        "Measurements do not need to be recorded every day. "
                                +
                        "Add a check-in whenever you want to track changes over time."
                                +
                        "</html>"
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

        header.add(
                title
        );

        header.add(
                Box.createVerticalStrut(
                        6
                )
        );

        header.add(
                subtitle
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
                createLastRecordedCard()
        );

        content.add(
                Box.createVerticalStrut(
                        12
                )
        );

        content.add(
                createDateCard()
        );

        content.add(
                Box.createVerticalStrut(
                        12
                )
        );

        content.add(
                createMeasurementCard()
        );

        return content;
    }

    // =====================================================
    // LAST RECORDED
    // =====================================================

    private JPanel createLastRecordedCard() {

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
                        75
                )
        );

        card.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel title =
                new JLabel(
                        "Latest Measurement"
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        title.setForeground(
                NAVY
        );

        lastRecordedLabel =
                new JLabel(
                        "No measurements recorded yet"
                );

        lastRecordedLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        lastRecordedLabel.setForeground(
                TEXT_MUTED
        );

        card.add(
                title,
                BorderLayout.NORTH
        );

        card.add(
                lastRecordedLabel,
                BorderLayout.SOUTH
        );

        return card;
    }

    // =====================================================
    // DATE CARD
    // =====================================================

    private JPanel createDateCard() {

        JPanel card =
                createCard();

        card.setLayout(
                new BorderLayout(
                        10,
                        0
                )
        );

        JLabel title =
                new JLabel(
                        "Check-In Date"
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        title.setForeground(
                NAVY
        );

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
                        15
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

                    loadSelectedDate();
                }
        );

        nextButton.addActionListener(
                e -> {

                    selectedDate =
                            selectedDate.plusDays(
                                    1
                            );

                    loadSelectedDate();
                }
        );

        JPanel navigator =
                new JPanel(
                        new BorderLayout(
                                8,
                                0
                        )
                );

        navigator.setOpaque(false);

        navigator.add(
                previousButton,
                BorderLayout.WEST
        );

        navigator.add(
                dateLabel,
                BorderLayout.CENTER
        );

        navigator.add(
                nextButton,
                BorderLayout.EAST
        );

        card.add(
                title,
                BorderLayout.NORTH
        );

        card.add(
                navigator,
                BorderLayout.CENTER
        );

        return card;
    }

    // =====================================================
    // MEASUREMENT CARD
    // =====================================================

    private JPanel createMeasurementCard() {

        JPanel card =
                createCard();

        card.setLayout(
                new BorderLayout(
                        0,
                        12
                )
        );

        JLabel title =
                new JLabel(
                        "Measurements"
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        title.setForeground(
                NAVY
        );

        JLabel help =
                new JLabel(
                        "Enter your 3 caliper skinfolds in millimetres. Body fat is calculated for you."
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

        JPanel heading =
                new JPanel();

        heading.setOpaque(false);

        heading.setLayout(
                new BoxLayout(
                        heading,
                        BoxLayout.Y_AXIS
                )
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
                help
        );

        ageField =
                new JTextField();

        UserProfile profile =
                loggedInUser.getProfile();

        if (
                profile != null
                        &&
                profile.getAge() > 0
        ) {

            ageField.setText(
                    String.valueOf(
                            profile.getAge()
                    )
            );
        }

        bodyFatResultLabel =
                new JLabel(
                        "—"
                );

        bodyFatResultLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        bodyFatResultLabel.setForeground(
                NAVY
        );

        chestField =
                new JTextField();

        abdomenField =
                new JTextField();

        thighField =
                new JTextField();

        JPanel fields =
                new JPanel(
                        new GridLayout(
                                5,
                                2,
                                12,
                                12
                        )
                );

        fields.setOpaque(false);

        fields.add(
                createFieldLabel(
                        "Age (years)"
                )
        );

        fields.add(
                ageField
        );

        fields.add(
                createFieldLabel(
                        "Chest skinfold (mm)"
                )
        );

        fields.add(
                chestField
        );

        fields.add(
                createFieldLabel(
                        "Abdomen skinfold (mm)"
                )
        );

        fields.add(
                abdomenField
        );

        fields.add(
                createFieldLabel(
                        "Thigh skinfold (mm)"
                )
        );

        fields.add(
                thighField
        );

        fields.add(
                createFieldLabel(
                        "Body Fat (calculated)"
                )
        );

        fields.add(
                bodyFatResultLabel
        );

        DocumentListener recalculate =
                new DocumentListener() {
                    public void insertUpdate(DocumentEvent e) { updateBodyFatPreview(); }
                    public void removeUpdate(DocumentEvent e) { updateBodyFatPreview(); }
                    public void changedUpdate(DocumentEvent e) { updateBodyFatPreview(); }
                };

        ageField.getDocument().addDocumentListener(recalculate);
        chestField.getDocument().addDocumentListener(recalculate);
        abdomenField.getDocument().addDocumentListener(recalculate);
        thighField.getDocument().addDocumentListener(recalculate);

        card.add(
                heading,
                BorderLayout.NORTH
        );

        card.add(
                fields,
                BorderLayout.CENTER
        );

        return card;
    }

    // =====================================================
    // LOAD DATE
    // =====================================================

    private void loadSelectedDate() {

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

            clearFields();

            return;
        }

        setFieldValue(
                chestField,
                record.getChest()
        );

        setFieldValue(
                abdomenField,
                record.getAbdomen()
        );

        setFieldValue(
                thighField,
                record.getThigh()
        );
    }

    // =====================================================
    // LATEST MEASUREMENT
    // =====================================================

    private void updateLastRecorded() {

        DailyRecord latest =
                getLatestMeasurementRecord();

        if (
                latest == null
        ) {

            lastRecordedLabel.setText(
                    "No measurements recorded yet"
            );

            return;
        }

        StringBuilder text =
                new StringBuilder();

        text.append(
                latest
                        .getDate()
                        .format(
                                dateFormat
                        )
        );

        if (
                latest.getBodyFat()
                        >
                0
        ) {

            text.append(
                    String.format(
                            "  •  %.1f%% body fat",
                            latest.getBodyFat()
                    )
            );
        }

        if (
                latest.getChest()
                        >
                0
        ) {

            text.append(
                    String.format(
                            "  •  Chest %.1f mm",
                            latest.getChest()
                    )
            );
        }

        lastRecordedLabel.setText(
                text.toString()
        );
    }

    private DailyRecord getLatestMeasurementRecord() {

        DailyRecord latest =
                null;

        for (
                DailyRecord record
                :
                loggedInUser
                        .getDailyRecords()
        ) {

            if (
                    !hasMeasurements(
                            record
                    )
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

    private boolean hasMeasurements(
            DailyRecord record
    ) {

        return record.getBodyFat() > 0
                ||
                record.getChest() > 0
                ||
                record.getAbdomen() > 0
                ||
                record.getThigh() > 0;
    }

    // =====================================================
    // SAVE
    // =====================================================

    private void saveMeasurement() {

        try {

            double chest =
                    parseOptionalDouble(
                            chestField
                    );

            double abdomen =
                    parseOptionalDouble(
                            abdomenField
                    );

            double thigh =
                    parseOptionalDouble(
                            thighField
                    );

            if (
                    chest <= 0
                            ||
                    abdomen <= 0
                            ||
                    thigh <= 0
            ) {

                showWarning(
                        "Enter all three skinfolds (chest, abdomen and thigh) in mm."
                );

                return;
            }

            int age =
                    parseAge();

            if (
                    age <= 0
            ) {

                showWarning(
                        "Enter your age. The caliper formula needs it to calculate body fat."
                );

                return;
            }

            double bodyFat =
                    BodyFatCalculator.bodyFatPercent(
                            chest,
                            abdomen,
                            thigh,
                            age
                    );

            DailyRecord record =
                    loggedInUser
                            .getOrCreateDailyRecord(
                                    selectedDate
                            );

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
            new DailyRecordDAO().save(loggedInUser.getUserId(), record);

            updateLastRecorded();

            DailyRecord latest =
                    getLatestMeasurementRecord();

            if (
                    latest != null
                            &&
                    latest.getDate()
                            .equals(
                                    selectedDate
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

            JOptionPane.showMessageDialog(
                    this,
                    String.format(
                            "Your body fat is %.1f%%.%nLogged for %s.",
                            bodyFat,
                            selectedDate.format(
                                    dateFormat
                            )
                    ),
                    "Measurement Saved",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (
                NumberFormatException ex
        ) {

            showError(
                    "Enter valid numbers for your age and measurements."
            );
        }
    }

    // =====================================================
    // BUTTONS
    // =====================================================

    private JPanel createButtons() {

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
                        "Save Measurement"
                );

        closeButton.addActionListener(
                e -> dispose()
        );

        saveButton.addActionListener(
                e -> saveMeasurement()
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
    // HELPERS
    // =====================================================

    private void clearFields() {

        chestField.setText(
                ""
        );

        abdomenField.setText(
                ""
        );

        thighField.setText(
                ""
        );
    }

    private void setFieldValue(
            JTextField field,
            double value
    ) {

        if (
                value > 0
        ) {

            field.setText(
                    String.valueOf(
                            value
                    )
            );

        } else {

            field.setText(
                    ""
            );
        }
    }

    private double parseOptionalDouble(
            JTextField field
    ) {

        String text =
                field
                        .getText()
                        .trim();

        if (
                text.isEmpty()
        ) {

            return 0;
        }

        return Double.parseDouble(
                text
        );
    }

    /** Age from the field, or 0 when blank. Throws NumberFormatException when not a number. */
    private int parseAge() {

        String text =
                ageField
                        .getText()
                        .trim();

        if (
                text.isEmpty()
        ) {

            return 0;
        }

        return Integer.parseInt(
                text
        );
    }

    /** Live preview of the calculated body fat while the user types. */
    private void updateBodyFatPreview() {

        if (
                bodyFatResultLabel == null
        ) {

            return;
        }

        try {

            double chest = parseOptionalDouble(chestField);
            double abdomen = parseOptionalDouble(abdomenField);
            double thigh = parseOptionalDouble(thighField);
            int age = parseAge();

            if (
                    chest > 0
                            &&
                    abdomen > 0
                            &&
                    thigh > 0
                            &&
                    age > 0
            ) {

                bodyFatResultLabel.setText(
                        String.format(
                                "%.1f%%",
                                BodyFatCalculator.bodyFatPercent(
                                        chest,
                                        abdomen,
                                        thigh,
                                        age
                                )
                        )
                );

                return;
            }

        } catch (
                NumberFormatException ignored
        ) {
            // Fall through to the placeholder until the input is valid.
        }

        bodyFatResultLabel.setText(
                "—"
        );
    }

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
                        14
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