import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class Inventry {
    String id, name;
    int qty;

    public Inventry(String id, String name, int qty) {
        this.id = id;
        this.name = name;
        this.qty = qty;
    }
}

public class TrackNManage extends JFrame {
    private ArrayList<Inventry> inventorylist = new ArrayList<>();
    private DefaultTableModel tableModel;

    private JTextField idfield1, namefield1, qtyfield1;
    private JTable table;

    public TrackNManage() {
        setTitle("Inventory Management System");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        idfield1 = new JTextField();
        namefield1 = new JTextField();
        qtyfield1 = new JTextField();

        inputPanel.add(new JLabel("Item ID:"));
        inputPanel.add(idfield1);
        inputPanel.add(new JLabel("Item Name:"));
        inputPanel.add(namefield1);
        inputPanel.add(new JLabel("Quantity:"));
        inputPanel.add(qtyfield1);

        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");

        inputPanel.add(addBtn);
        inputPanel.add(updateBtn);
        inputPanel.add(deleteBtn);

        String[] columnNames = {"Item ID", "Name", "Quantity"};
        tableModel = new DefaultTableModel(columnNames, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        addBtn.addActionListener(e -> insertRecord());
        updateBtn.addActionListener(e -> modifyEntry());
        deleteBtn.addActionListener(e -> removeEntry());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                idfield1.setText(tableModel.getValueAt(row, 0).toString());
                namefield1.setText(tableModel.getValueAt(row, 1).toString());
                qtyfield1.setText(tableModel.getValueAt(row, 2).toString());
            }
        });

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void insertRecord() {
        String id = idfield1.getText();
        String name = namefield1.getText();

        try {
            int qty = Integer.parseInt(qtyfield1.getText());
            inventorylist.add(new Inventry(id, name, qty));
            tableModel.addRow(new Object[]{id, name, qty});
            resetFormFields();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Quantity must be a number.");
        }
    }

    private void modifyEntry() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            String id = idfield1.getText();
            String name = namefield1.getText();

            try {
                int qty = Integer.parseInt(qtyfield1.getText());
                tableModel.setValueAt(id, row, 0);
                tableModel.setValueAt(name, row, 1);
                tableModel.setValueAt(qty, row, 2);
                inventorylist.set(row, new Inventry(id, name, qty));
                resetFormFields();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Quantity must be a number.");
            }
        }
    }

    private void removeEntry() {
        int row = table.getSelectedRow();
        if (row >= 0) {
            tableModel.removeRow(row);
            inventorylist.remove(row);
            resetFormFields();
        }
    }

    private void resetFormFields() {
        idfield1.setText("");
        namefield1.setText("");
        qtyfield1.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new TrackNManage().setVisible(true);
        });
    }
}