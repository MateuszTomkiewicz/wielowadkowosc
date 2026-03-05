import javax.swing.*;

public class GlownyView extends JFrame {

    JTextField loginField;
    JPasswordField passwordField;
    JButton loginButton;
    JLabel statusLabel;

    public GlownyView() {

        setTitle("Logowanie");
        setSize(300,200);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel loginLabel = new JLabel("Login:");
        loginLabel.setBounds(30,20,80,25);

        loginField = new JTextField();
        loginField.setBounds(120,20,120,25);

        JLabel passLabel = new JLabel("Hasło:");
        passLabel.setBounds(30,60,80,25);

        passwordField = new JPasswordField();
        passwordField.setBounds(120,60,120,25);

        loginButton = new JButton("Zaloguj");
        loginButton.setBounds(90,100,100,30);

        statusLabel = new JLabel("Status...");
        statusLabel.setBounds(80,140,200,25);

        add(loginLabel);
        add(loginField);
        add(passLabel);
        add(passwordField);
        add(loginButton);
        add(statusLabel);
    }
}