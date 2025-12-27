import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class StudentGradebookGUI extends JFrame {

    JTextField nameField, sub1Field, sub2Field, sub3Field;
    JTable table;
    DefaultTableModel model;

    public StudentGradebookGUI() {

        setTitle("Student Gradebook");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel for input
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));

        panel.add(new JLabel("Student Name:"));
        nameField = new JTextField();
        panel.add(nameField);

        panel.add(new JLabel("Subject 1 Marks:"));
        sub1Field = new JTextField();
        panel.add(sub1Field);

        panel.add(new JLabel("Subject 2 Marks:"));
        sub2Field = new JTextField();
        panel.add(sub2Field);

        panel.add(new JLabel("Subject 3 Marks:"));
        sub3Field = new JTextField();
        panel.add(sub3Field);

        JButton addButton = new JButton("Add Student");
        panel.add(addButton);

        JButton clearButton = new JButton("Clear");
        panel.add(clearButton);

        // Table
        model = new DefaultTableModel(
                new String[]{"Name", "Subject 1", "Subject 2", "Subject 3", "Average"}, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        add(panel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Add Button Action
        addButton.addActionListener(e -> {
            try {
                String name = nameField.getText();
                int s1 = Integer.parseInt(sub1Field.getText());
                int s2 = Integer.parseInt(sub2Field.getText());
                int s3 = Integer.parseInt(sub3Field.getText());

                double avg = (s1 + s2 + s3) / 3.0;

                model.addRow(new Object[]{name, s1, s2, s3, avg});

                clearFields();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Please enter valid data!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        });

        // Clear Button Action
        clearButton.addActionListener(e -> clearFields());
    }

    private void clearFields() {
        nameField.setText("");
        sub1Field.setText("");
        sub2Field.setText("");
        sub3Field.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StudentGradebookGUI().setVisible(true);
        });
    }
}
