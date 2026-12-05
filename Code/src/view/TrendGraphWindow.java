package view;

import model.DailyRecord;
import model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import java.awt.*;
import java.awt.geom.Path2D;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.ToDoubleFunction;

/**
 * Pop-up window that plots one value from a user's daily records over time
 * (used by the Steps Graph and Body Fat Graph buttons).
 *
 * Only days where the value was actually logged get a point. A missed day is
 * never drawn as zero: the line simply connects the last logged day to the
 * next one, and the x-axis is spaced by real calendar dates so gaps stay
 * visible as longer segments. A rolling average (of the logged days inside
 * the averaging window) is drawn on top to show the overall trend.
 */
public class TrendGraphWindow extends JFrame {

    private static final Color NAVY = new Color(11, 31, 58);
    private static final Color PAGE_BACKGROUND = new Color(244, 247, 251);
    private static final Color TEXT_MUTED = new Color(112, 123, 138);
    private static final Color DAILY_COLOR = new Color(120, 160, 210);
    private static final Color TREND_COLOR = new Color(11, 31, 58);
    private static final Color GRID_COLOR = new Color(225, 230, 238);

    /** Describes which value to plot and how to label it. */
    public record Metric(
            String title,
            String axisLabel,
            String seriesLabel,
            ToDoubleFunction<DailyRecord> value,
            String valueFormat,
            int averageWindowDays,
            boolean axisStartsAtZero,
            String emptyMessage
    ) { }

    /** One logged value on one date (the raw data a graph is built from). */
    public record Entry(LocalDate date, double value) { }

    /** One logged day: its date, the value entered, and the rolling average. */
    private record Point(LocalDate date, double value, double average) { }

    private final Metric metric;
    private List<Point> allPoints;
    private int currentRange;
    private final ChartPanel chart;
    private final JLabel summary;

    /** Graph of one value from the user's daily records (metric.value() must be set). */
    public TrendGraphWindow(User user, Metric metric) {
        this(metric, entriesFromRecords(user, metric.value()), null);
    }

    /**
     * Graph of any dated values. {@code headerControl}, when given, is shown at
     * the top right (for example a picker that calls {@link #setData}).
     */
    protected TrendGraphWindow(Metric metric, List<Entry> entries, JComponent headerControl) {

        this.metric = metric;
        this.allPoints = buildPoints(entries, metric.averageWindowDays());

        setTitle(metric.title());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel page = new JPanel(new BorderLayout(0, 16));
        page.setBackground(PAGE_BACKGROUND);
        page.setBorder(new EmptyBorder(24, 28, 24, 28));

        JLabel title = new JLabel(metric.title());
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(NAVY);

        summary = new JLabel();
        summary.setFont(new Font("Arial", Font.PLAIN, 13));
        summary.setForeground(TEXT_MUTED);

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        header.add(title);
        header.add(Box.createVerticalStrut(6));
        header.add(summary);

        chart = new ChartPanel(metric);

        if (headerControl != null) {
            JPanel top = new JPanel(new BorderLayout(16, 0));
            top.setOpaque(false);
            top.add(header, BorderLayout.CENTER);
            JPanel controlHolder = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
            controlHolder.setOpaque(false);
            controlHolder.add(headerControl);
            top.add(controlHolder, BorderLayout.EAST);
            page.add(top, BorderLayout.NORTH);
        } else {
            page.add(header, BorderLayout.NORTH);
        }
        page.add(chart, BorderLayout.CENTER);
        page.add(createRangeButtons(), BorderLayout.SOUTH);

        setContentPane(page);
        showRange(0);

        setSize(860, 560);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // =====================================================
    // DATA
    // =====================================================

    /** Dated values from the user's daily records, for days where the value is above zero. */
    public static List<Entry> entriesFromRecords(User user, ToDoubleFunction<DailyRecord> value) {
        List<Entry> entries = new ArrayList<>();
        if (user != null && user.getDailyRecords() != null) {
            for (DailyRecord record : user.getDailyRecords()) {
                if (record != null && record.getDate() != null) {
                    entries.add(new Entry(record.getDate(), value.applyAsDouble(record)));
                }
            }
        }
        return entries;
    }

    /** Replace the plotted data (keeps the selected date range). */
    protected void setData(List<Entry> entries) {
        allPoints = buildPoints(entries, metric.averageWindowDays());
        showRange(currentRange);
    }

    /** Logged days only (value above zero), sorted by date, with rolling averages. */
    private static List<Point> buildPoints(List<Entry> entries, int averageWindowDays) {

        List<Entry> logged = new ArrayList<>();
        for (Entry entry : entries) {
            if (entry != null && entry.date() != null && entry.value() > 0) {
                logged.add(entry);
            }
        }
        logged.sort(Comparator.comparing(Entry::date));

        List<Point> points = new ArrayList<>();
        for (int i = 0; i < logged.size(); i++) {
            LocalDate date = logged.get(i).date();
            LocalDate windowStart = date.minusDays(averageWindowDays - 1);

            double total = 0;
            int count = 0;
            for (int j = i; j >= 0 && !logged.get(j).date().isBefore(windowStart); j--) {
                total += logged.get(j).value();
                count++;
            }
            points.add(new Point(date, logged.get(i).value(), total / count));
        }
        return points;
    }

    /** Show the last {@code days} days of data, or everything when days is 0. */
    private void showRange(int days) {

        currentRange = days;

        List<Point> visible = new ArrayList<>();
        if (days <= 0 || allPoints.isEmpty()) {
            visible.addAll(allPoints);
        } else {
            LocalDate cutoff = allPoints.get(allPoints.size() - 1).date().minusDays(days - 1);
            for (Point point : allPoints) {
                if (!point.date().isBefore(cutoff)) {
                    visible.add(point);
                }
            }
        }

        chart.setPoints(visible);
        summary.setText(buildSummary(visible));
    }

    private String buildSummary(List<Point> points) {
        if (points.isEmpty()) {
            return metric.emptyMessage();
        }
        double total = 0;
        for (Point point : points) {
            total += point.value();
        }
        Point latest = points.get(points.size() - 1);
        return String.format(
                "%d day%s logged  •  Latest %s  •  Average %s  •  Line skips days with no entry",
                points.size(),
                points.size() == 1 ? "" : "s",
                String.format(metric.valueFormat(), latest.value()),
                String.format(metric.valueFormat(), total / points.size())
        );
    }

    private JPanel createRangeButtons() {

        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        row.setOpaque(false);

        ButtonGroup group = new ButtonGroup();
        String[] labels = {"All time", "Last 90 days", "Last 30 days", "Last 7 days"};
        int[] ranges = {0, 90, 30, 7};

        for (int i = 0; i < labels.length; i++) {
            int range = ranges[i];
            JToggleButton button = new JToggleButton(labels[i]);
            button.setFont(new Font("Arial", Font.BOLD, 12));
            button.setFocusPainted(false);
            button.addActionListener(e -> showRange(range));
            group.add(button);
            row.add(button);
            if (i == 0) {
                button.setSelected(true);
            }
        }

        row.add(Box.createHorizontalStrut(16));
        row.add(legendItem(DAILY_COLOR, metric.seriesLabel()));
        row.add(legendItem(TREND_COLOR, metric.averageWindowDays() + "-day average"));
        return row;
    }

    private static JLabel legendItem(Color color, String text) {
        JLabel label = new JLabel(text, new Icon() {
            public void paintIcon(Component c, Graphics g, int x, int y) {
                g.setColor(color);
                g.fillRect(x, y + getIconHeight() / 2 - 2, getIconWidth(), 4);
            }
            public int getIconWidth() { return 18; }
            public int getIconHeight() { return 12; }
        }, SwingConstants.LEFT);
        label.setFont(new Font("Arial", Font.PLAIN, 12));
        label.setForeground(TEXT_MUTED);
        return label;
    }

    // =====================================================
    // CHART
    // =====================================================

    private static class ChartPanel extends JPanel {

        private static final DateTimeFormatter AXIS_DATE = DateTimeFormatter.ofPattern("MMM d");
        private static final int GRID_LINES = 4;

        private final Metric metric;
        private List<Point> points = new ArrayList<>();
        private double axisMin;
        private double axisMax;
        private double axisStep;

        ChartPanel(Metric metric) {
            this.metric = metric;
            setBackground(Color.WHITE);
            setBorder(BorderFactory.createLineBorder(GRID_COLOR));
            setPreferredSize(new Dimension(780, 380));
            ToolTipManager.sharedInstance().registerComponent(this);
        }

        void setPoints(List<Point> points) {
            this.points = points;
            computeAxis();
            repaint();
        }

        private int left() { return 70; }
        private int right() { return getWidth() - 30; }
        private int top() { return 24; }
        private int bottom() { return getHeight() - 46; }

        /** Pick round axis bounds that fit the data, with GRID_LINES even steps. */
        private void computeAxis() {
            double min = Double.MAX_VALUE;
            double max = 0;
            for (Point point : points) {
                min = Math.min(min, Math.min(point.value(), point.average()));
                max = Math.max(max, Math.max(point.value(), point.average()));
            }
            if (points.isEmpty()) {
                min = 0;
                max = 1;
            }

            if (metric.axisStartsAtZero()) {
                axisMin = 0;
                axisMax = niceCeiling(Math.max(max, 1));
                axisStep = axisMax / GRID_LINES;
                return;
            }

            // Zoom in around the data so small changes (like body fat) are visible.
            double padding = Math.max((max - min) * 0.15, 1);
            double low = Math.max(0, min - padding);
            double high = max + padding;
            double step = niceCeiling((high - low) / GRID_LINES);
            axisStep = step;
            axisMin = Math.floor(low / step) * step;
            axisMax = axisMin + step * GRID_LINES;
            while (axisMax < high) {
                axisMax += step;
            }
        }

        private long daySpan() {
            if (points.size() < 2) {
                return 1;
            }
            return Math.max(1, ChronoUnit.DAYS.between(points.get(0).date(),
                    points.get(points.size() - 1).date()));
        }

        private double xFor(LocalDate date) {
            if (points.size() < 2) {
                return (left() + right()) / 2.0;
            }
            long offset = ChronoUnit.DAYS.between(points.get(0).date(), date);
            return left() + (right() - left()) * (double) offset / daySpan();
        }

        private double yFor(double value) {
            return bottom() - (bottom() - top()) * (value - axisMin) / (axisMax - axisMin);
        }

        private static double niceCeiling(double value) {
            double magnitude = Math.pow(10, Math.floor(Math.log10(value)));
            for (double step : new double[]{1, 1.2, 1.5, 2, 2.5, 3, 4, 5, 6, 8, 10}) {
                if (step * magnitude >= value - 1e-9) {
                    return step * magnitude;
                }
            }
            return 10 * magnitude;
        }

        @Override
        public String getToolTipText(java.awt.event.MouseEvent event) {
            Point nearest = null;
            double best = 12;
            for (Point point : points) {
                double distance = Math.abs(xFor(point.date()) - event.getX());
                if (distance < best) {
                    best = distance;
                    nearest = point;
                }
            }
            if (nearest == null) {
                return null;
            }
            return String.format("<html><b>%s</b><br>%s<br>%d-day avg: %s</html>",
                    nearest.date().format(DateTimeFormatter.ofPattern("EEE, MMM d, yyyy")),
                    String.format(metric.valueFormat(), nearest.value()),
                    metric.averageWindowDays(),
                    String.format(metric.valueFormat(), nearest.average()));
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g.setFont(new Font("Arial", Font.PLAIN, 11));

            if (points.isEmpty()) {
                g.setColor(TEXT_MUTED);
                String message = "Nothing logged in this range";
                int width = g.getFontMetrics().stringWidth(message);
                g.drawString(message, (getWidth() - width) / 2, getHeight() / 2);
                g.dispose();
                return;
            }

            drawGrid(g);
            drawDateLabels(g);

            // Daily values: thin line connecting logged days only.
            g.setColor(DAILY_COLOR);
            g.setStroke(new BasicStroke(1.6f));
            g.draw(pathFor(false));
            for (Point point : points) {
                int x = (int) Math.round(xFor(point.date()));
                int y = (int) Math.round(yFor(point.value()));
                g.fillOval(x - 3, y - 3, 6, 6);
            }

            // Rolling average: thicker trend line on top.
            g.setColor(TREND_COLOR);
            g.setStroke(new BasicStroke(2.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.draw(pathFor(true));

            g.dispose();
        }

        private Path2D pathFor(boolean average) {
            Path2D path = new Path2D.Double();
            for (int i = 0; i < points.size(); i++) {
                Point point = points.get(i);
                double x = xFor(point.date());
                double y = yFor(average ? point.average() : point.value());
                if (i == 0) {
                    path.moveTo(x, y);
                } else {
                    path.lineTo(x, y);
                }
            }
            return path;
        }

        private void drawGrid(Graphics2D g) {
            FontMetrics metrics = g.getFontMetrics();
            int lines = (int) Math.round((axisMax - axisMin) / axisStep);
            for (int i = 0; i <= lines; i++) {
                double value = axisMin + (axisMax - axisMin) * i / lines;
                int y = (int) Math.round(yFor(value));
                g.setColor(GRID_COLOR);
                g.drawLine(left(), y, right(), y);
                g.setColor(TEXT_MUTED);
                String label = String.format(metric.valueFormat(), value)
                        .replaceAll("[^0-9.,%]", "");
                g.drawString(label, left() - 10 - metrics.stringWidth(label), y + 4);
            }
            g.setColor(TEXT_MUTED);
            g.drawString(metric.axisLabel(), 12, top() - 8);
        }

        private void drawDateLabels(Graphics2D g) {
            FontMetrics metrics = g.getFontMetrics();
            int labelY = bottom() + 20;
            int lastRight = Integer.MIN_VALUE;
            for (Point point : points) {
                // Skip labels that would overlap the previous one.
                String label = point.date().format(AXIS_DATE);
                int width = metrics.stringWidth(label);
                int x = (int) Math.round(xFor(point.date())) - width / 2;
                x = Math.max(4, Math.min(x, getWidth() - width - 4));
                if (x > lastRight + 12) {
                    g.setColor(TEXT_MUTED);
                    g.drawString(label, x, labelY);
                    lastRight = x + width;
                }
            }
        }
    }
}
