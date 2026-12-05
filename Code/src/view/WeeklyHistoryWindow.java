package view;

import model.DailyRecord;
import model.User;
import model.WorkoutExercise;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;

public class WeeklyHistoryWindow
        extends JFrame {

    private final User user;

    private LocalDate weekStart;

    private final JPanel daysPanel;

    private final JLabel weekLabel;

    private final DateTimeFormatter dayFormat =
            DateTimeFormatter.ofPattern(
                    "EEEE, MMM d"
            );

    public WeeklyHistoryWindow(
            User user,
            LocalDate referenceDate
    ) {

        this.user =
                user;

        this.weekStart =
                referenceDate.with(
                        TemporalAdjusters
                                .previousOrSame(
                                        DayOfWeek.MONDAY
                                )
                );

        setTitle(
                "Weekly History"
        );

        setSize(
                760,
                720
        );

        setDefaultCloseOperation(
                JFrame.DISPOSE_ON_CLOSE
        );

        setLocationRelativeTo(
                null
        );

        JPanel page =
                new JPanel(
                        new BorderLayout(
                                0,
                                12
                        )
                );

        page.setBackground(
                new Color(
                        244,
                        247,
                        251
                )
        );

        page.setBorder(
                new EmptyBorder(
                        20,
                        22,
                        20,
                        22
                )
        );

        JLabel title =
                new JLabel(
                        "Weekly History"
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        25
                )
        );

        title.setForeground(
                new Color(
                        11,
                        31,
                        58
                )
        );

        weekLabel =
                new JLabel(
                        "",
                        SwingConstants.CENTER
                );

        weekLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        JButton previousWeek =
                new JButton(
                        "←"
                );

        JButton nextWeek =
                new JButton(
                        "→"
                );

        JPanel weekNavigation =
                new JPanel(
                        new BorderLayout()
                );

        weekNavigation.setOpaque(
                false
        );

        weekNavigation.add(
                previousWeek,
                BorderLayout.WEST
        );

        weekNavigation.add(
                weekLabel,
                BorderLayout.CENTER
        );

        weekNavigation.add(
                nextWeek,
                BorderLayout.EAST
        );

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

        header.add(
                title
        );

        header.add(
                Box.createVerticalStrut(
                        10
                )
        );

        header.add(
                weekNavigation
        );

        daysPanel =
                new JPanel();

        daysPanel.setOpaque(
                false
        );

        daysPanel.setLayout(
                new BoxLayout(
                        daysPanel,
                        BoxLayout.Y_AXIS
                )
        );

        JScrollPane scrollPane =
                new JScrollPane(
                        daysPanel
                );

        scrollPane.setBorder(
                null
        );

        scrollPane
                .getVerticalScrollBar()
                .setUnitIncrement(
                        14
                );

        page.add(
                header,
                BorderLayout.NORTH
        );

        page.add(
                scrollPane,
                BorderLayout.CENTER
        );

        add(
                page
        );

        previousWeek.addActionListener(
                e -> {

                    weekStart =
                            weekStart
                                    .minusWeeks(
                                            1
                                    );

                    refreshWeek();
                }
        );

        nextWeek.addActionListener(
                e -> {

                    weekStart =
                            weekStart
                                    .plusWeeks(
                                            1
                                    );

                    refreshWeek();
                }
        );

        refreshWeek();

        setVisible(
                true
        );
    }

    private void refreshWeek() {

        daysPanel.removeAll();

        LocalDate sunday =
                weekStart.plusDays(
                        6
                );

        weekLabel.setText(
                weekStart.format(
                        DateTimeFormatter
                                .ofPattern(
                                        "MMM d"
                                )
                )
                        +
                " - "
                        +
                sunday.format(
                        DateTimeFormatter
                                .ofPattern(
                                        "MMM d, yyyy"
                                )
                )
        );

        for (
                int i = 0;
                i < 7;
                i++
        ) {

            LocalDate date =
                    weekStart.plusDays(
                            i
                    );

            daysPanel.add(
                    createDayCard(
                            date
                    )
            );

            daysPanel.add(
                    Box.createVerticalStrut(
                            8
                    )
            );
        }

        daysPanel.revalidate();

        daysPanel.repaint();
    }

    private JPanel createDayCard(
            LocalDate date
    ) {

        JPanel card =
                new JPanel();

        card.setBackground(
                Color.WHITE
        );

        card.setBorder(
                new EmptyBorder(
                        14,
                        16,
                        14,
                        16
                )
        );

        card.setLayout(
                new BoxLayout(
                        card,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel dateLabel =
                new JLabel(
                        date.format(
                                dayFormat
                        )
                );

        dateLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        16
                )
        );

        dateLabel.setForeground(
                new Color(
                        11,
                        31,
                        58
                )
        );

        card.add(
                dateLabel
        );

        DailyRecord record =
                user.getDailyRecord(
                        date
                );

        if (
                record
                        ==
                null
        ) {

            JLabel empty =
                    new JLabel(
                            "No information recorded."
                    );

            empty.setForeground(
                    new Color(
                            112,
                            123,
                            138
                    )
            );

            card.add(
                    Box.createVerticalStrut(
                            6
                    )
            );

            card.add(
                    empty
            );

            return card;
        }

        card.add(
                Box.createVerticalStrut(
                        7
                )
        );

        if (
                record.getPrimaryFocus()
                        !=
                null
        ) {

            String focus =
                    record
                            .getPrimaryFocus();

            if (
                    record.getSecondaryFocus()
                            !=
                    null
            ) {

                focus +=
                        " + "
                                +
                        record
                                .getSecondaryFocus();
            }

            card.add(
                    new JLabel(
                            "Workout: "
                                    +
                            focus
                    )
            );

            for (
                    WorkoutExercise exercise
                    :
                    record.getExercises()
            ) {

                card.add(
                        new JLabel(
                                "   • "
                                        +
                                exercise
                        )
                );
            }
        }

        card.add(
                new JLabel(
                        String.format(
                                "Steps: %,d | Calories: %,d | Protein: %dg | Sleep: %.1f hr | Weight: %.1f lb",
                                record.getSteps(),
                                record.getCalories(),
                                record.getProtein(),
                                record.getSleepHours(),
                                record.getWeight()
                        )
                )
        );

        if (
                record.getBodyFat()
                        >
                0
        ) {

            card.add(
                    new JLabel(
                            String.format(
                                    "Body Fat: %.1f%% | Chest: %.1f mm | Abdomen: %.1f mm | Thigh: %.1f mm",
                                    record.getBodyFat(),
                                    record.getChest(),
                                    record.getAbdomen(),
                                    record.getThigh()
                            )
                    )
            );
        }

        return card;
    }
}