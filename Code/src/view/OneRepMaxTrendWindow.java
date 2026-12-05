package view;

import dao.OneRepMaxDAO;

import model.OneRepMaxEntry;
import model.User;

import javax.swing.*;

import java.awt.*;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** One Rep Max graph: logged 1RMs for one exercise over time, with an exercise picker. */
public class OneRepMaxTrendWindow extends TrendGraphWindow {

    private static final Metric ONE_REP_MAX = new Metric(
            "One Rep Max Over Time",
            "lbs",
            "Logged 1RM",
            null,
            "%.1f lbs",
            30,
            false,
            "No one rep maxes logged yet. Use Log One Rep Max to add one."
    );

    private final List<OneRepMaxEntry> allEntries;
    private final JComboBox<String> exercisePicker;

    public OneRepMaxTrendWindow(User user) {
        this(user, loadEntries(user), new JComboBox<>());
    }

    private OneRepMaxTrendWindow(User user, List<OneRepMaxEntry> entries, JComboBox<String> picker) {
        super(ONE_REP_MAX, List.of(), wrapPicker(picker));
        this.allEntries = entries;
        this.exercisePicker = picker;

        for (String exercise : exercisesWithEntries(entries)) {
            picker.addItem(exercise);
        }
        picker.addActionListener(e -> showSelectedExercise());
        showSelectedExercise();
    }

    private static List<OneRepMaxEntry> loadEntries(User user) {
        if (user == null) {
            return List.of();
        }
        try {
            return new OneRepMaxDAO().findAllForUser(user.getUserId());
        } catch (IllegalStateException ex) {
            return List.of();
        }
    }

    /** Exercises that have at least one entry, most recently logged first. */
    private static List<String> exercisesWithEntries(List<OneRepMaxEntry> entries) {
        Set<String> names = new LinkedHashSet<>();
        for (int i = entries.size() - 1; i >= 0; i--) {
            names.add(entries.get(i).getExercise());
        }
        return new ArrayList<>(names);
    }

    private static JComponent wrapPicker(JComboBox<String> picker) {
        JPanel panel = new JPanel(new BorderLayout(8, 0));
        panel.setOpaque(false);
        JLabel label = new JLabel("Exercise");
        label.setFont(new Font("Arial", Font.BOLD, 13));
        label.setForeground(new Color(11, 31, 58));
        picker.setPreferredSize(new Dimension(200, 30));
        panel.add(label, BorderLayout.WEST);
        panel.add(picker, BorderLayout.CENTER);
        return panel;
    }

    private void showSelectedExercise() {
        Object selected = exercisePicker.getSelectedItem();
        List<Entry> data = new ArrayList<>();
        if (selected != null) {
            for (OneRepMaxEntry entry : allEntries) {
                if (entry.getExercise().equalsIgnoreCase(selected.toString())) {
                    data.add(new Entry(entry.getDate(), entry.getOneRepMax()));
                }
            }
            setTitle(selected + " One Rep Max");
        }
        setData(data);
    }
}
