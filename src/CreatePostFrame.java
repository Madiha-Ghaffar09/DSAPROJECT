import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class CreatePostFrame extends JFrame implements ActionListener {

    private JTextArea postArea;

    private JButton postButton;
    private JButton imageButton;

    private JLabel imagePreview;
    private JLabel imageNameLabel;

    private String imagePath = "";

    private String currentUser;

    public CreatePostFrame(String currentUser) {

        this.currentUser = currentUser;

        setTitle("Create Post");
        setSize(850,600);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(250,250,255));

        // Heading
        JLabel heading =
                new JLabel("Create New Campus Post");

        heading.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        30)
        );

        heading.setForeground(
                new Color(0,102,204)
        );

        heading.setBounds(
                230,
                20,
                400,
                40
        );

        // Image Preview Box
        imagePreview = new JLabel();

        imagePreview.setBounds(
                40,
                100,
                320,
                240
        );

        imagePreview.setBorder(
                BorderFactory.createLineBorder(
                        Color.GRAY,
                        2
                )
        );

        imagePreview.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        imagePreview.setText(
                "Image Preview"
        );

        // Image Name
        imageNameLabel =
                new JLabel("No Image Selected");

        imageNameLabel.setBounds(
                40,
                350,
                320,
                25
        );

        imageNameLabel.setFont(
                new Font("Segoe UI",
                        Font.PLAIN,
                        14)
        );

        // Caption Label
        JLabel captionLabel =
                new JLabel("Post Caption");

        captionLabel.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        18)
        );

        captionLabel.setBounds(
                450,
                100,
                150,
                25
        );

        // Caption Area
        postArea = new JTextArea();

        postArea.setFont(
                new Font("Segoe UI",
                        Font.PLAIN,
                        16)
        );

        JScrollPane scrollPane =
                new JScrollPane(postArea);

        scrollPane.setBounds(
                450,
                140,
                300,
                200
        );

        // Choose Image Button
        imageButton =
                new JButton("Choose Image");

        imageButton.setBounds(
                70,
                420,
                250,
                45
        );

        imageButton.setBackground(
                new Color(40,167,69)
        );

        imageButton.setForeground(
                Color.WHITE
        );

        imageButton.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        16)
        );

        // Share Button
        postButton =
                new JButton("Share Post");

        postButton.setBounds(
                500,
                420,
                180,
                45
        );

        postButton.setBackground(
                new Color(0,102,204)
        );

        postButton.setForeground(
                Color.WHITE
        );

        postButton.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        16)
        );

        imageButton.addActionListener(this);
        postButton.addActionListener(this);

        panel.add(heading);

        panel.add(imagePreview);
        panel.add(imageNameLabel);

        panel.add(captionLabel);
        panel.add(scrollPane);

        panel.add(imageButton);
        panel.add(postButton);

        add(panel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // Image Selection
        if(e.getSource() == imageButton){

            JFileChooser chooser =
                    new JFileChooser();

            int result =
                    chooser.showOpenDialog(this);

            if(result ==
                    JFileChooser.APPROVE_OPTION){

                imagePath =
                        chooser.getSelectedFile()
                                .getAbsolutePath();

                ImageIcon icon =
                        new ImageIcon(imagePath);

                Image img =
                        icon.getImage()
                                .getScaledInstance(
                                        320,
                                        240,
                                        Image.SCALE_SMOOTH
                                );

                imagePreview.setIcon(
                        new ImageIcon(img)
                );

                imagePreview.setText("");

                imageNameLabel.setText(
                        chooser.getSelectedFile()
                                .getName()
                );
            }

            return;
        }

        String content =
                postArea.getText();

        if(content.trim().isEmpty()){

            JOptionPane.showMessageDialog(
                    this,
                    "Caption cannot be empty!"
            );

            return;
        }

        Post post =
                new Post(
                        currentUser,
                        content
                );

        PostManager manager =
                new PostManager();

        manager.addPost(post);

        JOptionPane.showMessageDialog(
                this,
                "Post Shared Successfully!"
        );

        dispose();
    }
}