package app.ui;

import java.awt.*;
import java.awt.event.*;
import java.time.*;
import java.time.format.*;
import java.util.*;

public class TravelSearchPanel extends Panel implements ActionListener {

    private MainFrame mainFrame;
    private Choice destinationChoice;
    private Label dateDisplayLabel;
    private Button datePickerBtn;
    private Label ticketCountLabel;
    private Button minusBtn;
    private Button plusBtn;
    private Button searchBtn;
    private int ticketCount = 1;
    private String selectedDate = "";

    private final Color BG_MAP = new Color(210, 195, 170);
    private final Color PANEL_BG = new Color(139, 115, 100);
    private final Color TITLE_BG = new Color(90, 70, 55);
    private final Color FIELD_BG = new Color(220, 208, 192);
    private final Color LABEL_COLOR = new Color(30, 20, 10);

    private final String[] DESTINATIONS = {
            "select country / place",
            "Tokyo, Japan", "Paris, France", "Dubai, UAE", "Seoul, South Korea",
            "Singapore", "New York, USA", "Bangkok, Thailand", "London, UK",
            "Rome, Italy", "Sydney, Australia", "Toronto, Canada", "Los Angeles, USA",
            "Amsterdam, Netherlands", "Barcelona, Spain", "Istanbul, Turkey", "Philippines"
    };

    public TravelSearchPanel(MainFrame mainFrame) {
        this.mainFrame = mainFrame;
        setLayout(new BorderLayout());
        setBackground(BG_MAP);
        buildUI();
    }

    private void buildUI() {
        Panel centerWrapper = new Panel(new GridBagLayout());
        centerWrapper.setBackground(BG_MAP);

        Panel row = new Panel(new GridLayout(1, 2, 20, 0));
        row.setBackground(BG_MAP);
        row.setPreferredSize(new Dimension(860, 420));

        Panel leftCard = new Panel(null);
        leftCard.setBackground(PANEL_BG);

        Label titleLabel = new Label("TRAVEL AND EXPLORE THE WORLD");
        titleLabel.setBounds(20, 18, 400, 28);
        titleLabel.setFont(new Font("Serif", Font.BOLD, 16));
        titleLabel.setForeground(Color.WHITE);
        leftCard.add(titleLabel);

        Label whereLabel = new Label("Where to?");
        whereLabel.setBounds(20, 65, 200, 22);
        whereLabel.setFont(new Font("Serif", Font.BOLD, 15));
        whereLabel.setForeground(Color.WHITE);
        leftCard.add(whereLabel);

        destinationChoice = new Choice();
        destinationChoice.setBounds(20, 92, 360, 28);
        destinationChoice.setBackground(FIELD_BG);
        destinationChoice.setFont(new Font("SansSerif", Font.PLAIN, 13));
        for (String d : DESTINATIONS) destinationChoice.add(d);
        leftCard.add(destinationChoice);

        Label dateLabel = new Label("Travel Date");
        dateLabel.setBounds(20, 140, 200, 22);
        dateLabel.setFont(new Font("Serif", Font.BOLD, 15));
        dateLabel.setForeground(Color.WHITE);
        leftCard.add(dateLabel);

        dateDisplayLabel = new Label("No date selected");
        dateDisplayLabel.setBounds(20, 168, 270, 28);
        dateDisplayLabel.setBackground(FIELD_BG);
        dateDisplayLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        dateDisplayLabel.setForeground(new Color(80, 60, 40));
        leftCard.add(dateDisplayLabel);

        datePickerBtn = new Button("Pick Date");
        datePickerBtn.setBounds(300, 168, 80, 28);
        datePickerBtn.setFont(new Font("SansSerif", Font.BOLD, 11));
        datePickerBtn.setBackground(TITLE_BG);
        datePickerBtn.setForeground(Color.WHITE);
        datePickerBtn.addActionListener(this);
        leftCard.add(datePickerBtn);

        Label ticketLabel = new Label("Tickets");
        ticketLabel.setBounds(20, 216, 200, 22);
        ticketLabel.setFont(new Font("Serif", Font.BOLD, 15));
        ticketLabel.setForeground(Color.WHITE);
        leftCard.add(ticketLabel);

        Panel ticketRow = new Panel(null);
        ticketRow.setBounds(20, 244, 360, 36);
        ticketRow.setBackground(FIELD_BG);

        minusBtn = new Button("-");
        minusBtn.setBounds(0, 0, 40, 36);
        minusBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        minusBtn.setBackground(PANEL_BG);
        minusBtn.setForeground(Color.WHITE);
        minusBtn.addActionListener(this);
        ticketRow.add(minusBtn);

        ticketCountLabel = new Label("1 Passenger", Label.CENTER);
        ticketCountLabel.setBounds(40, 0, 280, 36);
        ticketCountLabel.setFont(new Font("SansSerif", Font.PLAIN, 13));
        ticketCountLabel.setBackground(FIELD_BG);
        ticketRow.add(ticketCountLabel);

        plusBtn = new Button("+");
        plusBtn.setBounds(320, 0, 40, 36);
        plusBtn.setFont(new Font("SansSerif", Font.BOLD, 16));
        plusBtn.setBackground(PANEL_BG);
        plusBtn.setForeground(Color.WHITE);
        plusBtn.addActionListener(this);
        ticketRow.add(plusBtn);

        leftCard.add(ticketRow);

        searchBtn = new Button("SEARCH");
        searchBtn.setBounds(110, 320, 160, 40);
        searchBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        searchBtn.setBackground(TITLE_BG);
        searchBtn.setForeground(Color.WHITE);
        searchBtn.addActionListener(this);
        leftCard.add(searchBtn);

        Panel rightCard = new Panel(new BorderLayout());
        rightCard.setBackground(PANEL_BG);

        Panel ratesTitlePanel = new Panel(new FlowLayout(FlowLayout.CENTER));
        ratesTitlePanel.setBackground(TITLE_BG);
        Label ratesTitle = new Label("TICKET RATES", Label.CENTER);
        ratesTitle.setFont(new Font("SansSerif", Font.BOLD, 14));
        ratesTitle.setForeground(Color.WHITE);
        ratesTitlePanel.add(ratesTitle);
        rightCard.add(ratesTitlePanel, BorderLayout.NORTH);

        Panel ratesList = new Panel(new GridLayout(0, 1, 0, 2));
        ratesList.setBackground(PANEL_BG);

        String[] destinations = {
                "Tokyo, Japan", "Paris, France", "Dubai, UAE", "Seoul, South Korea",
                "Singapore", "New York, USA", "Bangkok, Thailand", "London, UK",
                "Rome, Italy", "Sydney, Australia", "Toronto, Canada", "Los Angeles, USA",
                "Amsterdam, Netherlands", "Barcelona, Spain", "Istanbul, Turkey"
        };
        String[] rates = {
                "\u20B126,500 \u2013 \u20B153,000", "\u20B129,500 \u2013 \u20B159,000",
                "\u20B117,700 \u2013 \u20B141,300", "\u20B123,600 \u2013 \u20B150,200",
                "\u20B114,700 \u2013 \u20B135,400", "\u20B135,400 \u2013 \u20B170,800",
                "\u20B111,800 \u2013 \u20B129,500", "\u20B132,400 \u2013 \u20B164,900",
                "\u20B129,500 \u2013 \u20B156,000", "\u20B141,300 \u2013 \u20B182,600",
                "\u20B138,000 \u2013 \u20B176,000", "\u20B133,500 \u2013 \u20B167,000",
                "\u20B130,200 \u2013 \u20B160,400", "\u20B128,800 \u2013 \u20B157,600",
                "\u20B122,100 \u2013 \u20B144,200"
        };

        for (int i = 0; i < destinations.length; i++) {
            Label dest = new Label("  \u2022 " + destinations[i]);
            dest.setFont(new Font("SansSerif", Font.BOLD, 12));
            dest.setForeground(Color.WHITE);
            dest.setBackground(PANEL_BG);
            ratesList.add(dest);
            Label rate = new Label("      " + rates[i]);
            rate.setFont(new Font("SansSerif", Font.PLAIN, 11));
            rate.setForeground(new Color(240, 230, 210));
            rate.setBackground(PANEL_BG);
            ratesList.add(rate);
        }

        ScrollPane scroll = new ScrollPane();
        scroll.add(ratesList);
        rightCard.add(scroll, BorderLayout.CENTER);

        row.add(leftCard);
        row.add(rightCard);

        GridBagConstraints gbc = new GridBagConstraints();
        centerWrapper.add(row, gbc);
        add(centerWrapper, BorderLayout.CENTER);
    }

    private void showCalendarDialog() {
        Dialog calDialog = new Dialog(mainFrame, "Pick a Travel Date", true);
        calDialog.setLayout(new BorderLayout(0, 0));
        calDialog.setSize(320, 300);
        calDialog.setLocationRelativeTo(mainFrame);
        calDialog.setResizable(false);

        Color CAL_BG = new Color(90, 70, 55);
        Color CAL_HEADER = new Color(60, 45, 30);
        Color CAL_CELL = new Color(139, 115, 100);
        Color CAL_SELECT = new Color(210, 170, 100);
        Color CAL_TODAY = new Color(180, 140, 80);

        final int[] currentYear = { LocalDate.now().getYear() };
        final int[] currentMonth = { LocalDate.now().getMonthValue() };
        final int[] selectedDay = { -1 };

        Panel headerPanel = new Panel(new BorderLayout());
        headerPanel.setBackground(CAL_HEADER);

        Button prevBtn = new Button("<");
        prevBtn.setBackground(CAL_HEADER);
        prevBtn.setForeground(Color.WHITE);
        prevBtn.setFont(new Font("SansSerif", Font.BOLD, 14));

        Label monthYearLabel = new Label("", Label.CENTER);
        monthYearLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        monthYearLabel.setForeground(Color.WHITE);
        monthYearLabel.setBackground(CAL_HEADER);

        Button nextBtn = new Button(">");
        nextBtn.setBackground(CAL_HEADER);
        nextBtn.setForeground(Color.WHITE);
        nextBtn.setFont(new Font("SansSerif", Font.BOLD, 14));

        headerPanel.add(prevBtn, BorderLayout.WEST);
        headerPanel.add(monthYearLabel, BorderLayout.CENTER);
        headerPanel.add(nextBtn, BorderLayout.EAST);

        Panel daysHeaderPanel = new Panel(new GridLayout(1, 7));
        daysHeaderPanel.setBackground(CAL_HEADER);
        String[] dayNames = {"Su", "Mo", "Tu", "We", "Th", "Fr", "Sa"};
        for (String dn : dayNames) {
            Label dl = new Label(dn, Label.CENTER);
            dl.setFont(new Font("SansSerif", Font.BOLD, 11));
            dl.setForeground(new Color(210, 190, 150));
            dl.setBackground(CAL_HEADER);
            daysHeaderPanel.add(dl);
        }

        Panel topSection = new Panel(new BorderLayout());
        topSection.add(headerPanel, BorderLayout.NORTH);
        topSection.add(daysHeaderPanel, BorderLayout.SOUTH);
        topSection.setBackground(CAL_HEADER);
        calDialog.add(topSection, BorderLayout.NORTH);

        Panel calGrid = new Panel(new GridLayout(6, 7, 2, 2));
        calGrid.setBackground(CAL_BG);
        calDialog.add(calGrid, BorderLayout.CENTER);

        Panel bottomPanel = new Panel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.setBackground(CAL_HEADER);
        Button selectBtn = new Button("SELECT DATE");
        selectBtn.setFont(new Font("SansSerif", Font.BOLD, 12));
        selectBtn.setBackground(new Color(160, 130, 80));
        selectBtn.setForeground(Color.WHITE);
        bottomPanel.add(selectBtn);
        calDialog.add(bottomPanel, BorderLayout.SOUTH);

        final Button[] dayButtons = new Button[42];
        for (int i = 0; i < 42; i++) {
            dayButtons[i] = new Button("");
            dayButtons[i].setBackground(CAL_BG);
            dayButtons[i].setForeground(Color.WHITE);
            dayButtons[i].setFont(new Font("SansSerif", Font.PLAIN, 12));
            calGrid.add(dayButtons[i]);
        }

        Runnable renderCalendar = new Runnable() {
            public void run() {
                LocalDate first = LocalDate.of(currentYear[0], currentMonth[0], 1);
                String label = first.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH)
                        + " " + currentYear[0];
                monthYearLabel.setText(label);
                int startDow = first.getDayOfWeek().getValue() % 7;
                int daysInMonth = first.lengthOfMonth();
                LocalDate today = LocalDate.now();

                for (int i = 0; i < 42; i++) {
                    int day = i - startDow + 1;
                    if (day < 1 || day > daysInMonth) {
                        dayButtons[i].setLabel("");
                        dayButtons[i].setEnabled(false);
                        dayButtons[i].setBackground(CAL_BG);
                    } else {
                        int finalDay = day;
                        dayButtons[i].setLabel(String.valueOf(day));
                        dayButtons[i].setEnabled(true);
                        if (day == selectedDay[0]) {
                            dayButtons[i].setBackground(CAL_SELECT);
                            dayButtons[i].setForeground(new Color(40, 20, 0));
                        } else if (currentYear[0] == today.getYear()
                                && currentMonth[0] == today.getMonthValue()
                                && day == today.getDayOfMonth()) {
                            dayButtons[i].setBackground(CAL_TODAY);
                            dayButtons[i].setForeground(Color.WHITE);
                        } else {
                            dayButtons[i].setBackground(CAL_CELL);
                            dayButtons[i].setForeground(Color.WHITE);
                        }
                        final int idx = i;
                        for (ActionListener al : dayButtons[i].getActionListeners()) {
                            dayButtons[i].removeActionListener(al);
                        }
                        dayButtons[i].addActionListener(ev -> {
                            selectedDay[0] = finalDay;
                            run();
                        });
                    }
                }
            }
        };

        renderCalendar.run();

        prevBtn.addActionListener(ev -> {
            currentMonth[0]--;
            if (currentMonth[0] < 1) { currentMonth[0] = 12; currentYear[0]--; }
            selectedDay[0] = -1;
            renderCalendar.run();
        });

        nextBtn.addActionListener(ev -> {
            currentMonth[0]++;
            if (currentMonth[0] > 12) { currentMonth[0] = 1; currentYear[0]++; }
            selectedDay[0] = -1;
            renderCalendar.run();
        });

        selectBtn.addActionListener(ev -> {
            if (selectedDay[0] == -1) {
                Dialog err = new Dialog(mainFrame, "Error", true);
                err.setLayout(new FlowLayout());
                err.add(new Label("Please select a day first."));
                Button ok = new Button("OK");
                ok.addActionListener(e2 -> err.dispose());
                err.add(ok);
                err.setSize(240, 90);
                err.setLocationRelativeTo(mainFrame);
                err.setVisible(true);
            } else {
                LocalDate picked = LocalDate.of(currentYear[0], currentMonth[0], selectedDay[0]);
                DateTimeFormatter fmt = DateTimeFormatter.ofPattern("MMMM dd, yyyy");
                selectedDate = picked.format(fmt);
                dateDisplayLabel.setText(selectedDate);
                calDialog.dispose();
            }
        });

        calDialog.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { calDialog.dispose(); }
        });

        calDialog.setVisible(true);
    }

    public void resetFields() {
        destinationChoice.select(0);
        selectedDate = "";
        dateDisplayLabel.setText("No date selected");
        ticketCount = 1;
        ticketCountLabel.setText("1 Passenger");
    }

    public String getSelectedDestination() {
        return destinationChoice.getSelectedItem();
    }

    public String getSelectedDate() {
        return selectedDate;
    }

    public int getTicketCount() {
        return ticketCount;
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == minusBtn) {
            if (ticketCount > 1) {
                ticketCount--;
                ticketCountLabel.setText(ticketCount + (ticketCount == 1 ? " Passenger" : " Passengers"));
            }
        } else if (e.getSource() == plusBtn) {
            if (ticketCount < 30) {
                ticketCount++;
                ticketCountLabel.setText(ticketCount + " Passengers");
            }
        } else if (e.getSource() == datePickerBtn) {
            showCalendarDialog();
        } else if (e.getSource() == searchBtn) {
            String dest = destinationChoice.getSelectedItem();
            if (dest.equals("select country / place") || selectedDate.isEmpty()) {
                Dialog d = new Dialog(mainFrame, "Error", true);
                d.setLayout(new FlowLayout());
                d.add(new Label("Please select a destination and travel date."));
                Button ok = new Button("OK");
                ok.addActionListener(ev -> d.dispose());
                d.add(ok);
                d.setSize(360, 100);
                d.setLocationRelativeTo(mainFrame);
                d.setVisible(true);
            } else {
                mainFrame.showCard("PAYMENT");
            }
        }
    }
}