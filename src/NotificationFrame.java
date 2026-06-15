import javax.swing.*;
import java.awt.*;

public class NotificationFrame extends JFrame {

    public NotificationFrame() {

        setTitle("Campus Notifications");
        setSize(750,550);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(240,248,255));

        JLabel heading =
                new JLabel("Notifications");

        heading.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28
                )
        );

        heading.setForeground(
                new Color(0,102,204)
        );

        heading.setBounds(
                270,
                20,
                250,
                40
        );

        JPanel card1 = createNotificationCard(
                "User Logged In",
                "A student has successfully logged in.",
                80
        );

        JPanel card2 = createNotificationCard(
                "New Post Added",
                "A new campus post was shared.",
                170
        );

        JPanel card3 = createNotificationCard(
                "Event Added",
                "A new event is now available.",
                260
        );

        JPanel card4 = createNotificationCard(
                "Welcome",
                "Welcome to Campus Connect.",
                350
        );

        panel.add(heading);
        panel.add(card1);
        panel.add(card2);
        panel.add(card3);
        panel.add(card4);

        add(panel);

        setVisible(true);
    }

    private JPanel createNotificationCard(
            String title,
            String message,
            int y
    ) {

        JPanel card = new JPanel();

        card.setLayout(null);

        card.setBackground(Color.WHITE);

        card.setBounds(
                40,
                y,
                650,
                70
        );

        card.setBorder(
                BorderFactory.createLineBorder(
                        new Color(200,200,200)
                )
        );

        JLabel titleLabel =
                new JLabel(title);

        titleLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        18
                )
        );

        titleLabel.setBounds(
                20,
                8,
                250,
                25
        );

        JLabel msgLabel =
                new JLabel(message);

        msgLabel.setFont(
                new Font(
                        "Segoe UI",
                        Font.PLAIN,
                        14
                )
        );

        msgLabel.setBounds(
                20,
                35,
                500,
                20
        );

        card.add(titleLabel);
        card.add(msgLabel);

        return card;
    }
}