package app.ui;

import java.awt.*;
import java.awt.event.*;

public class MainFrame extends Frame {

    private CardLayout cardLayout;
    private Panel cardPanel;

    private InformationFormPanel informationFormPanel;
    private TravelSearchPanel travelSearchPanel;
    private PaymentMethodPanel paymentMethodPanel;
    private FinalizeFormPanel finalizeFormPanel;

    public MainFrame() {
        setTitle("FlyScapes");
        setSize(990, 560);
        setLocationRelativeTo(null);
        setResizable(false);

        cardLayout = new CardLayout();
        cardPanel = new Panel(cardLayout);

        informationFormPanel = new InformationFormPanel(this);
        travelSearchPanel = new TravelSearchPanel(this);
        paymentMethodPanel = new PaymentMethodPanel(this);
        finalizeFormPanel = new FinalizeFormPanel(this);

        cardPanel.add(informationFormPanel, "INFO");
        cardPanel.add(travelSearchPanel, "TRAVEL");
        cardPanel.add(paymentMethodPanel, "PAYMENT");
        cardPanel.add(finalizeFormPanel, "FINALIZE");

        add(cardPanel);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    public void showCard(String name) {
        if (name.equals("FINALIZE")) {
            finalizeFormPanel.setDepartureOptions(
                    travelSearchPanel.getSelectedDestination(),
                    travelSearchPanel.getSelectedDate(),
                    travelSearchPanel.getTicketCount()
            );
        }
        cardLayout.show(cardPanel, name);
    }

    public void resetToTravel() {
        travelSearchPanel.resetFields();
        cardLayout.show(cardPanel, "TRAVEL");
    }
}