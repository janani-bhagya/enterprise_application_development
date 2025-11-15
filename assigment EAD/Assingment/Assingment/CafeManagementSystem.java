import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class CafeManagementSystem {
    private JFrame frame;
    private JTable menuTable;
    private DefaultTableModel orderModel;
    private JLabel totalLabel;
    private double taxRate = 0.1; // 10% tax

    public CafeManagementSystem() {
        frame = new JFrame("Cafe Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 400);
        frame.setLayout(new BorderLayout());

        // Menu Panel
        String[] menuColumns = {"Item", "Price"};
        Object[][] menuData = {
                {"Coffee", 3.0},
                {"Tea", 2.5},
                {"Sandwich", 5.0},
                {"Cake", 4.0}
        };
        menuTable = new JTable(menuData, menuColumns);
        JScrollPane menuScrollPane = new JScrollPane(menuTable);
        JPanel menuPanel = new JPanel(new BorderLayout());
        menuPanel.setBorder(BorderFactory.createTitledBorder("Menu"));
        menuPanel.add(menuScrollPane, BorderLayout.CENTER);

        // Order Panel
        orderModel = new DefaultTableModel(new Object[]{"Item", "Price"}, 0);
        JTable orderTable = new JTable(orderModel);
        JScrollPane orderScrollPane = new JScrollPane(orderTable);
        JPanel orderPanel = new JPanel(new BorderLayout());
        orderPanel.setBorder(BorderFactory.createTitledBorder("Order"));
        orderPanel.add(orderScrollPane, BorderLayout.CENTER);

        JButton addButton = new JButton("Add to Order");
        JButton removeButton = new JButton("Remove Selected");
        JPanel orderButtonPanel = new JPanel();
        orderButtonPanel.add(addButton);
        orderButtonPanel.add(removeButton);
        orderPanel.add(orderButtonPanel, BorderLayout.SOUTH);

        // Bill Panel
        totalLabel = new JLabel("Total: $0.00");
        JButton calculateButton = new JButton("Calculate Total");
        JPanel billPanel = new JPanel();
        billPanel.add(totalLabel);
        billPanel.add(calculateButton);

        // Add action listeners
        addButton.addActionListener(e -> addItemToOrder());
        removeButton.addActionListener(e -> removeSelectedItem(orderTable));
        calculateButton.addActionListener(e -> calculateTotal());

        // Add panels to frame
        frame.add(menuPanel, BorderLayout.WEST);
        frame.add(orderPanel, BorderLayout.CENTER);
        frame.add(billPanel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }

    private void addItemToOrder() {
        int selectedRow = menuTable.getSelectedRow();
        if (selectedRow != -1) {
            String item = (String) menuTable.getValueAt(selectedRow, 0);
            double price = (double) menuTable.getValueAt(selectedRow, 1);
            orderModel.addRow(new Object[]{item, price});
        } else {
            JOptionPane.showMessageDialog(frame, "Please select an item to add.");
        }
    }

    private void removeSelectedItem(JTable orderTable) {
        int selectedRow = orderTable.getSelectedRow();
        if (selectedRow != -1) {
            orderModel.removeRow(selectedRow);
        } else {
            JOptionPane.showMessageDialog(frame, "Please select an item to remove.");
        }
    }

    private void calculateTotal() {
        double total = 0;
        for (int i = 0; i < orderModel.getRowCount(); i++) {
            total += (double) orderModel.getValueAt(i, 1);
        }
        total += total * taxRate;
        totalLabel.setText(String.format("Total: $%.2f", total));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CafeManagementSystem::new);
    }
}
