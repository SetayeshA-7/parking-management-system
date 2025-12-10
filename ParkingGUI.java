import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ParkingGUI extends JFrame
{
    private ParkingLot parkingLot;
    private JTextArea logArea;
    private JPanel parkingPanel;
    private JLabel statusLabel;

    public ParkingGUI()
    {
        initializeParkingLot();
        initializeUI();
        updateDisplay(); //O(nm+q)
    }

    private void initializeParkingLot()
    {
        parkingLot = new ParkingLot(4, 5);  //O(n)
    }

    private void initializeUI()
    {
        setTitle("Parking Management System - Data Structures Project");
        setSize(1400, 900);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        createMenuBar();
        add(createControlPanel(), BorderLayout.WEST);
        add(createParkingVisualization(), BorderLayout.CENTER);
        add(createLogPanel(), BorderLayout.SOUTH);
        add(createStatusBar(), BorderLayout.NORTH);
    }

    private void createMenuBar()
    {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("File");
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);

        JMenu opsMenu = new JMenu("Operations");
        JMenuItem resetItem = new JMenuItem("Reset Parking");
        resetItem.addActionListener(e -> resetParking());
        opsMenu.add(resetItem);

        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAbout());
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(opsMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);
    }

    private JPanel createControlPanel()
    {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createTitledBorder("Control Panel"));
        panel.setPreferredSize(new Dimension(350, 800));
        panel.setBackground(new Color(245, 245, 245));

        JLabel titleLabel = new JLabel("PARKING CONTROLS");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        titleLabel.setForeground(new Color(0, 100, 0));
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(20));

        // 1. PARK CAR Section
        addSectionTitle(panel, "1. PARK CAR");

        JPanel parkIdPanel = new JPanel(new FlowLayout());
        JTextField carIdField = new JTextField(12);
        carIdField.setFont(new Font("Arial", Font.PLAIN, 14));
        parkIdPanel.add(new JLabel("Car ID:"));
        parkIdPanel.add(carIdField);
        panel.add(parkIdPanel);

        JPanel parkBtnPanel = new JPanel(new FlowLayout());
        JButton parkAutoBtn = createStyledButton("Park Auto", new Color(0, 150, 0));
        parkAutoBtn.addActionListener(e -> {
            String carId = carIdField.getText().trim().toUpperCase();
            if (!carId.isEmpty())
            {
                parkCar(new Car(carId));
                carIdField.setText("");
            }
            else{JOptionPane.showMessageDialog(this, "Please enter a car ID", "Error", JOptionPane.ERROR_MESSAGE);}
        });

        JButton parkRowBtn = createStyledButton("Park in Row", new Color(0, 120, 200));
        parkRowBtn.addActionListener(e -> {
            String carId = carIdField.getText().trim().toUpperCase();
            if (!carId.isEmpty())
            {
                String rowStr = JOptionPane.showInputDialog(this, "Enter row number (1-4):");
                if (rowStr != null && !rowStr.trim().isEmpty())
                {
                    try
                    {
                        int row = Integer.parseInt(rowStr.trim()) - 1;
                        if (row >= 0 && row < 4)
                        {
                            parkCarInRow(new Car(carId), row);
                            carIdField.setText("");
                        }
                        else{JOptionPane.showMessageDialog(this, "Row must be between 1 and 4", "Error", JOptionPane.ERROR_MESSAGE);}
                    }
                    catch (NumberFormatException ex){JOptionPane.showMessageDialog(this, "Invalid row number", "Error", JOptionPane.ERROR_MESSAGE);}
                }
            }
            else{JOptionPane.showMessageDialog(this, "Please enter a car ID", "Error", JOptionPane.ERROR_MESSAGE);}
        });

        parkBtnPanel.add(parkAutoBtn);
        parkBtnPanel.add(parkRowBtn);
        panel.add(parkBtnPanel);
        panel.add(Box.createVerticalStrut(25));

        // 2. FIND CAR Section
        addSectionTitle(panel, "2. FIND CAR");

        JPanel findPanel = new JPanel(new FlowLayout());
        JTextField findField = new JTextField(12);
        findField.setFont(new Font("Arial", Font.PLAIN, 14));
        JButton findBtn = createStyledButton("Find", new Color(255, 140, 0));
        findBtn.addActionListener(e -> {
            String carId = findField.getText().trim().toUpperCase();
            if (!carId.isEmpty())
            {
                findCar(carId);
                findField.setText("");
            }
        });
        findPanel.add(findField);
        findPanel.add(findBtn);
        panel.add(findPanel);
        panel.add(Box.createVerticalStrut(25));

        // 3. REMOVE CAR Section
        addSectionTitle(panel, "3. REMOVE CAR");

        JPanel removePanel = new JPanel(new FlowLayout());
        JTextField removeField = new JTextField(12);
        removeField.setFont(new Font("Arial", Font.PLAIN, 14));
        JButton removeBtn = createStyledButton("Remove", new Color(200, 0, 0));
        removeBtn.addActionListener(e -> {
            String carId = removeField.getText().trim().toUpperCase();
            if (!carId.isEmpty())
            {
                removeCar(carId);
                removeField.setText("");
            }
        });
        removePanel.add(removeField);
        removePanel.add(removeBtn);
        panel.add(removePanel);
        panel.add(Box.createVerticalStrut(25));

        // 4. SORT STACK Section
        addSectionTitle(panel, "4. SORT STACK");

        JPanel sortPanel = new JPanel(new FlowLayout());
        JTextField sortField = new JTextField(3);
        sortField.setFont(new Font("Arial", Font.PLAIN, 14));
        JButton sortBtn = createStyledButton("Sort", new Color(150, 0, 200));
        sortBtn.addActionListener(e -> {
            String rowStr = sortField.getText().trim();
            if (!rowStr.isEmpty())
            {
                try
                {
                    int row = Integer.parseInt(rowStr) - 1;
                    if (row >= 0 && row < 4)
                    {
                        sortStack(row);
                        sortField.setText("");
                    }
                    else{JOptionPane.showMessageDialog(this, "Row must be between 1 and 4", "Error", JOptionPane.ERROR_MESSAGE);}
                }
                catch (NumberFormatException ex){JOptionPane.showMessageDialog(this, "Invalid row number", "Error", JOptionPane.ERROR_MESSAGE);}
            }
        });
        sortPanel.add(new JLabel("Row #:"));
        sortPanel.add(sortField);
        sortPanel.add(sortBtn);
        panel.add(sortPanel);
        panel.add(Box.createVerticalStrut(25));

        // 5. MOVE BETWEEN STACKS Section
        addSectionTitle(panel, "5. MOVE BETWEEN STACKS");

        JPanel movePanel = new JPanel(new GridLayout(2, 2, 5, 5));
        JTextField fromField = new JTextField(3);
        JTextField toField = new JTextField(3);
        movePanel.add(new JLabel("From:"));
        movePanel.add(fromField);
        movePanel.add(new JLabel("To:"));
        movePanel.add(toField);
        panel.add(movePanel);

        JButton moveBtn = createStyledButton("Move Cars", new Color(0, 100, 200));
        moveBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        moveBtn.addActionListener(e -> {
            String fromStr = fromField.getText().trim();
            String toStr = toField.getText().trim();
            if (!fromStr.isEmpty() && !toStr.isEmpty())
            {
                try
                {
                    int from = Integer.parseInt(fromStr) - 1;
                    int to = Integer.parseInt(toStr) - 1;
                    if (from >= 0 && from < 4 && to >= 0 && to < 4)
                    {
                        moveCars(from, to);
                        fromField.setText("");
                        toField.setText("");
                    }
                    else{JOptionPane.showMessageDialog(this, "Rows must be between 1 and 4", "Error", JOptionPane.ERROR_MESSAGE);}
                }
                catch (NumberFormatException ex){JOptionPane.showMessageDialog(this, "Invalid row numbers", "Error", JOptionPane.ERROR_MESSAGE);}
            }
        });
        panel.add(Box.createVerticalStrut(10));
        panel.add(moveBtn);
        panel.add(Box.createVerticalStrut(30));

        // 6. UTILITY BUTTONS
        addSectionTitle(panel, "UTILITIES");

        JPanel utilPanel = new JPanel(new FlowLayout());
        JButton refreshBtn = createStyledButton("Refresh Display", new Color(100, 100, 100));
        refreshBtn.addActionListener(e -> updateDisplay());

        JButton randomBtn = createStyledButton("Add Random Cars", new Color(50, 150, 200));
        randomBtn.addActionListener(e -> addRandomCars());

        JButton resetBtn = createStyledButton("Reset Parking", new Color(200, 100, 50));
        resetBtn.addActionListener(e -> resetParking());

        utilPanel.add(refreshBtn);
        utilPanel.add(randomBtn);
        utilPanel.add(resetBtn);
        panel.add(utilPanel);

        return panel;
    }

    private JButton createStyledButton(String text, Color color)
    {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    private void addSectionTitle(JPanel panel, String title)
    {
        JLabel label = new JLabel(title);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setForeground(new Color(60, 60, 60));
        panel.add(label);
        panel.add(Box.createVerticalStrut(10));
    }

    private JPanel createParkingVisualization()
    {
        parkingPanel = new JPanel();
        parkingPanel.setLayout(new GridLayout(1, 4, 20, 20));
        parkingPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(0, 100, 0), 2),
                "Parking Visualization - Each Row is a Stack (LIFO)"
        ));
        parkingPanel.setBackground(new Color(240, 245, 240));
        return parkingPanel;
    }

    private JPanel createLogPanel()
    {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Operation Log"));

        logArea = new JTextArea(8, 80);
        logArea.setEditable(false);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        logArea.setBackground(new Color(250, 250, 250));
        JScrollPane scrollPane = new JScrollPane(logArea);
        scrollPane.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        JButton clearBtn = new JButton("Clear Log");
        clearBtn.addActionListener(e -> logArea.setText(""));

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(clearBtn, BorderLayout.EAST);

        return panel;
    }

    private JPanel createStatusBar()
    {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panel.setBackground(new Color(230, 240, 255));
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEtchedBorder(),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));

        statusLabel = new JLabel();
        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));
        statusLabel.setForeground(new Color(0, 80, 0));

        panel.add(statusLabel);

        return panel;
    }

    // ==== OPERATION METHODS ====

    //O(n) + O(nm+q)
    private void parkCar(Car car)
    {
        try
        {
            //O(n)
            String resultMessage = parkingLot.parkCarToFirstAvailable(car);

            String logMessage;
            if (resultMessage.contains("parked successfully"))
            {
                logMessage = "✅ " + resultMessage;
            }
            else if (resultMessage.contains("already exists"))
            {
                logMessage = "🚫 " + resultMessage;
                JOptionPane.showMessageDialog(this, resultMessage,
                        "Duplicate ID", JOptionPane.ERROR_MESSAGE);
            }
            else if (resultMessage.contains("is full"))
            {
                logMessage = "🅿️ " + resultMessage;
                JOptionPane.showMessageDialog(this, resultMessage,
                        "Parking Full", JOptionPane.WARNING_MESSAGE);
            }
            else if (resultMessage.contains("Could not"))
            {
                logMessage = "⚠️ " + resultMessage;
                JOptionPane.showMessageDialog(this, resultMessage,
                        "Parking Error", JOptionPane.ERROR_MESSAGE);
            }
            else
            {
                logMessage = "📝 " + resultMessage;
            }
            log(logMessage);
        }
        catch (Exception e)
        {
            log("🚨 System error: " + e.getMessage());
            JOptionPane.showMessageDialog(this,
                    "System error: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
        updateDisplay();  //O(nm+q)
    }

    private void parkCarInRow(Car car, int row)
    {
        try
        {
            boolean success = parkingLot.parkCarToStack(car, row);
            if (success){log("✓ Car " + car + " parked in row " + (row+1));}
            else{log("Row is full! Could not park car " + car + " in row " + (row+1));}
        }
        catch (Exception e)
        {
            log("Error: " + e.getMessage());
            JOptionPane.showMessageDialog(this,
                    "Error parking car: " + e.getMessage(),
                    "Parking Error", JOptionPane.ERROR_MESSAGE);
        }
        updateDisplay();  //O(nm+q)
    }

    //O(nm)
    private void findCar(String carId)
    {
        Pair result = parkingLot.findCar(carId);  //O(nm)
        if (result.getFirst() != -1)
        {
            log("✓ Car " + carId + " found in Row " + (result.getFirst()+1) +
                    " (" + (result.getSecond() + 1) + "th Node)");
        }
        else{log("✗ Car " + carId + " not found. (car not exist!)");}
    }

    //O(nm+q)
    private void removeCar(String carId)
    {
        //O(nq)
        boolean success = parkingLot.removeCarFromStackFront(carId);
        if (success){log("✓ Car " + carId + " removed from front of row");}
        else{log("✗ Car " + carId + " not at front of any row. it can not be removed.");}
        updateDisplay();  //O(nm+q)
    }

    //O(nm+q) + O(m log m)
    private void sortStack(int row)
    {
        parkingLot.sortStack(row);  //O(m log m)
        log("Row " + (row+1) + " sorted using Merge Sort algorithm");
        updateDisplay();  //O(nm+q)
    }

    //O(mn) + O(nm+q)
    private void moveCars(int from, int to)
    {
        parkingLot.moveBetweenStacks(from, to);  //O(nm)
        log("Moving cars from Row " + (from+1) + " to Row " + (to+1));
        updateDisplay();  //O(nm+q)
    }

    //O(n) + O(nm+q)
    private void addRandomCars()
    {
        String[] carIds = {"ABC123", "XYZ789", "DEF456", "GHI012", "JKL345", "MNO678", "PQR901"};
        int added = 0;
        for (String carId : carIds)  //O(k)
        {
            if (!parkingLot.isParkingFull())  //O(n)
            {
                parkingLot.parkCarToFirstAvailable(new Car(carId));  //O(n)
                added++;
            }
        }
        log("Added " + added + " random cars");
        updateDisplay();  //O(nm+q)
    }

    //O(nm+q) + O(n)
    private void resetParking()
    {
        int choice = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to reset the parking lot?\nAll cars will be removed.",
                "Reset Parking", JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION)
        {
            parkingLot = new ParkingLot(4, 5);  //O(n)
            log("Parking lot reset to initial state");
            updateDisplay();  //O(nm+q)
        }
    }

    //O(1)
    private void showAbout()
    {
        String aboutText =
                "<html><div style='width: 400px; padding: 10px;'>" +
                        "<h2 style='color: #006600;'>Parking Management System</h2>" +
                        "<h3>Data Structures Project</h3>" +
                        "<p><b>Semester:</b> 1, 2024-2025</p><br>" +
                        "<p><b>Project Requirements:</b></p>" +
                        "<ul>" +
                        "<li>Queue-based entry system (FIFO)</li>" +
                        "<li>Stack-based parking rows with LinkedLists (LIFO)</li>" +
                        "<li>All 5 operations implemented</li>" +
                        "<li>Merge Sort for stack sorting</li>" +
                        "<li>Graphical User Interface</li>" +
                        "<li>No external libraries for data structures</li>" +
                        "</ul><br>" +
                        "<p><b>Time Complexity:</b></p>" +
                        "<ul>" +
                        "<li>parkCar: O(n)</li>" +
                        "<li>findCar: O(n*m)</li>" +
                        "<li>removeCar: O(n)</li>" +
                        "<li>sortStack: O(m log m)</li>" +
                        "<li>moveCars: O(m)</li>" +
                        "</ul>" +
                        "</div></html>";

        JOptionPane.showMessageDialog(this, aboutText, "About", JOptionPane.INFORMATION_MESSAGE);
    }

    // ==== DISPLAY METHODS ====

    //O(nm+q)
    private void updateDisplay()
    {
        // Update status bar - O(n+q)
        String statusText = String.format(
                "<html><b>Status:</b> %s | <b>Cars Parked:</b> %d/%d | <b>Queue:</b> %d | <b>Available:</b> %d</html>",
                parkingLot.isParkingFull() ? "<span style='color:red'>FULL</span>" : "<span style='color:green'>AVAILABLE</span>",  //O(n)
                parkingLot.getTotalCars(),  //O(n)
                parkingLot.getNumStacks() * parkingLot.getStackCapacity(),
                parkingLot.getQueueSize(),
                parkingLot.getAvailableSpace()  //O(n)
        );
        statusLabel.setText(statusText);

        // Update parking visualization
        parkingPanel.removeAll();

        for (int i = 0; i < parkingLot.getNumStacks(); i++)  //O(n)
        {
            JPanel stackPanel = new JPanel();
            stackPanel.setLayout(new BoxLayout(stackPanel, BoxLayout.Y_AXIS));
            stackPanel.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createTitledBorder(
                            BorderFactory.createLineBorder(new Color(0, 100, 0), 1),
                            "Row " + (i+1) + " - Stack " + (i+1)
                    ),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)
            ));
            stackPanel.setBackground(Color.WHITE);

            LinkedListStack stack = parkingLot.getStack(i);
            Node current = stack.getTop();
            int carCount = 0;

            // Display cars from top to bottom
            while (current != null)  //O(m)
            {
                JPanel carPanel = new JPanel(new BorderLayout());
                carPanel.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(0, 80, 0), 2),
                        BorderFactory.createEmptyBorder(5, 10, 5, 10)
                ));
                carPanel.setBackground(new Color(220, 255, 220));
                carPanel.setMaximumSize(new Dimension(200, 50));

                JLabel carLabel = new JLabel("🚗 " + current.getData().getCarId());
                carLabel.setFont(new Font("Arial", Font.BOLD, 13));
                carLabel.setHorizontalAlignment(SwingConstants.CENTER);

                // Add position indicator
                JLabel posLabel = new JLabel("Position: " + (carCount + 1));
                posLabel.setFont(new Font("Arial", Font.PLAIN, 10));
                posLabel.setForeground(Color.GRAY);
                posLabel.setHorizontalAlignment(SwingConstants.RIGHT);

                carPanel.add(carLabel, BorderLayout.CENTER);
                carPanel.add(posLabel, BorderLayout.SOUTH);

                stackPanel.add(carPanel);
                stackPanel.add(Box.createVerticalStrut(5));

                current = current.getNext();
                carCount++;
            }

            // Display empty spaces
            //O(m)
            for (int j = carCount; j < stack.getCapacity(); j++)
            {
                JPanel emptyPanel = new JPanel(new BorderLayout());
                emptyPanel.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(Color.GRAY, 1),
                        BorderFactory.createEmptyBorder(5, 10, 5, 10)
                ));
                emptyPanel.setBackground(new Color(240, 240, 240));
                emptyPanel.setMaximumSize(new Dimension(200, 50));

                JLabel emptyLabel = new JLabel("🅿️ EMPTY");
                emptyLabel.setFont(new Font("Arial", Font.PLAIN, 12));
                emptyLabel.setForeground(Color.DARK_GRAY);
                emptyLabel.setHorizontalAlignment(SwingConstants.CENTER);

                JLabel slotLabel = new JLabel("Slot: " + (j + 1));
                slotLabel.setFont(new Font("Arial", Font.PLAIN, 10));
                slotLabel.setForeground(Color.GRAY);
                slotLabel.setHorizontalAlignment(SwingConstants.RIGHT);

                emptyPanel.add(emptyLabel, BorderLayout.CENTER);
                emptyPanel.add(slotLabel, BorderLayout.SOUTH);

                stackPanel.add(emptyPanel);
                stackPanel.add(Box.createVerticalStrut(5));
            }

            // Row statistics at bottom
            JPanel statsPanel = new JPanel(new BorderLayout());
            statsPanel.setBackground(new Color(245, 245, 245));
            statsPanel.setBorder(BorderFactory.createEmptyBorder(10, 5, 5, 5));

            String usage = String.format("%d/%d", stack.getSize(), stack.getCapacity());
            double percentage = (double) stack.getSize() / stack.getCapacity() * 100;

            JProgressBar progressBar = new JProgressBar(0, 100);
            progressBar.setValue((int) percentage);
            progressBar.setString(usage + " cars (" + (int) percentage + "%)");
            progressBar.setStringPainted(true);
            progressBar.setForeground(percentage > 80 ? Color.RED : percentage > 50 ? Color.ORANGE : Color.GREEN);

            statsPanel.add(progressBar, BorderLayout.CENTER);
            stackPanel.add(statsPanel);

            parkingPanel.add(stackPanel);
        }

        parkingPanel.revalidate();
        parkingPanel.repaint();
    }

    private void log(String message)
    {
        String timestamp = java.time.LocalTime.now().toString().substring(0, 8);
        logArea.append("[" + timestamp + "] " + message + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    // ==== MAIN METHOD ====

    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(() -> {
            try{UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());}
            catch (Exception e){e.printStackTrace();}

            ParkingGUI gui = new ParkingGUI();  //O(nm+q)
            gui.setVisible(true);
        });
    }
}