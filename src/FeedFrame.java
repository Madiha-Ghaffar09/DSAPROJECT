import javax.swing.*;
import java.awt.*;

public class FeedFrame extends JFrame {

    public FeedFrame() {

        setTitle("Campus Connect Feed");
        setSize(900,650);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(new Color(235,245,255));

        JLabel heading = new JLabel("Campus Connect Feed");
        heading.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        28)
        );

        heading.setForeground(
                new Color(0,102,204)
        );

        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(heading);
        mainPanel.add(Box.createVerticalStrut(20));

        PostManager manager =
                new PostManager();

        CustomLinkedList<Post> posts =
                manager.getPosts();

        if(posts.size() == 0){

            JLabel noPost =
                    new JLabel("No Posts Available");

            noPost.setFont(
                    new Font("Segoe UI",
                            Font.BOLD,
                            20)
            );

            noPost.setAlignmentX(
                    Component.CENTER_ALIGNMENT
            );

            mainPanel.add(noPost);

        } else {

            for(int i=0;i<posts.size();i++){

                Post post =
                        posts.get(i);

                JPanel card =
                        new JPanel();

                card.setLayout(null);

                card.setBackground(Color.WHITE);

                card.setPreferredSize(
                        new Dimension(760,180)
                );

                card.setMaximumSize(
                        new Dimension(760,180)
                );

                card.setBorder(
                        BorderFactory.createLineBorder(
                                new Color(200,200,200),
                                2
                        )
                );

                JLabel userLabel =
                        new JLabel(
                                "Posted By: "
                                        + post.getUsername()
                        );

                userLabel.setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                18
                        )
                );

                userLabel.setBounds(
                        20,
                        15,
                        300,
                        30
                );

                JTextArea content =
                        new JTextArea(
                                post.getContent()
                        );

                content.setEditable(false);

                content.setLineWrap(true);

                content.setWrapStyleWord(true);

                content.setFont(
                        new Font(
                                "Segoe UI",
                                Font.PLAIN,
                                16
                        )
                );

                content.setBackground(
                        Color.WHITE
                );

                content.setBounds(
                        20,
                        55,
                        700,
                        70
                );

                JLabel likes =
                        new JLabel(
                                "Likes: "
                                        + post.getLikes()
                        );

                likes.setFont(
                        new Font(
                                "Segoe UI",
                                Font.BOLD,
                                16
                        )
                );

                likes.setForeground(
                        new Color(
                                220,
                                53,
                                69
                        )
                );

                likes.setBounds(
                        20,
                        135,
                        150,
                        25
                );

                card.add(userLabel);
                card.add(content);
                card.add(likes);

                mainPanel.add(card);
                mainPanel.add(Box.createVerticalStrut(15));
            }
        }

        JScrollPane scrollPane =
                new JScrollPane(mainPanel);

        scrollPane.getVerticalScrollBar()
                .setUnitIncrement(16);

        add(scrollPane);

        setVisible(true);
    }
}