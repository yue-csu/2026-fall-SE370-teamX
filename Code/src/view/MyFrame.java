package view;

import model.User;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MyFrame extends JFrame {

    private static final Color NAVY =
            new Color(11, 31, 58);

    private static final Color TEXT_MUTED =
            new Color(100, 110, 125);

    private static final Color PAGE_BACKGROUND =
            new Color(244, 247, 251);

    private final User loggedInUser;

    public MyFrame(
            User loggedInUser
    ) {

        this.loggedInUser =
                loggedInUser;

        ContentPanel content =
                new ContentPanel();

        NavPanel navigation =
                new NavPanel(
                        content,
                        loggedInUser
                );

        JPanel mainArea =
                new JPanel(
                        new BorderLayout()
                );

        mainArea.setBackground(
                PAGE_BACKGROUND
        );

        mainArea.add(
                createHeader(),
                BorderLayout.NORTH
        );

        mainArea.add(
                content,
                BorderLayout.CENTER
        );

        setTitle(
                "Health & Fitness Tracker"
        );

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setResizable(
                false
        );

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

        setLocationRelativeTo(
                null
        );

        setVisible(
                true
        );
    }

    // =====================================================
    // HEADER
    // =====================================================

    private JPanel createHeader() {

        JPanel header =
                new JPanel(
                        new BorderLayout()
                );

        header.setBackground(
                Color.WHITE
        );

        header.setBorder(
                new EmptyBorder(
                        20,
                        28,
                        20,
                        28
                )
        );

        // =================================================
        // LEFT SIDE
        // =================================================

        JPanel textPanel =
                new JPanel();

        textPanel.setOpaque(
                false
        );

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
                NAVY
        );

        JLabel welcome =
                new JLabel(
                        "Welcome back, "
                                +
                        loggedInUser
                                .getName()
                );

        welcome.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        welcome.setForeground(
                TEXT_MUTED
        );

        textPanel.add(
                title
        );

        textPanel.add(
                Box.createVerticalStrut(
                        4
                )
        );

        textPanel.add(
                welcome
        );

        // =================================================
        // USER SETTINGS BUTTON
        // =================================================

        JButton userButton =
                new JButton(
                        loggedInUser.getName()
                                +
                        "   ⚙"
                );

        userButton.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        14
                )
        );

        userButton.setForeground(
                NAVY
        );

        userButton.setBackground(
                new Color(
                        244,
                        247,
                        251
                )
        );

        userButton.setOpaque(
                true
        );

        userButton.setFocusPainted(
                false
        );

        userButton.setBorderPainted(
                false
        );

        userButton.setCursor(
                new Cursor(
                        Cursor.HAND_CURSOR
                )
        );

        userButton.setBorder(
                new EmptyBorder(
                        10,
                        16,
                        10,
                        16
                )
        );

        // =================================================
        // SETTINGS MENU
        // =================================================

        JPopupMenu settingsMenu =
                new JPopupMenu();

        JMenuItem profileItem =
                new JMenuItem(
                        "Edit Profile"
                );

        profileItem.setFont(
                new Font(
                        "Arial",
                        Font.PLAIN,
                        14
                )
        );

        profileItem.addActionListener(
                e -> new UserProfileForm(
                        loggedInUser
                )
        );

        settingsMenu.add(
                profileItem
        );

        userButton.addActionListener(
                e -> settingsMenu.show(
                        userButton,
                        0,
                        userButton.getHeight()
                )
        );

        // =================================================
        // ADD TO HEADER
        // =================================================

        header.add(
                textPanel,
                BorderLayout.WEST
        );

        header.add(
                userButton,
                BorderLayout.EAST
        );

        return header;
    }
}