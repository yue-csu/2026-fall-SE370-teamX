package view;

import model.User;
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

    private JTextField ageField;
    private JTextField heightField;
    private JTextField weightField;

    private JComboBox<String> activityLevelBox;

    public UserProfileForm(
            User loggedInUser
    ) {

        this.loggedInUser =
                loggedInUser;

        buildWindow();

        loadExistingProfile();

        setVisible(
                true
        );
    }

    // =====================================================
    // WINDOW
    // =====================================================

    private void buildWindow() {

        setTitle(
                "Profile Settings"
        );

        setSize(
                600,
                550
        );

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setLocationRelativeTo(
                null
        );

        setResizable(
                false
        );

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
                        30,
                        24,
                        30
                )
        );

        // HEADER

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
                        "Used to personalize your goals and recommendations."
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

        // FORM

        JPanel card =
                new JPanel(
                        new GridBagLayout()
                );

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

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;

        gbc.fill =
                GridBagConstraints.HORIZONTAL;

        gbc.insets =
                new Insets(
                        6,
                        0,
                        6,
                        0
                );

        // AGE

        card.add(
                createLabel(
                        "Age"
                ),
                gbc
        );

        gbc.gridy++;

        ageField =
                createField();

        card.add(
                ageField,
                gbc
        );

        // HEIGHT

        gbc.gridy++;

        card.add(
                createLabel(
                        "Height (inches)"
                ),
                gbc
        );

        gbc.gridy++;

        heightField =
                createField();

        card.add(
                heightField,
                gbc
        );

        // WEIGHT

        gbc.gridy++;

        card.add(
                createLabel(
                        "Current Weight (lbs)"
                ),
                gbc
        );

        gbc.gridy++;

        weightField =
                createField();

        card.add(
                weightField,
                gbc
        );

        // ACTIVITY

        gbc.gridy++;

        card.add(
                createLabel(
                        "Activity Level"
                ),
                gbc
        );

        gbc.gridy++;

        String[] activityLevels = {
                "Select activity level...",
                "Sedentary",
                "Lightly Active",
                "Moderately Active",
                "Very Active"
        };

        activityLevelBox =
                new JComboBox<>(
                        activityLevels
                );

        activityLevelBox.setPreferredSize(
                new Dimension(
                        500,
                        38
                )
        );

        card.add(
                activityLevelBox,
                gbc
        );

        // BUTTONS

        JPanel buttons =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                12,
                                0
                        )
                );

        buttons.setOpaque(
                false
        );

        JButton closeButton =
                new JButton(
                        "Close"
                );

        JButton saveButton =
                new JButton(
                        "Save Profile"
                );

        saveButton.setForeground(
                Color.WHITE
        );

        saveButton.setBackground(
                NAVY
        );

        saveButton.setOpaque(
                true
        );

        saveButton.setBorderPainted(
                false
        );

        saveButton.setFocusPainted(
                false
        );

        saveButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        closeButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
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

        page.add(
                header,
                BorderLayout.NORTH
        );

        page.add(
                card,
                BorderLayout.CENTER
        );

        page.add(
                buttons,
                BorderLayout.SOUTH
        );

        add(
                page
        );
    }

    // =====================================================
    // LOAD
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

        ageField.setText(
                String.valueOf(
                        profile.getAge()
                )
        );

        heightField.setText(
                String.valueOf(
                        profile.getHeight()
                )
        );

        weightField.setText(
                String.valueOf(
                        profile.getWeight()
                )
        );

        activityLevelBox.setSelectedItem(
                profile.getActivityLevel()
        );
    }

    // =====================================================
    // SAVE
    // =====================================================

    private void saveProfile() {

        try {

            int age =
                    Integer.parseInt(
                            ageField
                                    .getText()
                                    .trim()
                    );

            double height =
                    Double.parseDouble(
                            heightField
                                    .getText()
                                    .trim()
                    );

            double weight =
                    Double.parseDouble(
                            weightField
                                    .getText()
                                    .trim()
                    );

            if (
                    age < 13
                            ||
                    age > 120
            ) {

                showError(
                        "Enter a valid age."
                );

                return;
            }

            if (
                    height < 36
                            ||
                    height > 96
            ) {

                showError(
                        "Enter a valid height in inches."
                );

                return;
            }

            if (
                    weight < 50
                            ||
                    weight > 1000
            ) {

                showError(
                        "Enter a valid weight."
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
                        "Choose an activity level."
                );

                return;
            }

            String activityLevel =
                    (String)
                            activityLevelBox
                                    .getSelectedItem();

            UserProfile profile =
                    loggedInUser
                            .getProfile();

            // CREATE PROFILE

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
                                height,
                                weight,
                                activityLevel
                        );

                loggedInUser.setProfile(
                        profile
                );

            } else {

                // UPDATE EXISTING PROFILE

                profile.setAge(
                        age
                );

                profile.setHeight(
                        height
                );

                profile.setWeight(
                        weight
                );

                profile.setActivityLevel(
                        activityLevel
                );
            }

            JOptionPane.showMessageDialog(
                    this,
                    "Profile saved successfully.",
                    "Profile Saved",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (
                NumberFormatException exception
        ) {

            showError(
                    "Age, height, and weight must be numbers."
            );
        }
    }

    // =====================================================
    // HELPERS
    // =====================================================

    private JLabel createLabel(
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

    private JTextField createField() {

        JTextField field =
                new JTextField();

        field.setPreferredSize(
                new Dimension(
                        500,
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