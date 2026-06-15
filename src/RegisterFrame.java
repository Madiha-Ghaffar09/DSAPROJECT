import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class RegisterFrame extends JFrame implements ActionListener {

    private JTextField usernameField;
    private JTextField departmentField;
    private JPasswordField passwordField;

    private JButton registerButton;
    private JButton backButton;

    private UserManager userManager;

    public RegisterFrame() {

        userManager = new UserManager();

        setTitle("Campus Connect - Register");
        setSize(700,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(245,245,255));

        JLabel titleLabel =
                new JLabel("Student Registration");

        titleLabel.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        30)
        );

        titleLabel.setForeground(
                new Color(128,0,128)
        );

        titleLabel.setBounds(
                180,
                30,
                350,
                40
        );

        JLabel userLabel =
                new JLabel("Username:");

        userLabel.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        16)
        );

        userLabel.setBounds(
                120,
                110,
                120,
                30
        );

        usernameField = new JTextField();

        usernameField.setBounds(
                260,
                110,
                220,
                30
        );

        JLabel passLabel =
                new JLabel("Password:");

        passLabel.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        16)
        );

        passLabel.setBounds(
                120,
                170,
                120,
                30
        );

        passwordField =
                new JPasswordField();

        passwordField.setBounds(
                260,
                170,
                220,
                30
        );

        JLabel deptLabel =
                new JLabel("Department:");

        deptLabel.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        16)
        );

        deptLabel.setBounds(
                120,
                230,
                120,
                30
        );

        departmentField =
                new JTextField();

        departmentField.setBounds(
                260,
                230,
                220,
                30
        );

        // Register Button
        registerButton =
                new JButton("Register");

        registerButton.setBounds(
                180,
                330,
                140,
                45
        );

        registerButton.setBackground(
                new Color(40,167,69)
        );

        registerButton.setForeground(
                Color.WHITE
        );

        registerButton.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        15)
        );

        // Back Button
        backButton =
                new JButton("Back");

        backButton.setBounds(
                360,
                330,
                140,
                45
        );

        backButton.setBackground(
                new Color(220,53,69)
        );

        backButton.setForeground(
                Color.WHITE
        );

        backButton.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        15)
        );

        registerButton.addActionListener(this);
        backButton.addActionListener(this);

        panel.add(titleLabel);
        panel.add(userLabel);
        panel.add(usernameField);
        panel.add(passLabel);
        panel.add(passwordField);
        panel.add(deptLabel);
        panel.add(departmentField);
        panel.add(registerButton);
        panel.add(backButton);

        add(panel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == registerButton) {

            String username =
                    usernameField.getText();

            String password =
                    String.valueOf(
                            passwordField.getPassword()
                    );

            String department =
                    departmentField.getText();

            User user =
                    new User(
                            username,
                            password,
                            department
                    );

            boolean success =
                    userManager.registerUser(user);

            if (success) {

                JOptionPane.showMessageDialog(
                        this,
                        "Registration Successful!"
                );

                dispose();

                new LoginFrame();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Username Already Exists!"
                );
            }
        }

        if (e.getSource() == backButton) {

            dispose();

            new LoginFrame();
        }
    }
}