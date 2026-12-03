package view;

import model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class NavPanel extends JPanel {

    private static final Color NAVY =
            new Color(11, 31, 58);

    private static final Color NAVY_LIGHT =
            new Color(24, 49, 82);

    private static final Color NAVY_HOVER =
            new Color(34, 65, 104);

    private static final Color TEXT_MUTED =
            new Color(176, 190, 208);

    private final ContentPanel contentPanel;
    private final User loggedInUser;

    public NavPanel(
            ContentPanel contentPanel,
            User loggedInUser
    ) {

        this.contentPanel =
                contentPanel;

        this.loggedInUser =
                loggedInUser;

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
    }

    // =====================================================
    // BRAND
    // =====================================================

    private JPanel createBrandSection() {

        JPanel panel =
                new JPanel();

        panel.setOpaque(
                false
        );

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

        wrapper.setOpaque(
                false
        );

        wrapper.setLayout(
                new BoxLayout(
                        wrapper,
                        BoxLayout.Y_AXIS
                )
        );

        wrapper.setBorder(
                new EmptyBorder(
                        55,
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

        // FITNESS

        fitnessButton.addActionListener(
                e -> new InputWindow(
                        contentPanel,
                        loggedInUser
                )
        );

        // HEALTH

        healthButton.addActionListener(
                e -> new InputWindow(
                        contentPanel,
                        loggedInUser,
                        "health"
                )
        );

        // MEASUREMENTS

        measurementsButton
                .addActionListener(
                        e -> new InputWindow(
                                contentPanel,
                                loggedInUser,
                                "measurements"
                        )
                );

        // GOALS

        goalsButton.addActionListener(
                e -> new GoalWindow(
                        loggedInUser
                )
        );

        // ADD BUTTONS

        wrapper.add(
                sectionLabel
        );

        wrapper.add(
                Box.createVerticalStrut(
                        14
                )
        );

        wrapper.add(
                fitnessButton
        );

        wrapper.add(
                Box.createVerticalStrut(
                        12
                )
        );

        wrapper.add(
                healthButton
        );

        wrapper.add(
                Box.createVerticalStrut(
                        12
                )
        );

        wrapper.add(
                measurementsButton
        );

        wrapper.add(
                Box.createVerticalStrut(
                        12
                )
        );

        wrapper.add(
                goalsButton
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

        button.setFocusPainted(
                false
        );

        button.setBorderPainted(
                false
        );

        button.setOpaque(
                true
        );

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
                        48
                )
        );

        button.setPreferredSize(
                new Dimension(
                        200,
                        48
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
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        card.setBorder(
                new EmptyBorder(
                        18,
                        18,
                        18,
                        18
                )
        );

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

        JLabel message =
                new JLabel(
                        "<html>"
                                +
                        "Complete your profile, set "
                                +
                        "your fitness goal, and log "
                                +
                        "daily activity to receive "
                                +
                        "personalized recommendations."
                                +
                        "</html>"
                );

        message.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        message.setForeground(
                TEXT_MUTED
        );

        card.add(
                title
        );

        card.add(
                Box.createVerticalStrut(
                        8
                )
        );

        card.add(
                message
        );

        return card;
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

            setOpaque(
                    false
            );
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