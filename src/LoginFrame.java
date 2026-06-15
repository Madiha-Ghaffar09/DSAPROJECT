import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class LoginFrame extends JFrame implements ActionListener {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private JButton loginButton;
    private JButton registerButton;

    private UserManager userManager;

    public LoginFrame() {

        userManager = new UserManager();

        setTitle("Campus Connect - Login");
        setSize(900,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(235,245,255));

        JLabel titleLabel = new JLabel("Campus Connect");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 36));
        titleLabel.setForeground(new Color(0,102,204));
        titleLabel.setBounds(280, 20, 400, 50);

        JLabel logo = new JLabel("🎓");
        logo.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 60));
        logo.setBounds(410, 80, 100, 80);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(220, 220, 120, 30);
        userLabel.setFont(new Font("Arial", Font.BOLD, 18));

        usernameField = new JTextField();
        usernameField.setBounds(360, 220, 250, 35);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(220, 290, 120, 30);
        passLabel.setFont(new Font("Arial", Font.BOLD, 18));

        passwordField = new JPasswordField();
        passwordField.setBounds(360, 290, 250, 35);

        loginButton = new JButton("Login");
        loginButton.setBounds(260, 390, 150, 45);

        registerButton = new JButton("Register");
        registerButton.setBounds(450, 390, 150, 45);

        loginButton.setFont(new Font("Arial", Font.BOLD, 16));
        registerButton.setFont(new Font("Arial", Font.BOLD, 16));

        loginButton.setBackground(new Color(0,102,204));
        loginButton.setForeground(Color.WHITE);

        registerButton.setBackground(new Color(40,167,69));
        registerButton.setForeground(Color.WHITE);

        loginButton.addActionListener(this);
        registerButton.addActionListener(this);

        panel.add(titleLabel);
        panel.add(logo);
        panel.add(userLabel);
        panel.add(usernameField);
        panel.add(passLabel);
        panel.add(passwordField);
        panel.add(loginButton);
        panel.add(registerButton);

        add(panel);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == loginButton) {

            String username = usernameField.getText();

            String password =
                    String.valueOf(passwordField.getPassword());

            if (userManager.login(username, password)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Login Successful!"
                );

                dispose();

                new DashboardFrame(username);

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Username or Password!"
                );
            }
        }

        if (e.getSource() == registerButton) {

            new RegisterFrame();

            dispose();
        }
    }
}