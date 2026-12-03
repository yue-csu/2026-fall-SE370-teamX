package view;

import model.User;

import javax.swing.*;
import java.awt.*;

public class MyFrame extends JFrame {

    private final User loggedInUser;

    public MyFrame(User loggedInUser) {

        this.loggedInUser = loggedInUser;

        ContentPanel content =
                new ContentPanel();

        NavPanel navigation =
                new NavPanel(
                        content,
                        loggedInUser
                );

        // Main dashboard area
        JPanel mainArea =
                new JPanel(
                        new BorderLayout()
                );

        mainArea.setBackground(
                new Color(
                        244,
                        247,
                        251
                )
        );

        // Header
        mainArea.add(
                createHeader(),
                BorderLayout.NORTH
        );

        // Dashboard cards/content
        mainArea.add(
                content,
                BorderLayout.CENTER
        );

        // Main window
        setTitle(
                "Health & Fitness Tracker"
        );

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setResizable(false);

        setSize(
                1300,
                800
        );

        setLayout(
                new BorderLayout()
        );

        add(
                navigation,
                BorderLayout.WEST
        );

        add(
                mainArea,
                BorderLayout.CENTER
        );

        setLocationRelativeTo(null);

        setVisible(true);
    }

    private JPanel createHeader() {

        JPanel header =
                new JPanel(
                        new BorderLayout()
                );

        header.setBackground(
                Color.WHITE
        );

        header.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        28,
                        20,
                        28
                )
        );

        JPanel textPanel =
                new JPanel();

        textPanel.setOpaque(false);

        textPanel.setLayout(
                new BoxLayout(
                        textPanel,
                        BoxLayout.Y_AXIS
                )
        );

        JLabel title =
                new JLabel(
                        "Dashboard"
                );

        title.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        26
                )
        );

        title.setForeground(
                new Color(
                        11,
                        31,
                        58
                )
        );

        JLabel welcome =
                new JLabel(
                        "Welcome back, "
                                +
                        loggedInUser.getName()
                );

        welcome.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        welcome.setForeground(
                new Color(
                        100,
                        110,
                        125
                )
        );

        textPanel.add(title);

        textPanel.add(
                Box.createVerticalStrut(4)
        );

        textPanel.add(welcome);

        header.add(
                textPanel,
                BorderLayout.WEST
        );

        return header;
    }
}