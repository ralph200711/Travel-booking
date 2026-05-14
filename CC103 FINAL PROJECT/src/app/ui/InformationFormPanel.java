package app.ui;

import java.awt.*;
import java.awt.event.*;

public class InformationFormPanel extends Panel implements ActionListener {

    private MainFrame mainFrame;
    private TextField usernameField;
    private TextField passwordField;
    private TextField emailField;
    private Button confirmButton;

    private final Color BG_MAP = new Color(210, 195, 170);
    private final Color PANEL_BG = new Color(139, 115, 100);
    private final Color TITLE_BG = new Color(90, 70, 55);
    private final Color FIELD_BG = new Color(220, 208, 192);
    private final Color LABEL_COLOR = new Color(30, 20, 10);

    public InformationFormPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(BG_MAP);
        buildUI();
    }

    private void buildUI() {
        Panel centerWrapper = new Panel(new GridBagLayout());
        centerWrapper.setBackground(BG_MAP);

        Panel mainCard = new Panel(null) {
            public void paint(Graphics g) {
                g.setColor(new Color(230, 218, 198));
                g.fillRoundRect(0, 0, getWidth(), getHeight(), 24, 24);
                g.setColor(new Color(160, 140, 120));
                g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 24, 24);
                super.paint(g);
            }
        };
        mainCard.setPreferredSize(new Dimension(600, 420));
        mainCard.setBackground(new Color(230, 218, 198));

        Panel titlePanel = new Panel(new FlowLayout(FlowLayout.CENTER));
        titlePanel.setBounds(60, 30, 480, 50);
        titlePanel.setBackground(TITLE_BG);
        Label titleLabel = new Label("INFORMATION FORM", Label.CENTER);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 20));
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        mainCard.add(titlePanel);

        Panel formCard = new Panel(null);
        formCard.setBounds(60, 100, 480, 250);
        formCard.setBackground(PANEL_BG);

        Label userLabel = new Label("USERNAME");
        userLabel.setBounds(20, 15, 200, 22);
        userLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        userLabel.setForeground(LABEL_COLOR);
        formCard.add(userLabel);

        usernameField = new TextField();
        usernameField.setBounds(20, 40, 440, 30);
        usernameField.setBackground(FIELD_BG);
        usernameField.setFont(new Font("SansSerif", Font.PLAIN, 13));
        formCard.add(usernameField);

        Label passLabel = new Label("PASSWORD");
        passLabel.setBounds(20, 80, 200, 22);
        passLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        passLabel.setForeground(LABEL_COLOR);
        formCard.add(passLabel);

        passwordField = new TextField();
        passwordField.setBounds(20, 105, 440, 30);
        passwordField.setEchoChar('*');
        passwordField.setBackground(FIELD_BG);
        passwordField.setFont(new Font("SansSerif", Font.PLAIN, 13));
        formCard.add(passwordField);

        Label emailLabel = new Label("EMAIL ADDRESS");
        emailLabel.setBounds(20, 145, 200, 22);
        emailLabel.setFont(new Font("SansSerif", Font.BOLD, 13));
        emailLabel.setForeground(LABEL_COLOR);
        formCard.add(emailLabel);

        emailField = new TextField();
        emailField.setBounds(20, 170, 440, 30);
        emailField.setBackground(FIELD_BG);
        emailField.setFont(new Font("SansSerif", Font.PLAIN, 13));
        formCard.add(emailField);

        mainCard.add(formCard);

        Panel btnPanel = new Panel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.setBounds(150, 368, 300, 44);
        btnPanel.setBackground(new Color(230, 218, 198));

        confirmButton = new Button("CONFIRM");
        confirmButton.setFont(new Font("SansSerif", Font.BOLD, 14));
        confirmButton.setBackground(TITLE_BG);
        confirmButton.setForeground(Color.WHITE);
        confirmButton.setPreferredSize(new Dimension(150, 36));
        confirmButton.addActionListener(this);
        btnPanel.add(confirmButton);
        mainCard.add(btnPanel);

        GridBagConstraints gbc = new GridBagConstraints();
        centerWrapper.add(mainCard, gbc);
        add(centerWrapper, BorderLayout.CENTER);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == confirmButton) {
            String user = usernameField.getText().trim();
            String pass = passwordField.getText().trim();
            String email = emailField.getText().trim();
            if (user.isEmpty() || pass.isEmpty() || email.isEmpty()) {
                Dialog d = new Dialog(mainFrame, "Error", true);
                d.setLayout(new FlowLayout());
                d.add(new Label("Please fill in all fields."));
                Button ok = new Button("OK");
                ok.addActionListener(ev -> d.dispose());
                d.add(ok);
                d.setSize(260, 100);
                d.setLocationRelativeTo(mainFrame);
                d.setVisible(true);
            } else {
                mainFrame.showCard("TRAVEL");
            }
        }
    }
}