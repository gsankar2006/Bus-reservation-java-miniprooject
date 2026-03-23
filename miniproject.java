import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;

public class BusReservationFullGUI extends JFrame {

    JComboBox<String> busSelector;
    JButton[] seatButtons = new JButton[12];
    HashMap<String, String[]> busData = new HashMap<>();

    JLabel infoLabel;

    public BusReservationFullGUI() {
        setTitle("Advanced Bus Reservation System");
        setSize(600, 500);
        setLayout(new BorderLayout());

        // Top Panel (Bus Selection)
        JPanel topPanel = new JPanel();
        busSelector = new JComboBox<>(new String[]{"Bus 101", "Bus 102"});
        topPanel.add(new JLabel("Select Bus: "));
        topPanel.add(busSelector);
        add(topPanel, BorderLayout.NORTH);

        // Initialize buses
        busData.put("Bus 101", new String[12]);
        busData.put("Bus 102", new String[12]);

        // Seat Panel
        JPanel seatPanel = new JPanel(new GridLayout(6, 2, 10, 10));

        for (int i = 0; i < 12; i++) {
            seatButtons[i] = new JButton("Seat " + (i + 1));
            seatButtons[i].setBackground(Color.GREEN);

            int index = i;
            seatButtons[i].addActionListener(e -> handleSeatClick(index));

            seatPanel.add(seatButtons[i]);
        }

        add(seatPanel, BorderLayout.CENTER);

        // Bottom Panel
        JPanel bottomPanel = new JPanel();

        JButton viewBtn = new JButton("View Passengers");
        JButton resetBtn = new JButton("Reset Bus");

        viewBtn.addActionListener(e -> viewPassengers());
        resetBtn.addActionListener(e -> resetBus());

        bottomPanel.add(viewBtn);
        bottomPanel.add(resetBtn);

        infoLabel = new JLabel("Ticket Price: ₹500");
        bottomPanel.add(infoLabel);

        add(bottomPanel, BorderLayout.SOUTH);

        busSelector.addActionListener(e -> refreshSeats());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    void handleSeatClick(int index) {
        String selectedBus = (String) busSelector.getSelectedItem();
        String[] seats = busData.get(selectedBus);

        if (seats[index] == null) {
            String name = JOptionPane.showInputDialog("Enter Passenger Name:");
            if (name != null && !name.isEmpty()) {
                seats[index] = name;
                seatButtons[index].setBackground(Color.RED);
                seatButtons[index].setText("Booked");
                JOptionPane.showMessageDialog(this,
                        "Seat Booked!\nPrice: ₹500\nPassenger: " + name);
            }
        } else {
            int choice = JOptionPane.showConfirmDialog(this,
                    "Cancel booking for " + seats[index] + "?");

            if (choice == JOptionPane.YES_OPTION) {
                seats[index] = null;
                seatButtons[index].setBackground(Color.GREEN);
                seatButtons[index].setText("Seat " + (index + 1));
                JOptionPane.showMessageDialog(this, "Booking Cancelled!");
            }
        }
    }

    void viewPassengers() {
        String selectedBus = (String) busSelector.getSelectedItem();
        String[] seats = busData.get(selectedBus);

        StringBuilder sb = new StringBuilder("Passenger List:\n");

        for (int i = 0; i < seats.length; i++) {
            if (seats[i] != null) {
                sb.append("Seat ").append(i + 1)
                  .append(": ").append(seats[i])
                  .append("\n");
            }
        }

        if (sb.length() == 17) {
            sb.append("No bookings yet.");
        }

        JOptionPane.showMessageDialog(this, sb.toString());
    }

    void resetBus() {
        String selectedBus = (String) busSelector.getSelectedItem();
        busData.put(selectedBus, new String[12]);
        refreshSeats();
        JOptionPane.showMessageDialog(this, "Bus reset सफल!");
    }

    void refreshSeats() {
        String selectedBus = (String) busSelector.getSelectedItem();
        String[] seats = busData.get(selectedBus);

        for (int i = 0; i < seats.length; i++) {
            if (seats[i] == null) {
                seatButtons[i].setBackground(Color.GREEN);
                seatButtons[i].setText("Seat " + (i + 1));
            } else {
                seatButtons[i].setBackground(Color.RED);
                seatButtons[i].setText("Booked");
            }
        }
    }

    public static void main(String[] args) {
        new BusReservationFullGUI();
    }
}
