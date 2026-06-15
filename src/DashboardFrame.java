import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class DashboardFrame extends JFrame implements ActionListener {

    private String currentUser;

    private JButton createPostButton;
    private JButton viewPostsButton;
    private JButton eventsButton;
    private JButton notificationsButton;
    private JButton logoutButton;

    public DashboardFrame(String username) {

        this.currentUser = username;

        setTitle("Campus Connect Dashboard");
        setSize(1000,650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(235,245,255));

        // Logo
        JLabel logo = new JLabel("🎓");
        logo.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 60));
        logo.setBounds(460,10,100,80);

        // Welcome Label
        JLabel welcomeLabel =
                new JLabel("Welcome, " + currentUser);

        welcomeLabel.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        34)
        );

        welcomeLabel.setForeground(
                new Color(0,102,204)
        );

        welcomeLabel.setBounds(
                320,
                80,
                450,
                40
        );

        // Left Heading
        JLabel menuLabel =
                new JLabel("Quick Actions");

        menuLabel.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        22)
        );

        menuLabel.setForeground(
                new Color(0,102,204)
        );

        menuLabel.setBounds(
                70,
                130,
                250,
                30
        );

        // Right Heading
        JLabel overviewHeading =
                new JLabel("Campus Overview");

        overviewHeading.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        22)
        );

        overviewHeading.setForeground(
                new Color(0,102,204)
        );

        overviewHeading.setBounds(
                400,
                130,
                300,
                30
        );

        // Overview Card
        JPanel infoPanel = new JPanel();

        infoPanel.setLayout(null);

        infoPanel.setBackground(Color.WHITE);

        infoPanel.setBounds(
                400,
                170,
                500,
                360
        );

        infoPanel.setBorder(
                BorderFactory.createLineBorder(
                        new Color(0,102,204),
                        2
                )
        );

        JLabel title =
                new JLabel("Campus Overview");

        title.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        24)
        );

        title.setForeground(
                new Color(0,102,204)
        );

        title.setBounds(
                140,
                20,
                250,
                30
        );

        JLabel users =
                new JLabel("Total Users : 25");

        users.setFont(
                new Font("Segoe UI",
                        Font.PLAIN,
                        18)
        );

        users.setBounds(
                50,
                90,
                250,
                30
        );

        JLabel posts =
                new JLabel("Total Posts : 43");

        posts.setFont(
                new Font("Segoe UI",
                        Font.PLAIN,
                        18)
        );

        posts.setBounds(
                50,
                140,
                250,
                30
        );

        JLabel events =
                new JLabel("Upcoming Events : 5");

        events.setFont(
                new Font("Segoe UI",
                        Font.PLAIN,
                        18)
        );

        events.setBounds(
                50,
                190,
                250,
                30
        );

        JLabel notifications =
                new JLabel("Notifications : 8");

        notifications.setFont(
                new Font("Segoe UI",
                        Font.PLAIN,
                        18)
        );

        notifications.setBounds(
                50,
                240,
                250,
                30
        );

        JLabel latest =
                new JLabel("Latest Activity");

        latest.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        20)
        );

        latest.setBounds(
                50,
                290,
                250,
                30
        );

        JLabel activity1 =
                new JLabel("• New Post Added");

        activity1.setBounds(
                250,
                290,
                200,
                25
        );

        JLabel activity2 =
                new JLabel("• New Event Created");

        activity2.setBounds(
                250,
                320,
                200,
                25
        );

        infoPanel.add(title);
        infoPanel.add(users);
        infoPanel.add(posts);
        infoPanel.add(events);
        infoPanel.add(notifications);
        infoPanel.add(latest);
        infoPanel.add(activity1);
        infoPanel.add(activity2);

        // Buttons
        createPostButton =
                new JButton("Create Post");

        viewPostsButton =
                new JButton("View Feed");

        eventsButton =
                new JButton("Events");

        notificationsButton =
                new JButton("Notifications");

        logoutButton =
                new JButton("Logout");

        createPostButton.setBounds(
                70,
                180,
                220,
                60
        );

        viewPostsButton.setBounds(
                70,
                260,
                220,
                60
        );

        eventsButton.setBounds(
                70,
                340,
                220,
                60
        );

        notificationsButton.setBounds(
                70,
                420,
                220,
                60
        );

        logoutButton.setBounds(
                70,
                500,
                220,
                60
        );

        Font btnFont =
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        16
                );

        createPostButton.setFont(btnFont);
        viewPostsButton.setFont(btnFont);
        eventsButton.setFont(btnFont);
        notificationsButton.setFont(btnFont);
        logoutButton.setFont(btnFont);

        Color themeBlue =
                new Color(0,102,204);

        createPostButton.setBackground(themeBlue);
        createPostButton.setForeground(Color.WHITE);

        viewPostsButton.setBackground(themeBlue);
        viewPostsButton.setForeground(Color.WHITE);

        eventsButton.setBackground(themeBlue);
        eventsButton.setForeground(Color.WHITE);

        notificationsButton.setBackground(themeBlue);
        notificationsButton.setForeground(Color.WHITE);

        logoutButton.setBackground(
                new Color(220,53,69)
        );

        logoutButton.setForeground(Color.WHITE);

        // Actions
        createPostButton.addActionListener(this);
        viewPostsButton.addActionListener(this);
        eventsButton.addActionListener(this);
        notificationsButton.addActionListener(this);
        logoutButton.addActionListener(this);

        // Add Components
        panel.add(logo);
        panel.add(welcomeLabel);
        panel.add(menuLabel);
        panel.add(overviewHeading);

        panel.add(infoPanel);

        panel.add(createPostButton);
        panel.add(viewPostsButton);
        panel.add(eventsButton);
        panel.add(notificationsButton);
        panel.add(logoutButton);

        add(panel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource()==createPostButton){

            new CreatePostFrame(currentUser);
        }

        if(e.getSource()==viewPostsButton){

            new FeedFrame();
        }

        if(e.getSource()==eventsButton){

            new EventFrame();
        }

        if(e.getSource()==notificationsButton){

            new NotificationFrame();
        }

        if(e.getSource()==logoutButton){

            dispose();

            new LoginFrame();
        }
    }
}