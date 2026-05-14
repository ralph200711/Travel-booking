package app.ui;

import java.awt.*;
import java.awt.event.*;

public class PaymentMethodPanel extends Panel implements ActionListener {

    private MainFrame mainFrame;
    private String selectedPayment = "";
    private Button confirmBtn;
    private Label statusLabel;

    private final Color BG_MAP = new Color(210, 195, 170);
    private final Color PANEL_BG = new Color(139, 115, 100);
    private final Color TITLE_BG = new Color(90, 70, 55);
    private final Color BTN_DEFAULT = new Color(50, 38, 26);
    private final Color BTN_SELECTED = new Color(60, 45, 30);

    private final String[] METHODS = {"GCash", "Paymaya", "PayPal", "eCebuana", "BDO", "Security Bank"};
    private Button[] methodButtons;

    public PaymentMethodPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(BG_MAP);
        buildUI();
    }

    private void buildUI() {
        Panel centerWrapper = new Panel(new GridBagLayout());
        centerWrapper.setBackground(BG_MAP);

        Panel mainCard = new Panel(new BorderLayout(0, 10));
        mainCard.setBackground(PANEL_BG);
        mainCard.setPreferredSize(new Dimension(560, 420));

        Panel titlePanel = new Panel(new FlowLayout(FlowLayout.CENTER));
        titlePanel.setBackground(TITLE_BG);
        Label title = new Label("PAYMENT METHOD", Label.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setForeground(Color.WHITE);
        titlePanel.add(title);
        mainCard.add(titlePanel, BorderLayout.NORTH);

        Panel gridPanel = new Panel(new GridLayout(2, 3, 16, 16));
        gridPanel.setBackground(PANEL_BG);

        methodButtons = new Button[METHODS.length];
        for (int i = 0; i < METHODS.length; i++) {
            Button btn = new Button(METHODS[i]);
            btn.setFont(new Font("SansSerif", Font.BOLD, 13));
            btn.setBackground(BTN_DEFAULT);
            btn.setForeground(Color.WHITE);
            btn.setPreferredSize(new Dimension(140, 100));
            btn.addActionListener(this);
            methodButtons[i] = btn;
            gridPanel.add(btn);
        }

        Panel gridWrapper = new Panel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        gridWrapper.setBackground(PANEL_BG);
        gridWrapper.add(gridPanel);
        mainCard.add(gridWrapper, BorderLayout.CENTER);

        Panel bottomPanel = new Panel(new GridLayout(2, 1, 0, 4));
        bottomPanel.setBackground(PANEL_BG);

        statusLabel = new Label("No payment method selected.", Label.CENTER);
        statusLabel.setFont(new Font("SansSerif", Font.ITALIC, 12));
        statusLabel.setForeground(new Color(240, 220, 190));
        bottomPanel.add(statusLabel);

        Panel btnRow = new Panel(new FlowLayout(FlowLayout.CENTER));
        btnRow.setBackground(PANEL_BG);
        confirmBtn = new Button("CONFIRM");
        confirmBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        confirmBtn.setBackground(TITLE_BG);
        confirmBtn.setForeground(Color.WHITE);
        confirmBtn.setPreferredSize(new Dimension(150, 36));
        confirmBtn.addActionListener(this);
        btnRow.add(confirmBtn);
        bottomPanel.add(btnRow);

        mainCard.add(bottomPanel, BorderLayout.SOUTH);

        GridBagConstraints gbc = new GridBagConstraints();
        centerWrapper.add(mainCard, gbc);
        add(centerWrapper, BorderLayout.CENTER);
    }

    private void resetAllButtons() {
        for (Button b : methodButtons) {
            b.setBackground(BTN_DEFAULT);
            b.setForeground(Color.WHITE);
        }
    }

    public void actionPerformed(ActionEvent e) {
        for (int i = 0; i < METHODS.length; i++) {
            if (e.getSource() == methodButtons[i]) {
                if (selectedPayment.equals(METHODS[i])) {
                    selectedPayment = "";
                    resetAllButtons();
                    statusLabel.setText("No payment method selected.");
                } else {
                    selectedPayment = METHODS[i];
                    resetAllButtons();
                    methodButtons[i].setBackground(BTN_SELECTED);
                    methodButtons[i].setForeground(new Color(255, 220, 100));
                    statusLabel.setText("Selected: " + selectedPayment);
                }
                return;
            }
        }
        if (e.getSource() == confirmBtn) {
            if (selectedPayment.isEmpty()) {
                Dialog d = new Dialog(mainFrame, "Error", true);
                d.setLayout(new FlowLayout());
                d.add(new Label("Please select a payment method."));
                Button ok = new Button("OK");
                ok.addActionListener(ev -> d.dispose());
                d.add(ok);
                d.setSize(280, 100);
                d.setLocationRelativeTo(mainFrame);
                d.setVisible(true);
            } else {
                mainFrame.showCard("FINALIZE");
            }
        }
    }
}