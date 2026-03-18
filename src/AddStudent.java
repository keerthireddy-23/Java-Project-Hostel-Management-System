import javax.swing.*;
import java.sql.*;

public class AddStudent extends JFrame {

    JTextField idField, nameField, ageField;
    JComboBox<String> deptBox;

    public AddStudent() {

        setTitle("Add Student");
        setSize(400, 400);
        setLayout(null);

        JLabel idLabel = new JLabel("ID:");
        idLabel.setBounds(50, 50, 100, 30);
        add(idLabel);

        idField = new JTextField();
        idField.setBounds(150, 50, 150, 30);
        add(idField);

        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 100, 100, 30);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(150, 100, 150, 30);
        add(nameField);

        JLabel ageLabel = new JLabel("Age:");
        ageLabel.setBounds(50, 150, 100, 30);
        add(ageLabel);

        ageField = new JTextField();
        ageField.setBounds(150, 150, 150, 30);
        add(ageField);

        JLabel deptLabel = new JLabel("Department:");
        deptLabel.setBounds(50, 200, 100, 30);
        add(deptLabel);

        deptBox = new JComboBox<>(new String[]{
                "Computer Science",
                "Electrical Engineering",
                "Mechanical Engineering"
        });
        deptBox.setBounds(150, 200, 150, 30);
        add(deptBox);

        JButton saveBtn = new JButton("Save");
        saveBtn.setBounds(150, 260, 100, 30);
        add(saveBtn);

        saveBtn.addActionListener(e -> saveStudent());

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void saveStudent() {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO students VALUES (?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, Integer.parseInt(idField.getText()));
            pst.setString(2, nameField.getText());
            pst.setInt(3, Integer.parseInt(ageField.getText()));
            pst.setString(4, deptBox.getSelectedItem().toString());

            pst.executeUpdate();

            JOptionPane.showMessageDialog(this, "Student Added Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}