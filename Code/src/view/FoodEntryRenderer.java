package view;

import model.FoodEntry;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class FoodEntryRenderer
        extends JPanel
        implements ListCellRenderer<FoodEntry> {

    private static final Color NAVY =
            new Color(11, 31, 58);

    private static final Color TEXT_MUTED =
            new Color(112, 123, 138);

    private static final Color SELECTED =
            new Color(235, 242, 250);

    private final JLabel nameLabel;
    private final JLabel servingLabel;
    private final JLabel caloriesLabel;
    private final JLabel proteinLabel;

    public FoodEntryRenderer() {

        setLayout(
                new BorderLayout(
                        12,
                        4
                )
        );

        setBorder(
                new EmptyBorder(
                        10,
                        12,
                        10,
                        12
                )
        );

        nameLabel =
                new JLabel();

        nameLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        nameLabel.setForeground(
                NAVY
        );

        servingLabel =
                new JLabel();

        servingLabel.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        12
                )
        );

        servingLabel.setForeground(
                TEXT_MUTED
        );

        caloriesLabel =
                new JLabel();

        caloriesLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        caloriesLabel.setForeground(
                NAVY
        );

        proteinLabel =
                new JLabel();

        proteinLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        13
                )
        );

        proteinLabel.setForeground(
                NAVY
        );

        JPanel left =
                new JPanel();

        left.setOpaque(false);

        left.setLayout(
                new BoxLayout(
                        left,
                        BoxLayout.Y_AXIS
                )
        );

        nameLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        servingLabel.setAlignmentX(
                Component.LEFT_ALIGNMENT
        );

        left.add(
                nameLabel
        );

        left.add(
                Box.createVerticalStrut(
                        3
                )
        );

        left.add(
                servingLabel
        );

        JPanel right =
                new JPanel();

        right.setOpaque(false);

        right.setLayout(
                new BoxLayout(
                        right,
                        BoxLayout.Y_AXIS
                )
        );

        caloriesLabel.setAlignmentX(
                Component.RIGHT_ALIGNMENT
        );

        proteinLabel.setAlignmentX(
                Component.RIGHT_ALIGNMENT
        );

        right.add(
                caloriesLabel
        );

        right.add(
                Box.createVerticalStrut(
                        3
                )
        );

        right.add(
                proteinLabel
        );

        add(
                left,
                BorderLayout.CENTER
        );

        add(
                right,
                BorderLayout.EAST
        );
    }

    @Override
    public Component getListCellRendererComponent(
            JList<? extends FoodEntry> list,
            FoodEntry food,
            int index,
            boolean isSelected,
            boolean cellHasFocus
    ) {

        nameLabel.setText(
                food.getName()
        );

        servingLabel.setText(
                food.getQuantity()
                        +
                " × "
                        +
                food.getServing()
        );

        caloriesLabel.setText(
                food.getTotalCalories()
                        +
                " calories"
        );

        proteinLabel.setText(
                String.format(
                        "%.1fg protein",
                        food.getTotalProtein()
                )
        );

        if (isSelected) {

            setBackground(
                    SELECTED
            );

        } else {

            setBackground(
                    Color.WHITE
            );
        }

        setOpaque(true);

        return this;
    }
}