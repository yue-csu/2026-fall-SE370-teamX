package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ContentPanel extends JPanel {

    private static final Color PAGE_BACKGROUND =
            new Color(244, 247, 251);

    private static final Color CARD_BACKGROUND =
            Color.WHITE;

    private static final Color NAVY =
            new Color(11, 31, 58);

    private static final Color TEXT_MUTED =
            new Color(112, 123, 138);

    private static final Color BORDER =
            new Color(226, 232, 240);

    private static final Color ACCENT =
            new Color(51, 102, 153);

    private JLabel stepsValueLabel;
    private JLabel stepsSubtitleLabel;

    private JLabel workoutValueLabel;
    private JLabel workoutSubtitleLabel;

    private JLabel weightValueLabel;
    private JLabel weightSubtitleLabel;

    private JLabel calorieValueLabel;
    private JLabel calorieSubtitleLabel;

    private JLabel bodyFatValueLabel;
    private JLabel bodyFatSubtitleLabel;

    private JLabel fitnessStatusLabel;
    private JLabel healthStatusLabel;
    private JLabel measurementsStatusLabel;

    public ContentPanel() {

        setBackground(
                PAGE_BACKGROUND
        );

        setLayout(
                new BorderLayout(
                        0,
                        22
                )
        );

        setBorder(
                new EmptyBorder(
                        24,
                        28,
                        28,
                        28
                )
        );

        add(
                createSummarySection(),
                BorderLayout.NORTH
        );

        add(
                createMainSection(),
                BorderLayout.CENTER
        );
    }

    private JPanel createSummarySection() {

        JPanel section =
                new JPanel(
                        new BorderLayout(
                                0,
                                14
                        )
                );

        section.setOpaque(false);

        JLabel sectionTitle =
                new JLabel(
                        "Health Summary"
                );

        sectionTitle.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        sectionTitle.setForeground(
                NAVY
        );

        JPanel cards =
                new JPanel(
                        new GridLayout(
                                1,
                                3,
                                16,
                                0
                        )
                );

        cards.setOpaque(false);

        stepsValueLabel =
                createValueLabel("—");

        stepsSubtitleLabel =
                createSubtitleLabel(
                        "No entry yet"
                );

        cards.add(
                createMetricCard(
                        "Steps",
                        stepsValueLabel,
                        stepsSubtitleLabel
                )
        );

        weightValueLabel =
                createValueLabel("—");

        weightSubtitleLabel =
                createSubtitleLabel(
                        "No entry yet"
                );

        cards.add(
                createMetricCard(
                        "Weight",
                        weightValueLabel,
                        weightSubtitleLabel
                )
        );

        workoutValueLabel =
                createValueLabel("—");

        workoutSubtitleLabel =
                createSubtitleLabel(
                        "No workout yet"
                );

        cards.add(
                createMetricCard(
                        "Workout",
                        workoutValueLabel,
                        workoutSubtitleLabel
                )
        );

        section.add(
                sectionTitle,
                BorderLayout.NORTH
        );

        section.add(
                cards,
                BorderLayout.CENTER
        );

        return section;
    }

    private JPanel createMainSection() {

        JPanel section =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                16,
                                0
                        )
                );

        section.setOpaque(false);

        JPanel leftColumn =
                new JPanel(
                        new GridLayout(
                                2,
                                1,
                                0,
                                16
                        )
                );

        leftColumn.setOpaque(false);

        bodyFatValueLabel =
                createValueLabel("—");

        bodyFatSubtitleLabel =
                createSubtitleLabel(
                        "No measurement yet"
                );

        leftColumn.add(
                createMetricCard(
                        "Body Fat",
                        bodyFatValueLabel,
                        bodyFatSubtitleLabel
                )
        );

        calorieValueLabel =
                createValueLabel("—");

        calorieSubtitleLabel =
                createSubtitleLabel(
                        "No entry yet"
                );

        leftColumn.add(
                createMetricCard(
                        "Calorie Intake",
                        calorieValueLabel,
                        calorieSubtitleLabel
                )
        );

        section.add(
                leftColumn
        );

        section.add(
                createOverviewCard()
        );

        return section;
    }

    private JPanel createMetricCard(
            String title,
            JLabel valueLabel,
            JLabel subtitleLabel
    ) {

        RoundedPanel card =
                new RoundedPanel(
                        20,
                        CARD_BACKGROUND
                );

        card.setLayout(
                new BorderLayout()
        );

        card.setBorder(
                new EmptyBorder(
                        22,
                        22,
                        22,
                        22
                )
        );

        JPanel textPanel =
                new JPanel();

        textPanel.setOpaque(false);
        textPanel.setBorder(
        new EmptyBorder(
                0,
                14,
                0,
                0
        )
);

        textPanel.setLayout(
                new BoxLayout(
                        textPanel,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel titleLabel =
                new JLabel(title);

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        titleLabel.setForeground(
                TEXT_MUTED
        );

        titleLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        valueLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        subtitleLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        textPanel.add(
                titleLabel
        );

        textPanel.add(
                Box.createVerticalStrut(
                        12
                )
        );

        textPanel.add(
                valueLabel
        );

        textPanel.add(
                Box.createVerticalStrut(
                        6
                )
        );

        textPanel.add(
                subtitleLabel
        );

        JPanel accentBar =
                new JPanel();

        accentBar.setBackground(
                ACCENT
        );

        accentBar.setPreferredSize(
                new Dimension(
                        5,
                        0
                )
        );

        card.add(
                accentBar,
                BorderLayout.WEST
        );

        card.add(
                textPanel,
                BorderLayout.CENTER
        );

        return card;
    }

    private JLabel createValueLabel(
            String text
    ) {

        JLabel label =
                new JLabel(text);

        label.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        28
                )
        );

        label.setForeground(
                NAVY
        );

        return label;
    }

    private JLabel createSubtitleLabel(
            String text
    ) {

        JLabel label =
                new JLabel(text);

        label.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        label.setForeground(
                TEXT_MUTED
        );

        return label;
    }

    private JPanel createOverviewCard() {

        RoundedPanel card =
                new RoundedPanel(
                        20,
                        CARD_BACKGROUND
                );

        card.setLayout(
                new BorderLayout(
                        0,
                        18
                )
        );

        card.setBorder(
                new EmptyBorder(
                        24,
                        24,
                        24,
                        24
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
                new JLabel(
                        "Today's Overview"
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        20
                )
        );

        title.setForeground(
                NAVY
        );

        JLabel subtitle =
                new JLabel(
                        "Your latest health information will appear here."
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

        heading.add(title);

        heading.add(
                Box.createVerticalStrut(
                        6
                )
        );

        heading.add(subtitle);

        JPanel statusList =
                new JPanel();

        statusList.setOpaque(false);

        statusList.setLayout(
                new BoxLayout(
                        statusList,
                        BoxLayout.Y_AXIS
                )
        );

        fitnessStatusLabel =
                createStatusValue(
                        "No fitness entry yet"
                );

        healthStatusLabel =
                createStatusValue(
                        "No health entry yet"
                );

        measurementsStatusLabel =
                createStatusValue(
                        "No measurements yet"
                );

        statusList.add(
                createStatusRow(
                        "Fitness",
                        fitnessStatusLabel
                )
        );

        statusList.add(
                Box.createVerticalStrut(
                        12
                )
        );

        statusList.add(
                createStatusRow(
                        "Health",
                        healthStatusLabel
                )
        );

        statusList.add(
                Box.createVerticalStrut(
                        12
                )
        );

        statusList.add(
                createStatusRow(
                        "Measurements",
                        measurementsStatusLabel
                )
        );

        JLabel hint =
                new JLabel(
                        "<html>" +
                        "Use the Quick Actions menu to add information. " +
                        "Entries update during the current session." +
                        "</html>"
                );

        hint.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        hint.setForeground(
                TEXT_MUTED
        );

        card.add(
                heading,
                BorderLayout.NORTH
        );

        card.add(
                statusList,
                BorderLayout.CENTER
        );

        card.add(
                hint,
                BorderLayout.SOUTH
        );

        return card;
    }

    private JLabel createStatusValue(
            String text
    ) {

        JLabel label =
                new JLabel(text);

        label.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        label.setForeground(
                TEXT_MUTED
        );

        return label;
    }

    private JPanel createStatusRow(
            String label,
            JLabel statusLabel
    ) {

        JPanel row =
                new JPanel(
                        new BorderLayout()
                );

        row.setOpaque(false);

        row.setBorder(
                BorderFactory.createMatteBorder(
                        0,
                        0,
                        1,
                        0,
                        BORDER
                )
        );

        JLabel labelText =
                new JLabel(label);

        labelText.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        labelText.setForeground(
                NAVY
        );

        row.add(
                labelText,
                BorderLayout.WEST
        );

        row.add(
                statusLabel,
                BorderLayout.EAST
        );

        return row;
    }

    // FITNESS
    public void updateFitnessData(
            String exercise,
            int reps,
            int sets,
            int steps
    ) {

        stepsValueLabel.setText(
                String.format(
                        "%,d",
                        steps
                )
        );

        stepsSubtitleLabel.setText(
                "Today"
        );

        workoutValueLabel.setText(
                exercise
        );

        workoutSubtitleLabel.setText(
                sets
                        +
                " sets × "
                        +
                reps
                        +
                " reps"
        );

        fitnessStatusLabel.setText(
                exercise
                        +
                " • "
                        +
                sets
                        +
                " × "
                        +
                reps
                        +
                " • "
                        +
                String.format(
                        "%,d",
                        steps
                )
                        +
                " steps"
        );

        refreshDashboard();
    }

    // HEALTH
    public void updateHealthData(
            int calories,
            double sleep,
            double weight
    ) {

        weightValueLabel.setText(
                String.format(
                        "%.1f lb",
                        weight
                )
        );

        weightSubtitleLabel.setText(
                "Today"
        );

        calorieValueLabel.setText(
                String.format(
                        "%,d",
                        calories
                )
        );

        calorieSubtitleLabel.setText(
                "Calories today"
        );

        healthStatusLabel.setText(
                String.format(
                        "%,d cal • %.1f hr sleep • %.1f lb",
                        calories,
                        sleep,
                        weight
                )
        );

        refreshDashboard();
    }

    // MEASUREMENTS
    public void updateMeasurementsData(
            double bodyFat,
            double chest,
            double abdomen,
            double thigh
    ) {

        bodyFatValueLabel.setText(
                String.format(
                        "%.1f%%",
                        bodyFat
                )
        );

        bodyFatSubtitleLabel.setText(
                "Latest measurement"
        );

        measurementsStatusLabel.setText(
                String.format(
                        "Chest %.1f in • Abdomen %.1f in • Thigh %.1f in",
                        chest,
                        abdomen,
                        thigh
                )
        );

        refreshDashboard();
    }

    private void refreshDashboard() {

        revalidate();
        repaint();
    }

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

            super.paintComponent(g);
        }
    }
}