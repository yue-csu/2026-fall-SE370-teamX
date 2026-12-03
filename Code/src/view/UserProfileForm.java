package view;

import model.User;
import dao.UserDAO;
import model.UserProfile;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class UserProfileForm extends JFrame {

    private static final Color NAVY =
            new Color(11, 31, 58);

    private static final Color PAGE_BACKGROUND =
            new Color(244, 247, 251);

    private static final Color TEXT_MUTED =
            new Color(112, 123, 138);

    private final User loggedInUser;

    private JSpinner ageSpinner;

    private JComboBox<Integer> feetBox;
    private JComboBox<Integer> inchesBox;

    private JTextField weightField;

    private JComboBox<String> activityLevelBox;

    public UserProfileForm(
            User loggedInUser
    ) {

        this.loggedInUser =
                loggedInUser;

        buildWindow();

        loadExistingProfile();

        setVisible(true);
    }

    // =====================================================
    // WINDOW
    // =====================================================

    private void buildWindow() {

        setTitle(
                "Profile Settings"
        );

        setSize(
                560,
                560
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
                                18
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
                createForm(),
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
                        "Profile Settings"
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
                        "Your profile helps create personalized fitness recommendations."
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
                        5
                )
        );

        header.add(
                subtitle
        );

        return header;
    }

    // =====================================================
    // FORM
    // =====================================================

    private JPanel createForm() {

        JPanel card =
                new JPanel();

        card.setBackground(
                Color.WHITE
        );

        card.setBorder(
                new EmptyBorder(
                        20,
                        20,
                        20,
                        20
                )
        );

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        // =================================================
        // AGE
        // =================================================

        JLabel ageLabel =
                createFieldLabel(
                        "Age"
                );

        ageLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        ageSpinner =
                new JSpinner(
                        new SpinnerNumberModel(
                                18,
                                13,
                                100,
                                1
                        )
                );

        ageSpinner.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        38
                )
        );

        ageSpinner.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        card.add(
                ageLabel
        );

        card.add(
                Box.createVerticalStrut(
                        6
                )
        );

        card.add(
                ageSpinner
        );

        card.add(
                Box.createVerticalStrut(
                        16
                )
        );

        // =================================================
        // HEIGHT
        // =================================================

        JLabel heightLabel =
                createFieldLabel(
                        "Height"
                );

        heightLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        JLabel heightHelp =
                new JLabel(
                        "Enter your height in feet and inches."
                );

        heightHelp.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        11
                )
        );

        heightHelp.setForeground(
                TEXT_MUTED
        );

        heightHelp.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        Integer[] feetOptions = {
                3,
                4,
                5,
                6,
                7,
                8
        };

        Integer[] inchOptions = {
                0,
                1,
                2,
                3,
                4,
                5,
                6,
                7,
                8,
                9,
                10,
                11
        };

        feetBox =
                new JComboBox<>(
                        feetOptions
                );

        inchesBox =
                new JComboBox<>(
                        inchOptions
                );

        feetBox.setSelectedItem(
                5
        );

        inchesBox.setSelectedItem(
                8
        );

        JPanel heightRow =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                12,
                                0
                        )
                );

        heightRow.setOpaque(false);

        heightRow.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        65
                )
        );

        heightRow.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        heightRow.add(
                createHeightField(
                        "Feet",
                        feetBox
                )
        );

        heightRow.add(
                createHeightField(
                        "Inches",
                        inchesBox
                )
        );

        card.add(
                heightLabel
        );

        card.add(
                Box.createVerticalStrut(
                        3
                )
        );

        card.add(
                heightHelp
        );

        card.add(
                Box.createVerticalStrut(
                        8
                )
        );

        card.add(
                heightRow
        );

        card.add(
                Box.createVerticalStrut(
                        16
                )
        );

        // =================================================
        // WEIGHT
        // =================================================

        JLabel weightLabel =
                createFieldLabel(
                        "Current Weight (lbs)"
                );

        weightLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        weightField =
                new JTextField();

        weightField.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        38
                )
        );

        weightField.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        weightField.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        card.add(
                weightLabel
        );

        card.add(
                Box.createVerticalStrut(
                        6
                )
        );

        card.add(
                weightField
        );

        card.add(
                Box.createVerticalStrut(
                        16
                )
        );

        // =================================================
        // ACTIVITY LEVEL
        // =================================================

        JLabel activityLabel =
                createFieldLabel(
                        "Activity Level"
                );

        activityLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        String[] activityOptions = {
                "Select activity level...",
                "Sedentary",
                "Lightly Active",
                "Moderately Active",
                "Very Active"
        };

        activityLevelBox =
                new JComboBox<>(
                        activityOptions
                );

        activityLevelBox.setMaximumSize(
                new Dimension(
                        Integer.MAX_VALUE,
                        38
                )
        );

        activityLevelBox.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        card.add(
                activityLabel
        );

        card.add(
                Box.createVerticalStrut(
                        6
                )
        );

        card.add(
                activityLevelBox
        );

        return card;
    }

    // =====================================================
    // HEIGHT FIELD
    // =====================================================

    private JPanel createHeightField(
            String labelText,
            JComboBox<Integer> box
    ) {

        JPanel panel =
                new JPanel();

        panel.setOpaque(false);

        panel.setLayout(
                new BorderLayout(
                        0,
                        5
                )
        );

        JLabel label =
                new JLabel(
                        labelText
                );

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        12
                )
        );

        label.setForeground(
                NAVY
        );

        panel.add(
                label,
                BorderLayout.NORTH
        );

        panel.add(
                box,
                BorderLayout.CENTER
        );

        return panel;
    }

    // =====================================================
    // LOAD PROFILE
    // =====================================================

    private void loadExistingProfile() {

        UserProfile profile =
                loggedInUser
                        .getProfile();

        if (
                profile == null
        ) {

            return;
        }

        ageSpinner.setValue(
                profile.getAge()
        );

        // Height is stored internally as total inches.
        int totalInches =
                (int)
                        Math.round(
                                profile.getHeight()
                        );

        int feet =
                totalInches / 12;

        int inches =
                totalInches % 12;

        if (
                feet >= 3
                        &&
                feet <= 8
        ) {

            feetBox.setSelectedItem(
                    feet
            );
        }

        if (
                inches >= 0
                        &&
                inches <= 11
        ) {

            inchesBox.setSelectedItem(
                    inches
            );
        }

        if (
                profile.getWeight()
                        >
                0
        ) {

            weightField.setText(
                    String.valueOf(
                            profile.getWeight()
                    )
            );
        }

        if (
                profile.getActivityLevel()
                        !=
                null
        ) {

            activityLevelBox.setSelectedItem(
                    profile.getActivityLevel()
            );
        }
    }

    // =====================================================
    // SAVE PROFILE
    // =====================================================

    private void saveProfile() {

        try {

            int age =
                    ((Number)
                            ageSpinner
                                    .getValue())
                            .intValue();

            int feet =
                    (Integer)
                            feetBox
                                    .getSelectedItem();

            int inches =
                    (Integer)
                            inchesBox
                                    .getSelectedItem();

            double weight =
                    Double.parseDouble(
                            weightField
                                    .getText()
                                    .trim()
                    );

            String activityLevel =
                    (String)
                            activityLevelBox
                                    .getSelectedItem();

            if (
                    weight <= 0
            ) {

                showError(
                        "Weight must be greater than zero."
                );

                return;
            }

            if (
                    activityLevelBox
                            .getSelectedIndex()
                            ==
                    0
            ) {

                showError(
                        "Choose your activity level."
                );

                return;
            }

            // Store height as total inches.
            double totalHeightInches =
                    (
                            feet
                                    *
                            12
                    )
                            +
                    inches;

            UserProfile profile =
                    loggedInUser
                            .getProfile();

            if (
                    profile == null
            ) {

                profile =
                        new UserProfile(
                                loggedInUser
                                        .getUserId(),
                                loggedInUser
                                        .getUserId(),
                                age,
                                totalHeightInches,
                                weight,
                                activityLevel
                        );

                loggedInUser.setProfile(
                        profile
                );

            } else {

                profile.setAge(
                        age
                );

                profile.setHeight(
                        totalHeightInches
                );

                profile.setWeight(
                        weight
                );

                profile.setActivityLevel(
                        activityLevel
                );
            }

            new UserDAO().updateUser(loggedInUser);

            JOptionPane.showMessageDialog(
                    this,
                    "Profile saved successfully.",
                    "Profile Saved",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (
                NumberFormatException ex
        ) {

            showError(
                    "Enter a valid current weight."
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
                new JButton(
                        "Close"
                );

        JButton saveButton =
                createPrimaryButton(
                        "Save Profile"
                );

        closeButton.addActionListener(
                e -> dispose()
        );

        saveButton.addActionListener(
                e -> saveProfile()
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

    private void showError(
            String message
    ) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "Invalid Profile",
                JOptionPane.ERROR_MESSAGE
        );
    }
}