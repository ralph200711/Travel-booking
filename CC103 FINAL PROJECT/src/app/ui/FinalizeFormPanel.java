package app.ui;

import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FinalizeFormPanel extends Panel implements ActionListener {

    private MainFrame mainFrame;
    private Button cancelBtn;
    private Button confirmBtn;
    private TextArea summaryArea;
    private Choice departureTimeChoice;

    private String destination = "";
    private String travelDate = "";
    private int tickets = 1;

    private final Color BG_MAP = new Color(210, 195, 170);
    private final Color PANEL_BG = new Color(139, 115, 100);
    private final Color TITLE_BG = new Color(90, 70, 55);
    private final Color FIELD_BG = new Color(80, 62, 46);
    private final Color BTN_COLOR = new Color(160, 135, 110);

    private final String[] DEPARTURE_TIMES = {
            "-- Select Departure Time --",
            "05:00 AM - Early Morning",
            "07:30 AM - Morning",
            "09:00 AM - Morning",
            "11:00 AM - Late Morning",
            "12:00 PM - Noon",
            "02:00 PM - Afternoon",
            "04:30 PM - Late Afternoon",
            "06:00 PM - Evening",
            "08:00 PM - Night",
            "10:30 PM - Late Night",
            "12:00 AM - Midnight"
    };

    public FinalizeFormPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(BG_MAP);
        buildUI();
    }

    private void buildUI() {
        Panel centerWrapper = new Panel(new GridBagLayout());
        centerWrapper.setBackground(BG_MAP);

        Panel mainCard = new Panel(null);
        mainCard.setBackground(PANEL_BG);
        mainCard.setPreferredSize(new Dimension(460, 460));

        Panel titlePanel = new Panel(new FlowLayout(FlowLayout.CENTER));
        titlePanel.setBounds(80, 10, 300, 44);
        titlePanel.setBackground(TITLE_BG);
        Label title = new Label("FINALIZE FORM", Label.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        title.setForeground(Color.WHITE);
        titlePanel.add(title);
        mainCard.add(titlePanel);

        Label cancelLabel = new Label("CANCEL BOOKING?");
        cancelLabel.setBounds(30, 72, 400, 22);
        cancelLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        cancelLabel.setForeground(Color.WHITE);
        mainCard.add(cancelLabel);

        cancelBtn = new Button("YES, CANCEL");
        cancelBtn.setBounds(30, 100, 400, 34);
        cancelBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        cancelBtn.setBackground(BTN_COLOR);
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.addActionListener(this);
        mainCard.add(cancelBtn);

        Label deptLabel = new Label("DEPARTURE TIME:");
        deptLabel.setBounds(30, 152, 300, 22);
        deptLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        deptLabel.setForeground(Color.WHITE);
        mainCard.add(deptLabel);

        departureTimeChoice = new Choice();
        departureTimeChoice.setBounds(30, 178, 400, 28);
        departureTimeChoice.setBackground(new Color(220, 208, 192));
        departureTimeChoice.setFont(new Font("SansSerif", Font.PLAIN, 13));
        for (String t : DEPARTURE_TIMES) departureTimeChoice.add(t);
        mainCard.add(departureTimeChoice);

        Label summaryLabel = new Label("BOOKING SUMMARY:");
        summaryLabel.setBounds(30, 220, 300, 22);
        summaryLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        summaryLabel.setForeground(Color.WHITE);
        mainCard.add(summaryLabel);

        summaryArea = new TextArea("", 5, 30, TextArea.SCROLLBARS_NONE);
        summaryArea.setBounds(30, 248, 400, 120);
        summaryArea.setBackground(FIELD_BG);
        summaryArea.setForeground(new Color(230, 215, 190));
        summaryArea.setFont(new Font("SansSerif", Font.PLAIN, 13));
        summaryArea.setEditable(false);
        mainCard.add(summaryArea);

        confirmBtn = new Button("CONFIRM BOOKING");
        confirmBtn.setBounds(130, 390, 200, 38);
        confirmBtn.setFont(new Font("SansSerif", Font.BOLD, 13));
        confirmBtn.setBackground(TITLE_BG);
        confirmBtn.setForeground(Color.WHITE);
        confirmBtn.addActionListener(this);
        mainCard.add(confirmBtn);

        GridBagConstraints gbc = new GridBagConstraints();
        centerWrapper.add(mainCard, gbc);
        add(centerWrapper, BorderLayout.CENTER);
    }

    public void setDepartureOptions(String dest, String date, int ticketCount) {
        this.destination = dest;
        this.travelDate = date;
        this.tickets = ticketCount;
        departureTimeChoice.select(0);
        summaryArea.setText(
                "Destination : " + destination + "\n" +
                        "Travel Date  : " + travelDate + "\n" +
                        "Passengers   : " + tickets + (tickets == 1 ? " Passenger" : " Passengers") + "\n" +
                        "Departure    : (select a time above)"
        );
    }

    private void refreshSummary() {
        String depTime = departureTimeChoice.getSelectedIndex() == 0
                ? "(select a time above)"
                : departureTimeChoice.getSelectedItem();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("MM/dd/yyyy hh:mm a");
        String booked = LocalDateTime.now().format(dtf);
        summaryArea.setText(
                "Destination : " + destination + "\n" +
                        "Travel Date  : " + travelDate + "\n" +
                        "Passengers   : " + tickets + (tickets == 1 ? " Passenger" : " Passengers") + "\n" +
                        "Departure    : " + depTime + "\n" +
                        "Booked At    : " + booked
        );
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == cancelBtn) {
            summaryArea.setText("");
            departureTimeChoice.select(0);
            mainFrame.resetToTravel();
        } else if (e.getSource() == confirmBtn) {
            if (departureTimeChoice.getSelectedIndex() == 0) {
                Dialog d = new Dialog(mainFrame, "Error", true);
                d.setLayout(new FlowLayout());
                d.add(new Label("Please select a departure time."));
                Button ok = new Button("OK");
                ok.addActionListener(ev -> d.dispose());
                d.add(ok);
                d.setSize(300, 100);
                d.setLocationRelativeTo(mainFrame);
                d.setVisible(true);
                return;
            }
            refreshSummary();
            Dialog d = new Dialog(mainFrame, "Booking Confirmed", true);
            d.setLayout(new FlowLayout());
            d.add(new Label("Your booking has been confirmed! Thank you."));
            Button ok = new Button("OK");
            ok.addActionListener(ev -> d.dispose());
            d.add(ok);
            d.setSize(360, 100);
            d.setLocationRelativeTo(mainFrame);
            d.setVisible(true);
        }
    }
}