import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.time.LocalDate;

public class FeeManagement extends JFrame {

    JComboBox<String> studentCombo;
    JTextField amountField;
    JTextField dateField;
    JButton payButton;

    public FeeManagement() {

        setTitle("Fee Management");
        setSize(400, 350);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel studentLabel = new JLabel("Select Student:");
        studentLabel.setBounds(50, 50, 120, 30);
        add(studentLabel);

        studentCombo = new JComboBox<>();
        studentCombo.setBounds(170, 50, 150, 30);
        add(studentCombo);

        JLabel amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(50, 100, 120, 30);
        add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(170, 100, 150, 30);
        add(amountField);

        JLabel dateLabel = new JLabel("Date:");
        dateLabel.setBounds(50, 150, 120, 30);
        add(dateLabel);

        dateField = new JTextField();
        dateField.setBounds(170, 150, 150, 30);
        dateField.setText(LocalDate.now().toString()); // Auto today's date
        add(dateField);

        payButton = new JButton("Pay Fee");
        payButton.setBounds(130, 220, 120, 40);
        add(payButton);

        loadStudents();

        payButton.addActionListener(e -> payFee());

        setVisible(true);
    }

    // 🔹 Load students into dropdown
    private void loadStudents() {
        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT name FROM students";
            PreparedStatement pst = con.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                studentCombo.addItem(rs.getString("name"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // 🔹 Insert fee into database
    private void payFee() {

        try (Connection con = DBConnection.getConnection()) {

            String studentName = (String) studentCombo.getSelectedItem();
            String amount = amountField.getText();
            String date = dateField.getText();

            // Get student ID from name
            String getIdQuery = "SELECT id FROM students WHERE name = ?";
            PreparedStatement pst1 = con.prepareStatement(getIdQuery);
            pst1.setString(1, studentName);
            ResultSet rs = pst1.executeQuery();

            int studentId = 0;
            if (rs.next()) {
                studentId = rs.getInt("id");
            } else {
                JOptionPane.showMessageDialog(this, "Student not found!");
                return;
            }

            // Insert fee
            String insertQuery = "INSERT INTO fees (student_id, amount, date) VALUES (?, ?, ?)";
            PreparedStatement pst2 = con.prepareStatement(insertQuery);
            pst2.setInt(1, studentId);
            pst2.setDouble(2, Double.parseDouble(amount));
            pst2.setDate(3, Date.valueOf(date));

            pst2.executeUpdate();

            JOptionPane.showMessageDialog(this, "Fee Paid Successfully!");

            amountField.setText("");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter valid amount!");
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error occurred!");
        }
    }
}